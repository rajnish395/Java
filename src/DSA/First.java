package DSA;

public class First {
    public static void main(String[] args) {
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            System.out.println("Enter the first number:");
            int sum1 = scanner.nextInt();
            System.out.println("Enter the second number:");
            int sum2 = scanner.nextInt();
            int sum = sum1 + sum2;
            System.out.println("The sum of the two numbers is: " + sum);
        }
    }
      }

