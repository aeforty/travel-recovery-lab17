import java.math.BigDecimal;

public class Tour {
    private String title;
    private BigDecimal price;
    private int durationDays;
    private String season;
    private TourStatus status;

    public Tour(String title, BigDecimal price, int durationDays, String season, TourStatus status) {
        this.title = title;
        this.price = price;
        this.durationDays = durationDays;
        this.season = season;
        this.status = status;
    }

    public String getTitle() { return title; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public int getDurationDays() { return durationDays; }
    public String getSeason() { return season; }
    public TourStatus getStatus() { return status; }
    public void setStatus(TourStatus status) { this.status = status; }
}
// ҚАТЕ БАҒА: барлық турға 0 тг қойылды
