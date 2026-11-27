import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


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
}



