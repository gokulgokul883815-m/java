public class Q4_ApplicationConfiguration {
    static final String APPLICATION_NAME = "Student Portal";
    static final String VERSION = "2.1";
    static final int MAX_USER_SESSIONS = 500;

    static void displayConfiguration() {
        System.out.println("Application: " + APPLICATION_NAME);
        System.out.println("Version: " + VERSION);
        System.out.println("Maximum user sessions: " + MAX_USER_SESSIONS);
    }

    static boolean supportsVersion(String requestedVersion) {
        return VERSION.equals(requestedVersion);
    }

    public static void main(String[] args) {
        displayConfiguration();

        String requestedVersion = "2.1";
        if (supportsVersion(requestedVersion)) {
            System.out.println("Version " + requestedVersion + " is supported.");
        } else {
            System.out.println("Version " + requestedVersion + " is not supported.");
        }
    }
}
