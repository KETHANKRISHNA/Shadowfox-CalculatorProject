import java.math.*;
import java.util.*;
public class ConsoleCalculator {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("--- Shadowfox Calculator ---");
        while (true) {
            try {
                System.out.println("\n1.Basic 2.Scientific 3.Temp 4.Currency 0.Exit");
                if (!sc.hasNextInt()) { System.out.println("Invalid input"); sc.nextLine(); continue; }
                int ch = sc.nextInt();
                if (ch == 0) break;
                switch (ch) {
                    case 1: basic(); break;
                    case 2: scientific(); break;
                    case 3: temp(); break;
                    case 4: currency(); break;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
            sc.nextLine();
            System.out.print("Continue? (yes/no): ");
            if (!sc.nextLine().equalsIgnoreCase("yes")) break;
        }
        sc.close();
        System.out.println("Thank you!");
    }
    static void basic() {
        System.out.print("Enter num1: "); BigDecimal a = sc.nextBigDecimal();
        System.out.print("Op(+ - * /): "); char op = sc.next().charAt(0);
        System.out.print("Enter num2: "); BigDecimal b = sc.nextBigDecimal();
        switch (op) {
            case '+': System.out.println(a.add(b)); break;
            case '-': System.out.println(a.subtract(b)); break;
            case '*': System.out.println(a.multiply(b)); break;
            case '/':
                if (b.compareTo(BigDecimal.ZERO) == 0) System.out.println("Divide by zero");
                else System.out.println(a.divide(b, MathContext.DECIMAL128));
                break;
            default: System.out.println("Invalid op");
        }
    }
    static void scientific() {
        System.out.print("Enter number: "); double x = sc.nextDouble();
        System.out.println("1.Sqrt 2.Power");
        int c = sc.nextInt();
        if (c == 1)
            System.out.println(x < 0 ? "Invalid sqrt" : Math.sqrt(x));
        else if (c == 2) {
            System.out.print("Exponent: ");
            System.out.println(Math.pow(x, sc.nextDouble()));
        } else System.out.println("Invalid");
    }
    static void temp() {
    System.out.println("1.Celsius->Fahrenheit  2.Fahrenheit->Celsius");
    int ch = sc.nextInt();
    System.out.print("Enter value: ");
    BigDecimal t = sc.nextBigDecimal();
    switch (ch) {
        case 1:
            System.out.println("F: " + t.multiply(new BigDecimal("1.8"))
                                        .add(new BigDecimal("32")));
            break;
        case 2:
            System.out.println("C: " + t.subtract(new BigDecimal("32"))
                                        .multiply(new BigDecimal("5"))
                                        .divide(new BigDecimal("9"), MathContext.DECIMAL128));
            break;
        default:
            System.out.println("Invalid choice");
    }
}
    static void currency() {
        System.out.println("1.INR->USD 2.USD->INR 3.INR->EUR 4.EUR->INR");
        int op = sc.nextInt();
        System.out.print("Amount: ");
        BigDecimal amt = sc.nextBigDecimal();
        BigDecimal usd = new BigDecimal("83"), eur = new BigDecimal("90");
        switch (op) {
            case 1: System.out.println(amt.divide(usd, MathContext.DECIMAL128)); break;
            case 2: System.out.println(amt.multiply(usd)); break;
            case 3: System.out.println(amt.divide(eur, MathContext.DECIMAL128)); break;
            case 4: System.out.println(amt.multiply(eur)); break;
            default: System.out.println("Invalid");
        }
    }
}
