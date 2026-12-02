import java.util.Scanner;
import java.util.Random;
public class GuessGame{

public static void main(String ...args){
Random random = new Random();
Scanner scanner = new Scanner(System.in);
int correctGuess=random.nextInt(100);
int attempt = 1;
int number = 0;
System.out.println(correctGuess);
while(number != correctGuess){
System.out.print("Enter a number");
number = scanner.nextInt();
if(number == correctGuess){break;}
if(number < correctGuess){
System.out.println("Lower ! Try Again");
attempt++;
}else if(number > correctGuess){
System.out.println("Higher ! Try Again");
attempt++;
}else{
System.out.println("Invalid Input");
}
}
System.out.printf("You won :) after %d Attempts%n",attempt);
}
}
