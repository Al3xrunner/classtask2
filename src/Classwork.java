import java.util.Scanner;

public class Classwork {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ask name
        System.out.print("What is your name? ");
        String name = sc.nextLine().trim();

        // ask hours 
        System.out.print("How many hours did you work on SDT100? ");
        double hours = sc.nextDouble();

        // count 
        long seconds = Math.round(hours * 3600);

        // output
        System.out.println("Dear " + name + ", you spent " + seconds + " seconds on your home task.");

        
        sc.nextLine(); 

        // what felt hardest
        System.out.print("What was the hardest part? ");
        String hardest = sc.nextLine();

        // how do you feel
        System.out.print("How do you feel now (1-10)? ");
        int mood = sc.nextInt();

        // print info
        System.out.println("\nThanks, " + name + "!");
        System.out.println("Hardest part: " + hardest);
        System.out.println("Mood: " + mood + "/10");
        sc.close();
    }
}
