public abstract class Civilization implements CombatActions {
    protected String name;
    protected int population;
    protected int food;
    protected int gold;
    protected int armyStrength;
    protected int defense;

    public Civilization(String name, int population, int food, int gold, int armyStrength, int defense) {
        this.name = name;
        this.population = population;
        this.food = food;
        this.gold = gold;
        this.armyStrength = armyStrength;
        this.defense = defense;
    }

    // Common actions
    public void gatherFood() {
        int gained = 10 + (int)(Math.random() * 21); // 10–30
        food += gained;
        System.out.println(name + " gathered " + gained + " food.");
    }

    public void trainArmy() {
        int cost = 20;
        if (food >= cost) {
            food -= cost;
            int gained = 5 + (int)(Math.random() * 6); // 5–10
            armyStrength += gained;
            System.out.println(name + " trained army +" + gained);
        } else {
            System.out.println(name + " has not enough food to train army!");
        }
    }

    public void upgrade() {
        int cost = 50;
        if (gold >= cost) {
            gold -= cost;
            int popGain = 5 + (int)(Math.random() * 11); // 5–15
            int defGain = 1 + (int)(Math.random() * 3);  // 1–3
            population += popGain;
            defense += defGain;
            System.out.println(name + " upgraded! Pop +" + popGain + ", Def +" + defGain);
        } else {
            System.out.println(name + " has not enough gold to upgrade!");
        }
    }

    // Getters
    public String getName() { return name; }
    public int getPopulation() { return population; }
    public int getFood() { return food; }
    public int getGold() { return gold; }
    public int getArmyStrength() { return armyStrength; }
    public int getDefense() { return defense; }

    // For UI
    public boolean isDefeated() {
        return population <= 0 || armyStrength <= 0;
    }
}

