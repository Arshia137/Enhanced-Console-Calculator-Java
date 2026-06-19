import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // calculator code
        while(true) {
            try {
                System.out.println("===== CALCULATOR =====");
                System.out.println("1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.println("5. Square Root");
                System.out.println("6. Power");
                System.out.println("7. Celsius to Fahrenheit");
                System.out.println("8. Fahrenheit to Celsius");
                System.out.println("9. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter first number: ");
                        double num1;
                        num1 = sc.nextDouble();

                        System.out.print("Enter second number: ");
                        double num2;
                        num2 = sc.nextDouble();

                        System.out.println("Result = %.2f%n" + (num1 + num2));
                        break;

                    case 2:
                        System.out.print("Enter first number: ");
                        num1 = sc.nextDouble();

                        System.out.print("Enter second number: ");
                        num2 = sc.nextDouble();

                        System.out.println("Result = %.2f%n" + (num1 - num2));
                        break;

                    case 3:
                        System.out.print("Enter first number: ");
                        num1 = sc.nextDouble();

                        System.out.print("Enter second number: ");
                        num2 = sc.nextDouble();

                        System.out.println("Result = %.2f%n" + (num1 * num2));
                        break;

                    case 4:
                        System.out.print("Enter first number: ");
                        num1 = sc.nextDouble();

                        System.out.print("Enter second number: ");
                        num2 = sc.nextDouble();

                        if (num2 == 0) {
                            System.out.println("Cannot divide by zero");
                        } else {
                            System.out.println("Result = %.2f%n" + (num1 / num2));
                        }
                        break;
                    case 5:
                        System.out.print("Enter a number: ");
                        double number = sc.nextDouble();

                        if (number < 0) {
                            System.out.println("Square root of negative number is not possible");
                        } else {
                            System.out.println("Result = %.2f%n" + Math.sqrt(number));
                        }
                        break;
                    case 6:
                        System.out.print("Enter base number: ");
                        double base = sc.nextDouble();

                        System.out.print("Enter exponent: ");
                        double exponent = sc.nextDouble();

                        System.out.println("Result = %.2f%n" + Math.pow(base, exponent));
                        break;
                    case 7:
                        System.out.print("Enter temperature in Celsius: ");
                        double celsius = sc.nextDouble();

                        double fahrenheit = (celsius * 9 / 5) + 32;

                        System.out.println("Temperature in Fahrenheit = " + fahrenheit);
                        break;
                    case 8:
                        System.out.print("Enter temperature in Fahrenheit: ");
                        double fahr = sc.nextDouble();

                        double cel = (fahr - 32) * 5 / 9;

                        System.out.println("Temperature in Celsius = " + cel);
                        break;
                    case 9:
                        System.out.println("Thank you for using Calculator!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice");
                }
            }
            catch(Exception e) {
                System.out.println("Invalid Input! Please enter numbers only.");
                sc.nextLine();
            }

            System.out.print("Do you want to continue? (Y/N): ");
            char ch = sc.next().charAt(0);

            if (ch == 'N' || ch == 'n') {
                break;
            }
        }
        sc.close();
    }
}