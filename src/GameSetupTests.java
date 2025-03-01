import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameSetupTests {
    @Test
    void NameTest(){
        GameSetup gameSetup = new GameSetup();
        assertEquals("Ace of Hearts", gameSetup.getCardNameByUID(0), "Ace of Hearts should be indexed as 0");
        assertEquals("2 of Hearts", gameSetup.getCardNameByUID(1), "2 of Hearts should be indexed as 1");
    }
}
