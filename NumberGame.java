import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NumberGame {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Random rnd = new Random();

int min = 1;
int max = 100;

int maxAttempts = 10;

int roundsPlayed = 0;
int roundsWon = 0;
int totalScore = 0;
int totalAttemptsForWins = 0;

System.out.println("Number Game");
System.out.printf("Guess the number from %d to %d.%n", min, max);
if (maxAttempts > 0) {
System.out.printf("You have up to %d attempts per round.%n", maxAttempts);
} else {
System.out.println("You have unlimited attempts per round.");
}

boolean playAgain = true;
while (playAgain) {
roundsPlayed++;
int target = rnd.nextInt(max - min + 1) + min;
int attempts = 0;
boolean won = false;

System.out.printf("%nRound %d: I have chosen a number between %d and %d. Start guessing!%n", roundsPlayed,
min, max);

while (true) {

if (maxAttempts > 0 && attempts >= maxAttempts) {
System.out.println("You've used all attempts for this round.");
break;
}

System.out.print("Enter your guess: ");
int guess;
try {
guess = sc.nextInt();
} catch (InputMismatchException ime) {

System.out.println("Please enter a valid integer.");
sc.nextLine();
continue;
}

attempts++;

if (guess == target) {
System.out.printf("Correct! You guessed it in %d attempt%s.%n", attempts, attempts == 1 ? "" : "s");
won = true;
break;
} else if (guess < target) {
System.out.println("Too low. Try again.");
} else {
System.out.println("Too high. Try again.");
}
}
if (won) {
roundsWon++;
totalAttemptsForWins += attempts;

int roundScore;
if (maxAttempts > 0) {
roundScore = Math.max(0, (maxAttempts - attempts + 1));
} else {
roundScore = Math.max(0, (100 - attempts));
}
totalScore += roundScore;
System.out.printf("You earned %d point%s this round.%n", roundScore, roundScore == 1 ? "" : "s");
} else {
System.out.printf("Round over. The number was %d.%n", target);
}

System.out.print("Play another round? (y/n): ");
String answer = sc.next().trim().toLowerCase();
if (!answer.equals("y") && !answer.equals("yes")) {
playAgain = false;
}
}
System.out.println("\nGame Summary");
System.out.printf("Rounds played: %d%n", roundsPlayed);
System.out.printf("Rounds won:    %d%n", roundsWon);
System.out.printf("Total score:   %d%n", totalScore);
if (roundsWon > 0) {
double avgAttempts = (double) totalAttemptsForWins / roundsWon;
System.out.printf("Average attempts per win: %.2f%n", avgAttempts);
}
System.out.println("Thanks for playing!");
sc.close();
}
}
