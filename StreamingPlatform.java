// File: StreamingPlatform.java
class Content {
    protected String title;
    public Content(String title) { this.title = title; }
}

class Movie extends Content {
    int duration;
    public Movie(String title, int duration) { super(title); this.duration = duration; }
    public void showInfo() { System.out.println("🎬 Movie: " + title + " (" + duration + " mins)"); }
}

class TVSeries extends Content {
    int seasons;
    public TVSeries(String title, int seasons) { super(title); this.seasons = seasons; }
    public void showInfo() { System.out.println("📺 Series: " + title + " with " + seasons + " seasons"); }
}

class Documentary extends Content {
    String topic;
    public Documentary(String title, String topic) { super(title); this.topic = topic; }
    public void showInfo() { System.out.println("🎥 Documentary: " + title + " about " + topic); }
}

public class StreamingPlatform {
    public static void main(String[] args) {
        Content c = new Movie("Inception", 148); // Upcast
        // Downcasting to access specific methods
        if (c instanceof Movie) {
            Movie m = (Movie) c;
            m.showInfo();
        }
    }
}