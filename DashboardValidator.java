public class DashboardValidator {
    private static final String GMAIL_SUFFIX = "@gmail.com";

    public static boolean isValidUsername(String username) {
        if (username == null) {
            return false;
        }
        if (!username.endsWith(GMAIL_SUFFIX)) {
            return false;
        }
        if (username.length() <= GMAIL_SUFFIX.length()) {
            return false;
        }

        char firstChar = username.charAt(0);
        if (!Character.isLetter(firstChar)) {
            return false;
        }

        String localPart = username.substring(0, username.length() - GMAIL_SUFFIX.length());
        return !localPart.trim().isEmpty();
    }

    public static boolean isValidVoteOption(String voteOption) {
        return voteOption != null && !voteOption.trim().isEmpty();
    }

    public static void main(String[] args) {
        String sampleUsername = "admin@gmail.com";
        String sampleVote = "Candidate A";

        System.out.println("Username valid: " + isValidUsername(sampleUsername));
        System.out.println("Vote option valid: " + isValidVoteOption(sampleVote));
    }
}
