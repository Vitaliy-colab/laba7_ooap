public class CalculatorCommand implements Command {
    private char operator;
    private double operand;
    private Calculator calculator;

    public CalculatorCommand(Calculator calculator, char operator, double operand) {
        this.calculator = calculator;
        this.operator = operator;
        this.operand = operand;
    }

    @Override
    public void execute() {
        calculator.operation(operator, operand);
    }

    @Override
    public void undo() {
        // Виконуємо зворотну операцію для скасування
        calculator.operation(undoOperator(operator), operand);
    }

    private char undoOperator(char operator) {
        switch (operator) {
            case '+': return '-';
            case '-': return '+';
            case '*': return '/';
            case '/': return '*';
            default: return ' ';
        }
    }
}