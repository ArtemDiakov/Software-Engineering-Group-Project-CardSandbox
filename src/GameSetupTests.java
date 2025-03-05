import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameSetupTests {
    private GameSetup gameSetup;
    @Test
    void NameTest(){
        GameSetup gameSetup = new GameSetup();
        assertEquals("Ace of Hearts", gameSetup.getCardNameByID(0), "Ace of Hearts should be indexed as 0");
        assertEquals("2 of Hearts", gameSetup.getCardNameByID(1), "2 of Hearts should be indexed as 1");
    }
    @Test
    void FailTest(){
        assertEquals("Invalid ID", gameSetup.getCardNameByID(60), "Out of range given. Invalid expected.");
    }
}
