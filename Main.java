import java.util.Random;
import java.util.Scanner;
public class RockPaperScissors {

    private enum Move
      {
        ROCK, PAPER, SCISSORS;

        public static Move fromString(String input) {
            if (input == null) return null;
            switch (input.trim().toLowerCase()) {
                case "r":
                case "rock":
                    return ROCK;
                case "p":
                case "paper":
                    return PAPER;
                case "s":
                case "scissors":
                case "scissor": 
                    return SCISSORS;
                default:
                    return null;
            }
        }
    }

    private final Random random;
    private final Scanner scanner;

    public RockPaperScissors() {
        random = new Random();
        scanner = new Scanner(System.in);
    }

    private Move getComputerMove() {
        Move[] values = Move.values();
        return values[random.nextInt(values.length)];
    }

    
    private int decideWinner(Move player, Move computer) {
        if (player == computer) return 0;


        switch (player) {
            case ROCK:
                return (computer == Move.SCISSORS) ? 1 : -1;
            case PAPER:
                return (computer == Move.ROCK) ? 1 : -1;
            case SCISSORS:
                return (computer == Move.PAPER) ? 1 : -1;
            default:
                return -1; 
        }
    }


    private void printWelcome() {
        System.out.println("=== Rock Paper Scissors ===");
        System.out.println("Enter one of: rock (r), paper (p), scissors (s)");
        System.out.println("Type 'quit' or 'q' to exit.");
        System.out.println();
    }


    public void run() {
        printWelcome();

        int playerWins = 0;
        int computerWins = 0;
        int ties = 0;

        while (true) {
            System.out.print("Your move (r/p/s or rock/paper/scissors) > ");
            String line = scanner.nextLine();
            if (line == null) break;
            String trimmed = line.trim();

     
            if (trimmed.equalsIgnoreCase("q") || trimmed.equalsIgnoreCase("quit") || trimmed.equalsIgnoreCase("exit")) {
                System.out.println("Exiting game...");
                break;
            }

            Move playerMove = Move.fromString(trimmed);
            if (playerMove == null) {
                System.out.println("Invalid input. Please type rock, paper, scissors (or r/p/s).");
                continue;
            }

            Move computerMove = getComputerMove();
            System.out.printf("Computer chose: %s%n", computerMove);

            int result = decideWinner(playerMove, computerMove);
            switch (result) {
                case 1:
                    System.out.println("You win this round!");
                    playerWins++;
                    break;
                case -1:
                    System.out.println("Computer wins this round.");
                    computerWins++;
                    break;
                case 0:
                    System.out.println("This round is a tie.");
                    ties++;
                    break;
            }

           
            System.out.printf("Score → You: %d | Computer: %d | Ties: %d%n", playerWins, computerWins, ties);
            System.out.println(); // blank line for readability
        }

        
        System.out.println();
        System.out.println("=== Final Score ===");
        System.out.printf("You: %d  Computer: %d  Ties: %d%n", playerWins, computerWins, ties);
        if (playerWins > computerWins) {
            System.out.println("Overall result: You WIN! Great job.");
        } else if (computerWins > playerWins) {
            System.out.println("Overall result: Computer WINS. Better luck next time.");
        } else {
            System.out.println("Overall result: It's a tie overall.");
        }

     
        scanner.close();
    }

    public static void main(String[] args) {
        RockPaperScissors game = new RockPaperScissors();
        game.run();
    }
}
