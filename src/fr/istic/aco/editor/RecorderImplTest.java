package fr.istic.aco.editor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class RecorderImplTest {
    private RecorderImpl recorder;
    private Engine engine;
    private UserInterface userInterface;
    private Command insert;
    private Command cutCommand;
    private Command copyCommand;

    @BeforeEach
    void setUp() {
        this.recorder = new RecorderImpl();
        this.engine = new EngineImpl();
        this.userInterface = new UserInterfaceImpl();
        this.insert = new Insert(engine, userInterface, recorder);
        this.cutCommand = new CutSelectedText(engine, recorder);
        this.copyCommand = new CopySelectedText(engine, recorder);

        userInterface.addCommand("insert", insert);
        userInterface.addCommand("cut", cutCommand);
        userInterface.addCommand("copy", copyCommand);
    }

    @Test
    public void testStart() {
        recorder.start();
        assertTrue(recorder.isRecording());
    }

    @Test
    public void testStop() {
        recorder.start();
        recorder.stop();
        assertFalse(recorder.isRecording());
    }

    @Test
    public void testSave() {
        recorder.start();
        userInterface.playCommand("insert");
        assertEquals(insert, recorder.getCommands().get(0).getFirst());
        userInterface.playCommand("cut");
        assertEquals(cutCommand, recorder.getCommands().get(1).getFirst());
        userInterface.playCommand("copy");
        assertEquals(copyCommand, recorder.getCommands().get(2).getFirst());
        recorder.stop();
        assertFalse(recorder.isRecording());
        assertEquals(3, recorder.getCommands().size());
    }
}
