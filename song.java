public class song {

    // attributes of the song [cite: 109]
    private String title;
    private double duration;

    // constructor to initialize fields [cite: 109]
    public song(String title, double duration) {
        this.title = title;
        this.duration = duration;
    }

    // getters and setters for requirements [cite: 110]
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    // method to show song info [cite: 109]
    public String toString() {
        return "Song: " + title + " | Time: " + duration + " min";
    }

}
