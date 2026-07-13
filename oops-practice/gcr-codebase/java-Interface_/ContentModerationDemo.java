interface TextModeration {
    boolean isOffensive(String post);

    default void displayModerationPolicy() {
        System.out.println("Text policy: block abusive or offensive language.");
    }
}

interface SpamDetection {
    boolean isSpam(String post);

    default void displayModerationPolicy() {
        System.out.println("Spam policy: block repetitive promotional content.");
    }
}

class ContentModerator implements TextModeration, SpamDetection {
    static boolean containsRestrictedWords(String post) {
        String lowerCasePost = post.toLowerCase();
        return lowerCasePost.contains("hate") || lowerCasePost.contains("abuse") || lowerCasePost.contains("banned");
    }

    @Override
    public boolean isOffensive(String post) {
        return containsRestrictedWords(post);
    }

    @Override
    public boolean isSpam(String post) {
        String lowerCasePost = post.toLowerCase();
        return lowerCasePost.contains("buy now") || lowerCasePost.contains("click here") || lowerCasePost.contains("free money");
    }

    @Override
    public void displayModerationPolicy() {
        TextModeration.super.displayModerationPolicy();
        SpamDetection.super.displayModerationPolicy();
        System.out.println("Content moderation combines text safety and spam detection.");
    }
}

public class ContentModerationDemo {

    public static void main(String[] args) {
        String[] posts = {
                "Buy now and get free money",
                "I hate this service",
                "Hello everyone, good morning",
                "Click here for banned rewards"
        };

        ContentModerator moderator = new ContentModerator();
        moderator.displayModerationPolicy();

        for (String post : posts) {
            if (moderator.isSpam(post)) {
                System.out.println("SPAM: " + post);
            } else if (moderator.isOffensive(post)) {
                System.out.println("OFFENSIVE: " + post);
            } else {
                System.out.println("VALID: " + post);
            }
        }
    }
}