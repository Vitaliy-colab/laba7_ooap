import java.util.Stack;

public class User {
    private Calculator calculator = new Calculator();
    private Stack<Command> history = new Stack<>();
    private Stack<Command> redoStack = new Stack<>();

    public void compute(char operator, double operand) {
        Command command = new CalculatorCommand(calculator, operator, operand);
        command.execute();
        history.push(command);
        redoStack.clear(); // Нова дія очищує можливість повтору
    }

    public void undo() {
        if (!history.isEmpty()) {
            System.out.print("Скасування: ");
            Command command = history.pop();
            command.undo();
            redoStack.push(command);
        } else {
            System.out.println("Немає дій для скасування.");
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            System.out.print("Повторення: ");
            Command command = redoStack.pop();
            command.execute();
            history.push(command);
        } else {
            System.out.println("Немає дій для повторення.");
        }
    }
}