package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.Selection;
import fr.istic.aco.editor.mementos.CutMemento;
import fr.istic.aco.editor.mementos.Memento;
import fr.istic.aco.editor.mementos.PasteClipboardMemento;

public class CutSelectedText implements Command {
    private Engine engine;
    private Recorder recorder;
    private Memento m;

    public CutSelectedText(Engine engine, Recorder recorder) {
        this.engine = engine;
        this.recorder = recorder;
    }

    @Override
    public void execute() {
        engine.cutSelectedText();
        System.out.println("Selection cutted!");
        System.out.println("BufferContents = " + this.engine.getBufferContents() + "\n");
    
        if (recorder.isRecording()) {
            recorder.save(this);
        }
    }

    @Override
    public Memento getMemento() {
        Selection selection = engine.getSelection();
        return new CutMemento(selection.getBeginIndex(), selection.getEndIndex());
    }

    @Override
    public void setMemento(Memento memento) {
        this.engine.getSelection().setBeginIndex(((CutMemento) memento).getBegin());
        this.engine.getSelection().setEndIndex(((CutMemento) memento).getEnd());
    }
}
