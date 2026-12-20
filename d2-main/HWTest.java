import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HWTest {
    @Test
    void messageIsCorrect() {
        assertEquals("Hello, World - for jenkins- for example-333", HW.message());
    }
}
