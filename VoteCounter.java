import java.util.Scanner;

public class VoteCounter {
    private static final String USERNAME_SUFFIX = "@gmail.com";
    private static final String VALID_USERNAME = "admin@gmail.com";
    private static final String VALID_PASSWORD = "admin123";

    private static int samsungVotes = 0;
    private static int iphoneVotes = 0;
    private static int pixelVotes = 0;

    public static boolean isValidUsername(String username) {
        if (username == null) {
            return false;
        }
        if (!username.endsWith(USERNAME_SUFFIX)) {
            return false;
        }
        if (username.length() <= USERNAME_SUFFIX.length()) {
            return false;
        }
        char firstChar = username.charAt(0);
        return Character.isLetter(firstChar);
    }

    public static boolean authenticate(String username, String password) {
        return VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password);
    }

    public static boolean castVote(String candidate) {
        if (candidate == null) {
            return false;
        }
        switch (candidate.trim().toLowerCase()) {
            case "samsung":
                samsungVotes++;
                return true;
            case "iphone":
                iphoneVotes++;
                return true;
            case "google pixel":
                pixelVotes++;
                return true;
            default:
                return false;
        }
    }

    public static int getVoteCount(String candidate) {
        if (candidate == null) {
            return 0;
        }
        switch (candidate.trim().toLowerCase()) {
            case "samsung":
                return samsungVotes;
            case "iphone":
                return iphoneVotes;
            case "google pixel":
                return pixelVotes;
            default:
                return 0;
        }
    }

    public static void printVoteCounts() {
        System.out.println("\nCurrent vote counts:");
        System.out.println("Samsung: " + samsungVotes);
        System.out.println("iPhone: " + iphoneVotes);
        System.out.println("Google Pixel: " + pixelVotes);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Phone Voting Portal ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (!isValidUsername(username)) {
            System.out.println("Invalid username. Username must start with a letter and end with '@gmail.com'.");
            scanner.close();
            return;
        }

        if (!authenticate(username, password)) {
            System.out.println("Authentication failed. Please check your username and password.");
            scanner.close();
            return;
        }

        System.out.println("Login successful. Please select a phone brand to vote for:");
        System.out.println("1. Samsung");
        System.out.println("2. iPhone");
        System.out.println("3. Google Pixel");
        System.out.print("Enter your choice: ");
        String choice = scanner.nextLine().trim();

        String candidate;
        switch (choice) {
            case "1":
                candidate = "Samsung";
                break;
            case "2":
                candidate = "iPhone";
                break;
            case "3":
                candidate = "Google Pixel";
                break;
            default:
                candidate = choice;
                break;
        }

        if (!castVote(candidate)) {
            System.out.println("Invalid vote option. Vote not recorded.");
            scanner.close();
            return;
        }

        System.out.println("Thank you! Your vote for " + candidate + " has been recorded.");
        printVoteCounts();
        scanner.close();
    }
}
