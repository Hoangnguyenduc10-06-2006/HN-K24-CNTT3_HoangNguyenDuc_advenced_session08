package Gioi.Gioi1;


import java.util.Stack;

public class RemoteControl {
    private Command[] slots;
    private Stack<Command> history = new Stack<>();

    public RemoteControl(int numSlots) {
        slots = new Command[numSlots];
    }

    public void setCommand(int slot, Command command){
        slots[slot] = command;
        System.out.println("Đã gán " + command.getClass().getSimpleName() + " cho nút " + slot);
    }

    public void pressButton(int slot) {
        if (slots[slot] != null) {
            slots[slot].execute();
            history.push(slots[slot]);
        } else {
            System.out.println("Nút " + slot + " chưa gán lệnh");
        }
    }

    public void pressUndo() {
        if (!history.isEmpty()) {
            Command last = history.pop();
            System.out.print("Undo: ");
            last.undo();
        } else {
            System.out.println("Không có lệnh để Undo");
        }
    }

}
