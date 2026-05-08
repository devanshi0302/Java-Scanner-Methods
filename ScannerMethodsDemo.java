import java.util.Scanner;

public class ScannerMethodsDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // nextBoolean()
        System.out.print("Enter boolean value (true/false): ");
        boolean boolValue = sc.nextBoolean();

        // nextByte()
        System.out.print("Enter byte value: ");
        byte byteValue = sc.nextByte();

        // nextDouble()
        System.out.print("Enter double value: ");
        double doubleValue = sc.nextDouble();

        // nextFloat()
        System.out.print("Enter float value: ");
        float floatValue = sc.nextFloat();

        // nextInt()
        System.out.print("Enter integer value: ");
        int intValue = sc.nextInt();

        // nextLong()
        System.out.print("Enter long value: ");
        long longValue = sc.nextLong();

        // nextShort()
        System.out.print("Enter short value: ");
        short shortValue = sc.nextShort();

        // next()
        System.out.print("Enter one word: ");
        String word = sc.next();

        // nextLine()
        sc.nextLine(); // clear buffer
        System.out.print("Enter full sentence: ");
        String sentence = sc.nextLine();

        // Output
        System.out.println("\n--- Output ---");
        System.out.println("Boolean: " + boolValue);
        System.out.println("Byte: " + byteValue);
        System.out.println("Double: " + doubleValue);
        System.out.println("Float: " + floatValue);
        System.out.println("Integer: " + intValue);
        System.out.println("Long: " + longValue);
        System.out.println("Short: " + shortValue);
        System.out.println("Word: " + word);
        System.out.println("Sentence: " + sentence);

        sc.close();
    }
}