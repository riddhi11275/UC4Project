public class UC4BannerApp {

    public static void main(String[] args) {

        String[] banner = {
                "***********************",
                "*                     *",
                "*     WELCOME TO      *",
                "*      UC4 BANNER     *",
                "*                     *",
                "***********************"
        };

        for (String line : banner) {
            System.out.println(line);
        }

        System.out.println("\nUsing String.join():");
        String fullBanner = String.join("\n", banner);
        System.out.println(fullBanner);
    }
}