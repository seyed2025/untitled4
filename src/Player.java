import java.util.Scanner;

public class Player {
    private Scanner scanner = new Scanner(System.in);

    // Hämtar spelarens gissning
    public int makeGuess() {
        System.out.print("Din gissning: ");
        return scanner.nextInt();
    }
}
