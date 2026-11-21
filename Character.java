public class Character {
    private String name;
    private int health;
    private int currentHealth;
    private int maxDamage;
    private int minDamage;

    public Character(String name, int health, int currentHealth, int maxDamage, int minDamage) {
        this.name = name;
        this.health = health;
        this.currentHealth = currentHealth;
        this.maxDamage = maxDamage;
        this.minDamage = minDamage;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public int getHealth() {

        return health;
    }

    public void setHealth(int health) {

        this.health = health;
    }

    public int getCurrentHealth() {

        return currentHealth;
    }

    public void setCurrentHealth(int currentHealth) {

        this.currentHealth = currentHealth;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public void setMaxDamage(int maxDamage) {
        this.maxDamage = maxDamage;
    }

    public int getMinDamage() {
        return minDamage;
    }

    public void setMinDamage(int minDamage) {
        this.minDamage = minDamage;
    }
}
