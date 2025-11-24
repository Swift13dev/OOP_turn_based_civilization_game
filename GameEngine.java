public class GameEngine {
    private Civilization player;
    private Civilization enemy;
    private boolean playerTurn = true; // start with player

    public GameEngine(Civilization player, Civilization enemy) {
        this.player = player;
        this.enemy = enemy;
    }

    public Civilization getPlayer() { return player; }
    public Civilization getEnemy() { return enemy; }
    public boolean isPlayerTurn() { return playerTurn; }

    public String gatherFoodForPlayer() {
        player.gatherFood();
        toggleTurn();
        return player.getName() + " gathered food.";
    }

    public String trainArmyForPlayer() {
        int before = player.getArmyStrength();
        player.trainArmy();
        toggleTurn();
        return player.getName() + " trained army (" + before + " -> " + player.getArmyStrength() + ")";
    }

    public String upgradePlayer() {
        int beforePop = player.getPopulation();
        int beforeDef = player.getDefense();
        player.upgrade();
        toggleTurn();
        return player.getName() + " upgraded (Pop " + beforePop + " -> " + player.getPopulation()
                + ", Def " + beforeDef + " -> " + player.getDefense() + ")";
    }

    public String playerAttack() {
        player.attack(enemy);
        String msg = player.getName() + " attacked " + enemy.getName();
        toggleTurn();
        return msg;
    }

    public String playerDefend() {
        player.defend();
        toggleTurn();
        return player.getName() + " defends and raises defense.";
    }

    // Simple enemy AI turn
    public String enemyTurnAction() {
        if (enemy.isDefeated()) return enemy.getName() + " is defeated.";

        // Very simple: random 0–3
        int action = (int)(Math.random() * 4);
        switch (action) {
            case 0: enemy.gatherFood(); return enemy.getName() + " gathers food.";
            case 1: enemy.trainArmy(); return enemy.getName() + " trains army.";
            case 2: enemy.attack(player); return enemy.getName() + " attacks " + player.getName() + " !";
            case 3: enemy.defend(); return enemy.getName() + " increases defense.";
        }
        return "";
    }

    private void toggleTurn() {
        playerTurn = !playerTurn;
    }

    public String checkWinner() {
        if (player.isDefeated() && enemy.isDefeated()) {
            return "Both civilizations collapsed! It's a draw.";
        } else if (enemy.isDefeated()) {
            return player.getName() + " wins!";
        } else if (player.isDefeated()) {
            return enemy.getName() + " wins!";
        }
        return null; // no winner yet
    }
}

