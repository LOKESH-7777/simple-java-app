public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Java CI/CD Application Started...");

        for (int i = 1; i <= 10; i++) {
            Thread.sleep(3000);
            System.out.println("Hello from Jenkins CI/CD Pipeline! Count: " + i);
        }

        System.out.println("Application Finished!");
    }
}