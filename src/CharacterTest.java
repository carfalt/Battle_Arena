import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CharacterTest {
    @Test
    void takeDamageShouldReduceHealth() {
        Character warrior = new Character("Warrior", 100, 100, 15, 5);

        warrior.takeDamage(30);

        assertEquals(70, warrior.getCurrentHealth());
    }

    @Test
    void takeDamageShouldNotReduceHealthBelowZero(){
        Character warrior=new Character("Warrior",100,100,15,5);

        warrior.takeDamage(150);

        assertEquals(0, warrior.getCurrentHealth());
    }

    @Test
    void takeDamageShouldRejectNegativDamage(){
        Character warrior= new Character("Warrior",100,100,15,5);

        assertThrows(IllegalArgumentException.class, () -> {
        warrior.takeDamage(-10);
        });
    }

    @Test
    void setNameShouldRejectBlankName(){
        Character warrior=new Character("Warrior",100,100,15,5);

        assertThrows(IllegalArgumentException.class, () ->{
            warrior.setName(" ");
        });
    }

    @Test
    void attackShouldDamageTargetWithConfiguredRange() {
        Character attacker = new Character("Attacker", 100, 100, 15, 5);
        Character target = new Character("Target", 100, 100, 10, 5);

        int damage = attacker.attack(target);
        assertTrue(damage >= 5 && damage <= 15);
        assertEquals(100 - damage, target.getCurrentHealth());
    }

    @Test
    void setMinDamageShouldRejectInvalidValue(){
        Character warrior =new Character("Warrior",100,100,15,5);

        assertThrows(IllegalArgumentException.class, () -> {warrior.setMinDamage(20);});

    }
    @Test
    void warriorShieldHalvesIncomingDamage() {
        Character warrior = new Warrior("TestWarrior");
        warrior.activateDefense();
        warrior.takeDamage(20);

        assertEquals(110, warrior.getCurrentHealth());
    }
}



