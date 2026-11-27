public class Warrior extends Character implements SpecialAbility {

    public Warrior(String name){
        super(name, 120,120,15,5);
    }

    @Override
    public void useSpecialAbility(Character target){
        activateDefense();
    }
}
