public class Mage extends Character implements SpecialAbility{

    public Mage(String name){
        super(name,90,90,18,8);
    }

    @Override
    public void useSpecialAbility(Character target){
        heal(20);
    }
}
