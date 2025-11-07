package model;

import java.util.Stack;

public class OrderHistory {
    private Stack<OrderCommand> history = new Stack<>();

    public void execute(OrderCommand command) {
        command.execute();
        history.push(command);
    }

    public void undo() {
        if (!history.isEmpty()) {
            OrderCommand command = history.pop();
            command.undo();
        }
    }
    
    public void clear() {
        history.clear();
    }
    
    public boolean canUndo() {
        return !history.isEmpty();
    }
    
    public int getHistorySize() {
        return history.size();
    }
}