public class Character {
    private String name;
    private int health;
    private int currentHealth;
    private int maxDamage;
    private int minDamage;
    private static final int MIN_HEALTH = 0;
    private static final int MIN_DAMAGE = 0;

    public Character(String name, int health, int currentHealth, int maxDamage, int minDamage) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if(health <= MIN_HEALTH){
            throw new IllegalArgumentException("Health must be greater than zero");
        }
        if(currentHealth < MIN_HEALTH || currentHealth > health){
            throw new IllegalArgumentException("Invalid current health");
        }
        if(minDamage < MIN_DAMAGE || maxDamage < minDamage){
            throw new IllegalArgumentException("Invalid damage values");
        }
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
        if(health <= MIN_HEALTH){
            throw new IllegalArgumentException("Health must be greater than zero");
        }
        if (currentHealth > health){
            throw new IllegalArgumentException("Health cannot be lower than current health");
        }
        this.health = health;
    }

    public int getCurrentHealth() {

        return currentHealth;
    }

    public void setCurrentHealth(int currentHealth) {
        if(currentHealth < MIN_HEALTH || currentHealth > health){
            throw new IllegalArgumentException("Invalid current health");
        }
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


    public void takeDamage(int damage){
        if(damage<MIN_DAMAGE){
            throw new IllegalArgumentException("Damage cannot be negative");
        }
        currentHealth-= damage;

        if(currentHealth<MIN_HEALTH){
            currentHealth=MIN_HEALTH;
        }
    }


    public boolean isAlive(){
        return currentHealth>MIN_HEALTH;
    }

    public int attack(Character target){
        int damage=(int)(Math.random()*(maxDamage-minDamage+1))+minDamage;

        target.takeDamage(damage);
        return damage;
    }
}
