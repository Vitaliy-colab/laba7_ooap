import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        User user = new User();
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Інтерактивний калькулятор (Command Pattern) ---");

        while (true) {
            System.out.println("\nОберіть дію:");
            System.out.println("1. Додати (+)");
            System.out.println("2. Відняти (-)");
            System.out.println("3. Помножити (*)");
            System.out.println("4. Поділити (/)");
            System.out.println("5. Скасувати (Undo)");
            System.out.println("6. Повторити (Redo)");
            System.out.println("0. Вихід");
            System.out.print("> ");

            String choice = scanner.nextLine();

            if (choice.equals("0")) break;

            if (choice.equals("5")) {
                user.undo();
                continue;
            }
            if (choice.equals("6")) {
                user.redo();
                continue;
            }

            char op = ' ';
            switch (choice) {
                case "1": op = '+'; break;
                case "2": op = '-'; break;
                case "3": op = '*'; break;
                case "4": op = '/'; break;
                default:
                    System.out.println("Невірний вибір.");
                    continue;
            }

            System.out.print("Введіть число: ");
            try {
                double val = Double.parseDouble(scanner.nextLine());
                user.compute(op, val);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть коректне число.");
            }
        }
        System.out.println("Програму завершено.");
        scanner.close();
    }
}