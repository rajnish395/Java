package DSA;

public class TypeCasting {
    public static void main(String[] args) {
        try (java.util.Scanner input = new java.util.Scanner(System.in)) {
            float num = input.nextFloat();
            System.out.println("The number you entered is: " + num);//automatically it converts the int to float because of the data type of num is float
            //  or we can say that it is implicitly type casting
           //if we want to convert float to int then we can do it by type casting only
            int num2 = (int) 67.67f;
            System.out.println("The number after type casting is: " + num2);
        }
    }
}
