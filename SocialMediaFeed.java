// File: SocialMediaFeed.java
class SocialMediaPost {
    protected String author, content, time;

    public SocialMediaPost(String author, String content, String time) {
        this.author = author;
        this.content = content;
        this.time = time;
    }

    public void display() {
        System.out.println(author + " posted: " + content + " at " + time);
    }
}

class InstagramPost extends SocialMediaPost {
    private int likes;

    public InstagramPost(String author, String content, String time, int likes) {
        super(author, content, time);
        this.likes = likes;
    }

    @Override
    public void display() {
        System.out.println("📸 Instagram: " + content + " (#hashtags) by @" + author + " ♥ " + likes + " likes");
    }
}

class TwitterPost extends SocialMediaPost {
    private int retweets;

    public TwitterPost(String author, String content, String time, int retweets) {
        super(author, content, time);
        this.retweets = retweets;
    }

    @Override
    public void display() {
        System.out.println("🐦 Tweet: " + content + " (" + content.length() + " chars) by @" + author + " 🔁 " + retweets + " retweets");
    }
}

class LinkedInPost extends SocialMediaPost {
    private int connections;

    public LinkedInPost(String author, String content, String time, int connections) {
        super(author, content, time);
        this.connections = connections;
    }

    @Override
    public void display() {
        System.out.println("💼 LinkedIn: " + content + " by " + author + " | Connections: " + connections);
    }
}

public class SocialMediaFeed {
    public static void main(String[] args) {
        SocialMediaPost[] feed = {
            new InstagramPost("john", "Beach vibes", "10:00 AM", 120),
            new TwitterPost("codeNinja", "Java > Python?", "11:15 AM", 75),
            new LinkedInPost("Dr. Smith", "Published new research!", "2:00 PM", 500)
        };

        for (SocialMediaPost post : feed) {
            post.display();
        }
    }
}