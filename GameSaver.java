import java.io.*;

public class GameSaver {

    private static final String FILE_NAME = "gameSave.txt";

    public static void saveGame(Civilization player, Civilization enemy, boolean isPlayerTurn) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            // Player Civ
            pw.println("PLAYER," + player.getName() + "," +
                    player.getPopulation() + "," +
                    player.getFood() + "," +
                    player.getGold() + "," +
                    player.getArmyStrength() + "," +
                    player.getDefense());

            // Enemy Civ
            pw.println("ENEMY," + enemy.getName() + "," +
                    enemy.getPopulation() + "," +
                    enemy.getFood() + "," +
                    enemy.getGold() + "," +
                    enemy.getArmyStrength() + "," +
                    enemy.getDefense());

            // Turn Info
            pw.println("TURN," + (isPlayerTurn ? "PLAYER" : "ENEMY"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String[] loadGame() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return null;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String playerLine = br.readLine();
            String enemyLine = br.readLine();
            String turnLine = br.readLine();

            return new String[]{playerLine, enemyLine, turnLine};

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}

