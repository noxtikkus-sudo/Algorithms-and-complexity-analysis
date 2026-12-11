import org.junit.jupiter.api.Test;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

class DequeCliTest {
    private String runCommands(String commands) throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8);
        DequeCli.run(new BufferedReader(new StringReader(commands)), output);
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    @Test
    void processesBasicCommands() throws Exception {
        String input = "ADD_LAST 10\nADD_FIRST 5\nFIRST\nLAST\nGET 1\nSIZE\nEMPTY\nREMOVE_FIRST\nREMOVE_LAST\nEMPTY\nEXIT\n";
        assertEquals("5\n10\n10\n2\nNO\n5\n10\nYES\n", runCommands(input));
    }

    @Test
    void printsErrorAndContinuesAfterInvalidCommands() throws Exception {
        String input = "REMOVE_FIRST\nADD_LAST abc\nUNKNOWN\nADD_LAST 7 extra\nADD_LAST 9\nGET 5\nFIRST\nEXIT\n";
        assertEquals("ERROR\nERROR\nERROR\nERROR\nERROR\n9\n", runCommands(input));
    }

    @Test
    void ignoresBlankLinesAndCommandCase() throws Exception {
        String input = "  \nadd_last 12  \nsize\nexit\n";
        assertEquals("1\n", runCommands(input));
    }
}
