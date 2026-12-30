package util;

public class ExceptionUtil {

    private ExceptionUtil() {
    }

    public static void handleDatabaseException(DatabaseException e) {

        System.out.println("\nDatabase operation failed.");
        System.out.println(e.getMessage());
        System.out.println("Please try again later.");
    }
}
