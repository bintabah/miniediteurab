package fr.istic.aco.editor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class RecorderImplTest {
    private RecorderImpl recorder;
    private Engine engine;
    private UserInterface userInterface;
    private Command insert;

    @BeforeEach
    void setUp() {
        this.recorder = new RecorderImpl();
        this.engine = new EngineImpl();
        this.userInterface = new UserInterfaceImpl();
        this.insert = new Insert(engine, userInterface, recorder);

        userInterface.addCommand("insert", insert);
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
        recorder.stop();
        assertFalse(recorder.isRecording());
        assertEquals(1, recorder.getCommands().size());
    }
}
