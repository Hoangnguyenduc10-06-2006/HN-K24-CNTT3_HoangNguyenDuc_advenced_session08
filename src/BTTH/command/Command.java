package BTTH.command;

public interface Command {
    void excute();
    void undo();
    void redo();
}
