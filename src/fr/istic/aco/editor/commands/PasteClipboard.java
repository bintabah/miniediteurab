package fr.istic.aco.editor.commands;

import fr.istic.aco.editor.Engine;
import fr.istic.aco.editor.Recorder;
import fr.istic.aco.editor.mementos.Memento;
import fr.istic.aco.editor.mementos.PasteClipboardMemento;

public class PasteClipboard implements Command {
    private Engine engine;
    private Recorder recorder;
    private Memento m;

    public PasteClipboard(Engine engine, Recorder recorder) {
        this.engine = engine;
        this.recorder = recorder;
    }

    @Override
    public void execute() {
        engine.pasteClipboard();
        System.out.println("Clipboard pasted!");
        System.out.println("BufferContents = " + this.engine.getBufferContents() + "\n");
        
        if(recorder.isRecording()){
            recorder.save(this);
        }else if(recorder.isReplaying()){
            System.out.println("Replaying PasteClipboard Command");
        }
    }

    @Override
    public Memento getMemento(){
         this.m = new PasteClipboardMemento(this.engine.getSelection().getBeginIndex(), this.engine.getSelection().getEndIndex());
         return m;
    }

    @Override
    public void setMemento(Memento memento){
        this.engine.getSelection().setBeginIndex(((PasteClipboardMemento) memento).getBeginIndex());
        this.engine.getSelection().setEndIndex(((PasteClipboardMemento) memento).getEndIndex());
    }
}
