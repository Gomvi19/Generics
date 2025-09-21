public class Episode {
    private String title;
    private float runTime;
    private String summary;

    //constructor
    public Episode(String title, float runTime, String summary) {
        this.title = title;
        this.runTime = runTime;
        this.summary = summary;
    }

    //setters and getters
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public float getRunTime() {
        return runTime;
    }
    public void setRunTime(float runTime) {
        this.runTime = runTime;
    }
    public String getSummary() {
        return summary;
    }
    public void setSummary(String summary) {
        this.summary = summary;
    }


    //to string

    @Override
    public String toString() {
        return "Episode{" +
                "title='" + title + '\'' +
                ", runTime=" + runTime +
                ", summary='" + summary + '\'' +
                '}';
    }
}
