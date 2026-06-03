import java.util.Scanner;
class GuessGame
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = 50;
        int guess;
        System.out.println("Guess the Number");
        do {
            guess = sc.nextInt();
            if(guess > number)
            {
                System.out.println("Too high");
            }
            else if(guess < number)
            {
                System.out.println("Too Low");
            }
            else
            {
                System.out.println("Correct Guess");
            }
        }while(guess != number);
        sc.close();
    }
}
