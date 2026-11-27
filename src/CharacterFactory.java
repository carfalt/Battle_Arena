public class CharacterFactory {
    public static Character createCharacter(CharacterType type, String name){

        switch (type) {
            case WARRIOR:
                return new Warrior(name);

            case MAGE:
                return new Mage(name);

            case ROUGE:
                return new Rouge(name);

            default:
                throw new IllegalArgumentException("Invalid character type");
        }
    }
}
