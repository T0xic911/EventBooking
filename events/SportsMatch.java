package events;

public class SportsMatch extends Event {
    private String homeTeam;
    private String awayTeam;
    private double stadiumSurcharge;

    public SportsMatch(double basePrice, String eventCode, String title, String homeTeam, String awayTeam,
            double stadiumSurcharge) {
        super(basePrice, eventCode, title);
        setHomeTeam(homeTeam);
        setAwayTeam(awayTeam);
        setStadiumSurcharge(stadiumSurcharge);
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public void setHomeTeam(String homeTeam) {
        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home Team name cannot be empty!");
        }
        this.homeTeam = homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public void setAwayTeam(String awayTeam) {
        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away Team name cannot be empty!");
        }
        this.awayTeam = awayTeam;
    }

    public double getStadiumSurcharge() {
        return stadiumSurcharge;
    }

    public void setStadiumSurcharge(double stadiumSurcharge) {
        if (stadiumSurcharge < 0) {
            throw new IllegalArgumentException("Stadium Charge must be a positive number!");
        }
        this.stadiumSurcharge = stadiumSurcharge;
    }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + stadiumSurcharge;
    }
}