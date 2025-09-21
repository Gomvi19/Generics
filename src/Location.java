public class Location {
    private String location;
    private double milesFromCityHall;
    private String communityEvent;

    public Location(String location, double milesFromCityHall, String communityEvent) {
        this.location = location;
        this.milesFromCityHall = milesFromCityHall;
        this.communityEvent = communityEvent;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public double getMilesFromCityHall() {
        return milesFromCityHall;
    }
    public void setMilesFromCityHall(double milesFromCityHall) {
        this.milesFromCityHall = milesFromCityHall;
    }
    public String getCommunityEvent() {
        return communityEvent;
    }
    public void setCommunityEvent(String communityEvent) {
        this.communityEvent = communityEvent;
    }

    @Override
    public String toString() {
        return "Location{" +
                "location='" + location + '\'' +
                ", milesFromCityHall=" + milesFromCityHall +
                ", communityEvent='" + communityEvent + '\'' +
                '}';
    }
}
