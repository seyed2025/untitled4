public class Main {
    public static void main(String[] args) {
        Game game = new Game();   // skapar spelet
        Player player = new Player(); // skapar spelaren

        boolean vinst = false;

        System.out.println("Jag tänker på ett tal mellan 1 och 10. Kan du gissa det?");

        while (!vinst) {
            int gissning = player.makeGuess(); // spelaren gissar
            vinst = game.gissa(gissning);      // spelet kollar gissningen
        }
    }
}

