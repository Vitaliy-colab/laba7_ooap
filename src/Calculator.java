public class Calculator {
    private double currentValue = 0;

    public void operation(char operator, double operand) {
        switch (operator) {
            case '+': currentValue += operand; break;
            case '-': currentValue -= operand; break;
            case '*': currentValue *= operand; break;
            case '/':
                if (operand != 0) currentValue /= operand;
                else System.out.println("Помилка: Ділення на нуль.");
                break;
        }
        System.out.println("Поточний результат = " + currentValue);
    }

    public double getCurrentValue() {
        return currentValue;
    }
}