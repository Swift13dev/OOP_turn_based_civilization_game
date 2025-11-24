public class WaterCivilization extends Civilization {

    public WaterCivilization() {
        super("Water Civilization", 100, 80, 50, 40, 12);
    }

    @Override
    public void attack(Civilization target) {
        // Water is more defensive, less aggressive
        int baseDamage = this.armyStrength - target.defense;
        int damage = Math.max(0, baseDamage);
        target.population -= damage;
        if (target.population < 0) target.population = 0;

        System.out.println(this.name + " attacked " + target.name + " for " + damage + " damage!");
    }

    @Override
    public void defend() {
        int gain = 3 + (int)(Math.random() * 3); // 3–5
        this.defense += gain;
        System.out.println(this.name + " boosted defense by " + gain);
    }
}

