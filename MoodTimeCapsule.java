import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class MoodTimeCapsule {
    private static final Path SAVE_FILE = Path.of("capsules.txt");
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

    public static void main(String[] args) {
        System.out.println("=== Mood Time Capsule ===");
        showPastCapsules();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("How are you feeling today? ");
            String mood = scanner.nextLine().trim();

            System.out.print("What is one little thing you want to remember? ");
            String memory = scanner.nextLine().trim();

            String capsule = LocalDateTime.now().format(DATE_FORMAT)
                    + " | Mood: " + mood
                    + " | Remember: " + memory
                    + System.lineSeparator();

            Files.writeString(SAVE_FILE, capsule, StandardCharsets.UTF_8,
                    java.nio.file.StandardOpenOption.CREATE,
                    java.nio.file.StandardOpenOption.APPEND);

            System.out.println("\nYour capsule is saved. Come back another day to read it!");
        } catch (IOException e) {
            System.out.println("Could not save your capsule: " + e.getMessage());
        }
    }

    private static void showPastCapsules() {
        try {
            if (!Files.exists(SAVE_FILE)) {
                System.out.println("No old capsules yet. This is your first one!\n");
                return;
            }

            List<String> capsules = Files.readAllLines(SAVE_FILE, StandardCharsets.UTF_8);
            if (capsules.isEmpty()) {
                System.out.println("No old capsules yet. This is your first one!\n");
                return;
            }

            System.out.println("\nA note from your past self:");
            for (String capsule : capsules) {
                System.out.println("  " + capsule);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("I couldn't read old capsules: " + e.getMessage());
        }
    }
}