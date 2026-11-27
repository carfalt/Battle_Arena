public class Rouge extends Character implements SpecialAbility{

    public Rouge(String name){
        super(name, 100,100,16,6);
    }

    @Override
    public void useSpecialAbility(Character target){
        int damage = (int)(Math.random()* (getMaxDamage() - getMinDamage() + 1) + getMinDamage());


        int criticalDamage =damage *2 ;

        target.takeDamage(criticalDamage);

    }
}
