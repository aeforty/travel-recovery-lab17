import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class RouteService {
    public List<Tour> searchByTitle(List<Tour> tours, String query) {
        List<Tour> result = new ArrayList<>();
        for (Tour tour : tours) {
            if (tour.getTitle() != null && tour.getTitle().toLowerCase().contains(query.toLowerCase())) {
                result.add(tour);
            }
        }
        return result;
    }

    public List<Tour> filterBySeason(List<Tour> tours, String season) {
        List<Tour> result = new ArrayList<>();
        for (Tour tour : tours) {
            if (tour.getSeason() != null && tour.getSeason().equalsIgnoreCase(season)) {
                result.add(tour);
            }
        }
        return result;
    }

    public BigDecimal calculateRouteCost(Tour tour, BigDecimal transportCost, BigDecimal guideFee) {
        BigDecimal base = tour.getPrice() != null ? tour.getPrice() : BigDecimal.ZERO;
        BigDecimal tr = transportCost != null ? transportCost : BigDecimal.ZERO;
        BigDecimal gd = guideFee != null ? guideFee : BigDecimal.ZERO;
        return base.add(tr).add(gd);
    }
}
