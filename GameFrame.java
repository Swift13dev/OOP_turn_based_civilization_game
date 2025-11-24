import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    private GameEngine engine;

    private JLabel playerPopLabel, playerFoodLabel, playerGoldLabel, playerArmyLabel, playerDefLabel;
    private JLabel enemyPopLabel, enemyFoodLabel, enemyGoldLabel, enemyArmyLabel, enemyDefLabel;
    private JTextArea logArea;

    public GameFrame(Civilization player, Civilization enemy) {
        setTitle("Civilization War Simulator - Java Swing GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 520);
        setLocationRelativeTo(null);

        engine = new GameEngine(player, enemy);
        initUI();
        updateStats();
    }

    private void initUI() {
        Color bg = new Color(0xFF, 0xFD, 0xF7);          // #FFFDF7
        Color cardBg = new Color(0xFF, 0xF7, 0xE6);      // #FFF7E6
        Color titleColor = new Color(0x5A, 0x3E, 0x1B);  // dark brown

        getContentPane().setBackground(bg);
        setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("Civilization War Simulator", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(titleColor);
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(title, BorderLayout.NORTH);

        // Center section
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        centerPanel.setBackground(bg);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        // Player card
        JPanel playerCard = new JPanel(new GridLayout(5, 1, 5, 5));
        playerCard.setBackground(cardBg);
        playerCard.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0xE0, 0xD0, 0xB5)),
                "Player Civilization"
        ));

        playerPopLabel  = createStatLabel();
        playerFoodLabel = createStatLabel();
        playerGoldLabel = createStatLabel();
        playerArmyLabel = createStatLabel();
        playerDefLabel  = createStatLabel();

        playerCard.add(playerPopLabel);
        playerCard.add(playerFoodLabel);
        playerCard.add(playerGoldLabel);
        playerCard.add(playerArmyLabel);
        playerCard.add(playerDefLabel);

        // Enemy card
        JPanel enemyCard = new JPanel(new GridLayout(5, 1, 5, 5));
        enemyCard.setBackground(cardBg);
        enemyCard.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0xE0, 0xD0, 0xB5)),
                "Enemy Civilization"
        ));

        enemyPopLabel  = createStatLabel();
        enemyFoodLabel = createStatLabel();
        enemyGoldLabel = createStatLabel();
        enemyArmyLabel = createStatLabel();
        enemyDefLabel  = createStatLabel();

        enemyCard.add(enemyPopLabel);
        enemyCard.add(enemyFoodLabel);
        enemyCard.add(enemyGoldLabel);
        enemyCard.add(enemyArmyLabel);
        enemyCard.add(enemyDefLabel);

        centerPanel.add(playerCard);
        centerPanel.add(enemyCard);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom: actions + log
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(bg);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setBackground(bg);

        JButton gatherBtn = createActionButton("Gather Food");
        JButton trainBtn  = createActionButton("Train Army");
        JButton upgradeBtn = createActionButton("Upgrade");
        JButton attackBtn  = createActionButton("Attack");
        JButton defendBtn  = createActionButton("Defend");
        JButton saveBtn    = createActionButton("Save Game");

        buttonPanel.add(gatherBtn);
        buttonPanel.add(trainBtn);
        buttonPanel.add(upgradeBtn);
        buttonPanel.add(attackBtn);
        buttonPanel.add(defendBtn);
        buttonPanel.add(saveBtn);

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);

        logArea = new JTextArea(5, 40);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(0xFF, 0xFB, 0xF2)); // slightly off-white
        logArea.setBorder(BorderFactory.createLineBorder(new Color(0xE0, 0xD0, 0xB5)));

        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        bottomPanel.add(scroll, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        // Button actions
        gatherBtn.addActionListener(e -> executeAction("gather"));
        trainBtn.addActionListener(e -> executeAction("train"));
        upgradeBtn.addActionListener(e -> executeAction("upgrade"));
        attackBtn.addActionListener(e -> executeAction("attack"));
        defendBtn.addActionListener(e -> executeAction("defend"));

        saveBtn.addActionListener(e -> {
            GameSaver.saveGame(engine.getPlayer(), engine.getEnemy(), engine.isPlayerTurn());
            JOptionPane.showMessageDialog(this, "Game saved successfully!",
                    "Save Game", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    private JLabel createStatLabel() {
        JLabel lbl = new JLabel();
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lbl.setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 10));
        return lbl;
    }

    private JButton createActionButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(0xFF, 0xE9, 0xC6));
        btn.setForeground(new Color(0x4A, 0x35, 0x1A));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xE0, 0xC0, 0x9A)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return btn;
    }

    private void executeAction(String action) {
        if (engine.getPlayer().isDefeated() || engine.getEnemy().isDefeated()) {
            JOptionPane.showMessageDialog(this,
                    "Game over! Restart from menu to play again.",
                    "Game Over", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String msg = "";

        switch (action) {
            case "gather":  msg = engine.gatherFoodForPlayer();  break;
            case "train":   msg = engine.trainArmyForPlayer();   break;
            case "upgrade": msg = engine.upgradePlayer();        break;
            case "attack":  msg = engine.playerAttack();         break;
            case "defend":  msg = engine.playerDefend();         break;
        }

        logArea.append("Player: " + msg + "\n");

        String enemyMsg = engine.enemyTurnAction();
        logArea.append("Enemy : " + enemyMsg + "\n");

        updateStats();

        String winner = engine.checkWinner();
        if (winner != null) {
            logArea.append("RESULT: " + winner + "\n");
            JOptionPane.showMessageDialog(this, winner, "Game Over",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void updateStats() {
        Civilization p = engine.getPlayer();
        Civilization e = engine.getEnemy();

        playerPopLabel.setText("Population: " + p.getPopulation());
        playerFoodLabel.setText("Food: " + p.getFood());
        playerGoldLabel.setText("Gold: " + p.getGold());
        playerArmyLabel.setText("Army Strength: " + p.getArmyStrength());
        playerDefLabel.setText("Defense: " + p.getDefense());

        enemyPopLabel.setText("Population: " + e.getPopulation());
        enemyFoodLabel.setText("Food: " + e.getFood());
        enemyGoldLabel.setText("Gold: " + e.getGold());
        enemyArmyLabel.setText("Army Strength: " + e.getArmyStrength());
        enemyDefLabel.setText("Defense: " + e.getDefense());
    }
}
