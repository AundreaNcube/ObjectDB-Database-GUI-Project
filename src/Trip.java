import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "trips")
public class Trip implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String tripName;
    private String destination;
    private String startDate;
    private double distance; //this number represents  distace in kilometers
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_registration_number")
    private Car car;
    
    public Trip() {
    }
    
    public Trip(String tripName, String destination, String startDate, double distance) {
        this.tripName = tripName;
        this.destination = destination;
        this.startDate = startDate;
        this.distance = distance;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTripName() {
        return tripName;
    }
    
    public void setTripName(String tripName) {
        this.tripName = tripName;
    }
    
    public String getDestination() {
        return destination;
    }
    
    public void setDestination(String destination) {
        this.destination = destination;
    }
    
    public String getStartDate() {
        return startDate;
    }
    
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }
    
    public double getDistance() {
        return distance;
    }
    
    public void setDistance(double distance) {
        this.distance = distance;
    }
    
    public Car getCar() {
        return car;
    }
    
    public void setCar(Car car) {
        this.car = car;
    }
    
    @Override
    public String toString() {
        return String.format("Trip Details:\n" +
                "ID: %d\n" +
                "Trip Name: %s\n" +
                "Destination: %s\n" +
                "Start Date: %s\n" +
                "Distance: %.2f km\n",
                id, tripName, destination, startDate, distance);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Trip trip = (Trip) obj;
        return id != null ? id.equals(trip.id) : trip.id == null;
    }
    
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}