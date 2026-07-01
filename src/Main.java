import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secret = random.nextInt(100)+1;
        int maxAttempt = 10;
        boolean found = false;

        for (int attempt=1 ; attempt<=maxAttempt; attempt++){

            System.out.print(attempt+" attempt: ");
            int guess = scanner.nextInt();

            if (guess == secret){
                System.out.println("***************************");
                System.out.println("      !!! Winner !!!");
                System.out.println("***************************");
                found = true;
                break;
            }else if (guess > secret){
                System.out.println("Enter smaller number !");
            }else {
                System.out.println("Enter bigger number !");
            }
            System.out.println("Attempts left: "+(maxAttempt-attempt));
        }
        if (!found){
            System.out.println("*************************************");
            System.out.println("!!! you Lost !!!");
            System.out.println("Secret number was: "+secret);
        }
    }
}