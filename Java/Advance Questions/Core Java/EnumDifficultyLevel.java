import java.util.Scanner;

enum DifficultyLevel {
    EASY(1),
    MEDIUM(2),
    HARD(3),
    EXPERT(4),
    LEGENDARY(5);

    private final int levelCode;

    DifficultyLevel(int levelCode) {
        this.levelCode = levelCode;
    }

    public int getLevelCode() {
        return levelCode;
    }

}

public class EnumDifficultyLevel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number between 1 to 5 to get the corresponding difficulty level:");
        int userInput = sc.nextInt();

        for (DifficultyLevel level : DifficultyLevel.values()) {
            if (level.getLevelCode() == userInput) {
                System.out.println("Difficulty Level: " + level + ", Level Code: " + level.getLevelCode());
            }
        }
        sc.close();
    }
}

// 1,2,3,4,5 are the level codes corresponding to EASY, MEDIUM, HARD, EXPERT, LEGENDARY difficulty levels respectively.
