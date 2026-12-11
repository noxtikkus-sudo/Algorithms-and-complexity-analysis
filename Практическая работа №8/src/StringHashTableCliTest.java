import org.junit.jupiter.api.Test;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.StringReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

class StringHashTableCliTest {
    @Test
    void processesCommandsFromAssignmentExample() throws Exception {
        String commands = "7\nPUT apple red\nGET apple\nHAS pear\nREMOVE apple\nGET apple\nSIZE\nHAS apple\n";
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8.name());

        StringHashTableCli.run(new BufferedReader(new StringReader(commands)), output);

        assertEquals("OK\nred\nNO\nOK\nNOT FOUND\n0\nNO\n",
                bytes.toString(StandardCharsets.UTF_8.name()));
    }

    @Test
    void reportsIncorrectCommandsAndContinues() throws Exception {
        String commands = "4\nPUT onlyKey\nUNKNOWN x\nPUT a b extra\nSIZE\n";
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8.name());

        StringHashTableCli.run(new BufferedReader(new StringReader(commands)), output);

        assertEquals("ERROR\nERROR\nERROR\n0\n", bytes.toString(StandardCharsets.UTF_8.name()));
    }
}
