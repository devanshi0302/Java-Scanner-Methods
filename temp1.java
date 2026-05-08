import java.util.Scanner;

public class temp2
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String Name = scn.nextLine();
        System.out.println("Helloo, " + Name + "!");
        scn.close();
    }
}