public class Level1_NullPointerDemo {

    // Method to generate exception
    public static void generateException() {
        String text = null;
        System.out.println(text.length()); // crash
    }

    // Method to handle exception
    public static void handleException() {
        try {
            String text = null;
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Exception handled: " + e);
        }
    }

    public static void main(String[] args) {

        // Uncomment to see crash
        // generateException();

        // Safe version
        handleException();
    }
}