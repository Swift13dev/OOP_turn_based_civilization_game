public class FireCivilization extends Civilization {

    public FireCivilization() {
        super("Fire Civilization", 100, 80, 50, 40, 10);
    }

    @Override
    public void attack(Civilization target) {
        // Fire gets a small attack bonus
        int baseDamage = this.armyStrength - target.defense / 2;
        int bonus = 5; // fire bonus
        int damage = Math.max(0, baseDamage + bonus);

        target.population -= damage;
        if (target.population < 0) target.population = 0;

        System.out.println(this.name + " attacked " + target.name + " for " + damage + " damage!");
    }

    @Override
    public void defend() {
        int gain = 2 + (int)(Math.random() * 4); // 2–5
        this.defense += gain;
        System.out.println(this.name + " increased defense by " + gain);
    }
}

