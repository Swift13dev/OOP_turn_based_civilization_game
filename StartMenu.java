import javax.swing.*;
import java.awt.*;

public class StartMenu extends JFrame {

    public StartMenu() {
        setTitle("Civilization War Simulator");
        setSize(520, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Warm background
        Color bg = new Color(0xFF, 0xFD, 0xF7);      // #FFFDF7
        Color titleColor = new Color(0x5A, 0x3E, 0x1B); // dark brown
        getContentPane().setBackground(bg);
        setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel("Civilization War Simulator", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(titleColor);
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // Center card panel
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(bg);
        centerPanel.setLayout(new GridBagLayout());

        JPanel card = new JPanel(new GridLayout(4, 1, 10, 15));
        card.setBackground(new Color(0xFF, 0xF7, 0xE6)); // #FFF7E6
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xE0, 0xD0, 0xB5)),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        JButton fireBtn = createStyledButton("Play as Fire Civilization");
        JButton waterBtn = createStyledButton("Play as Water Civilization");
        JButton loadBtn = createStyledButton("Load Saved Game");
        JButton exitBtn = createStyledButton("Exit");

        card.add(fireBtn);
        card.add(waterBtn);
        card.add(loadBtn);
        card.add(exitBtn);

        centerPanel.add(card);
        add(centerPanel, BorderLayout.CENTER);

        // Footer text (optional)
        JLabel footer = new JLabel("Use actions to grow your civilization and defeat your enemy.",
                                   SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footer.setForeground(new Color(0x7A, 0x5A, 0x30));
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        add(footer, BorderLayout.SOUTH);

        // Button actions
        fireBtn.addActionListener(e -> {
            new GameFrame(new FireCivilization(), new WaterCivilization()).setVisible(true);
            dispose();
        });

        waterBtn.addActionListener(e -> {
            new GameFrame(new WaterCivilization(), new FireCivilization()).setVisible(true);
            dispose();
        });

        loadBtn.addActionListener(e -> {
            String[] data = GameSaver.loadGame();
            if (data == null) {
                JOptionPane.showMessageDialog(this, "No saved game found!", "Load Game",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            Civilization player = parseCivilization(data[0]);
            Civilization enemy = parseCivilization(data[1]);

            new GameFrame(player, enemy).setVisible(true);
            dispose();
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(0xFF, 0xE9, 0xC6));       // #FFE9C6
        btn.setForeground(new Color(0x4A, 0x35, 0x1A));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xE0, 0xC0, 0x9A)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        btn.setPreferredSize(new Dimension(220, 45));

        // simple hover
        btn.addChangeListener(e -> {
            if (btn.getModel().isRollover()) {
                btn.setBackground(new Color(0xFF, 0xD9, 0xA6)); // #FFD9A6
            } else {
                btn.setBackground(new Color(0xFF, 0xE9, 0xC6));
            }
        });

        return btn;
    }

    // helper to rebuild a Civilization from saved line
    private Civilization parseCivilization(String line) {
        String[] p = line.split(",");

        String civName = p[1];
        int pop = Integer.parseInt(p[2]);
        int food = Integer.parseInt(p[3]);
        int gold = Integer.parseInt(p[4]);
        int army = Integer.parseInt(p[5]);
        int def = Integer.parseInt(p[6]);

        Civilization civ = civName.contains("Fire") ? new FireCivilization() : new WaterCivilization();

        civ.population = pop;
        civ.food = food;
        civ.gold = gold;
        civ.armyStrength = army;
        civ.defense = def;

        return civ;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StartMenu().setVisible(true));
    }
}
