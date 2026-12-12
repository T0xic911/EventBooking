package events;

public class Concert extends Event {
    private String artist;
    private double stageFee;

    public Concert(double basePrice, String eventCode, String title, String artist, double stageFee) {
        super(basePrice, eventCode, title);
        setArtist(artist);
        setStageFee(stageFee);
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        if (artist == null || artist.trim().isEmpty()) {
            throw new IllegalArgumentException("Artist cannot be empty");
        }
        this.artist = artist;
    }

    public double getStageFee() {
        return stageFee;
    }

    public void setStageFee(double stageFee) {
        if (stageFee < 0) {
            throw new IllegalArgumentException("Stage Fee Must be Positive number!");
        }
        this.stageFee = stageFee;
    }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + stageFee;
    }
}