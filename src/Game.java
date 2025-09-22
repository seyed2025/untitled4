import java.util.Random;

public class Game {
    private int hemligtTal;
    private boolean klart = false;

    // Konstruktor: skapar ett nytt slumpat tal
    public Game() {
        Random random = new Random();
        hemligtTal = random.nextInt(10) + 1; // 1–10
    }

    // Metod för att gissa
    public boolean gissa(int tal) {
        if (tal < hemligtTal) {
            System.out.println("För lågt!");
        } else if (tal > hemligtTal) {
            System.out.println("För högt!");
        } else {
            System.out.println("Rätt! Du vann!");
            klart = true;
        }
        return klart;
    }
}
