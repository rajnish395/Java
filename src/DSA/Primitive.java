package DSA;

public class Primitive {
    public static void main(String[] args) {
       /*int RollNo = 64;
        char Name = 'A';
        float Marks = 75.5f;
        double LargeDecimalNumbers = 123456789.123456789;
        long LargeInteger = 1234567890123456789L;
        boolean IsPassed = true;
        System.out.println("Roll No: " + RollNo);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Large Decimal Numbers: " + LargeDecimalNumbers);
        System.out.println("Large Integer: " + LargeInteger);
        System.out.println("Is Passed: " + IsPassed);*/

        try (java.util.Scanner input = new java.util.Scanner(System.in)) {
            System.out.println("Enter the Roll No:");
            int rollNo = input.nextInt();
            rollNo = rollNo * 10;
            System.out.println("Your Roll No is: " + rollNo);
        }        
    }
}
