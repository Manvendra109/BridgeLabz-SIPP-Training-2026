interface StreamingService {
    void streamMovie(String movieName);

    default void showSubscriptionDetails() {
        System.out.println("Streaming subscription: Standard plan");
    }
}

interface GamingService {
    void playGame(String gameName);

    default void showSubscriptionDetails() {
        System.out.println("Gaming subscription: Premium plan");
    }
}

class SmartTV implements StreamingService, GamingService {
        @Override
        public void streamMovie(String movieName) {
            System.out.println("Streaming movie: " + movieName);
        }

        @Override
        public void playGame(String gameName) {
            System.out.println("Playing game: " + gameName);
        }

        @Override
        public void showSubscriptionDetails() {
            StreamingService.super.showSubscriptionDetails();
            GamingService.super.showSubscriptionDetails();
            System.out.println("Combined subscription details resolved in SmartTV.");
        }

        void displayContent(String[] movieNames, String[] gameNames) {
            System.out.println("Available movies:");
            for (String movieName : movieNames) {
                streamMovie(movieName);
            }

            System.out.println("Available games:");
            for (String gameName : gameNames) {
                playGame(gameName);
            }
        }
    }

public class SmartTVDemo {

    public static void main(String[] args) {
        SmartTV smartTV = new SmartTV();
        String[] movieNames = {"Interstellar", "Inception", "The Matrix"};
        String[] gameNames = {"FIFA", "Spider-Man", "Minecraft"};

        smartTV.showSubscriptionDetails();
        smartTV.displayContent(movieNames, gameNames);
    }
}