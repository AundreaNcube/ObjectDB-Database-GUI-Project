import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cars")
public class Car implements Serializable {

    @Id
    private String registrationNumber;
    private String make;
    private String model;
    private int year;
    private double topSpeed;
    private String carName;
    
    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<Trip> trips = new ArrayList<>();

    public Car() {
    }

    public Car(String registrationNumber, String make, String model, int year, double topSpeed) {
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.year = year;
        this.topSpeed = topSpeed;
        this.carName = make + " " + model; // Auto-generate car name
    }
    
    public Car(String registrationNumber, String carName, String make, String model, int year, double topSpeed) {
        this.registrationNumber = registrationNumber;
        this.carName = carName;
        this.make = make;
        this.model = model;
        this.year = year;
        this.topSpeed = topSpeed;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(double topSpeed) {
        this.topSpeed = topSpeed;
    }
    
    public String getCarName() {
        return carName;
    }
    
    public void setCarName(String carName) {
        this.carName = carName;
    }
    
    public List<Trip> getTrips() {
        return trips;
    }
    
    public void setTrips(List<Trip> trips) {
        this.trips = trips;
    }
    
    public void addTrip(Trip trip) {
        trips.add(trip);
        trip.setCar(this);
    }
    
    public void removeTrip(Trip trip) {
        trips.remove(trip);
        trip.setCar(null);
    }

    @Override
    public String toString() {
        return String.format("Car Details:\n" +
                "Registration Number: %s\n" +
                "Car Name: %s\n" +
                "Make: %s\n" +
                "Model: %s\n" +
                "Year: %d\n" +
                "Top Speed: %.2f km/h\n" +
                "Number of Trips: %d\n",
                registrationNumber, carName, make, model, year, topSpeed, trips.size());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Car car = (Car) obj;
        return registrationNumber != null ? registrationNumber.equals(car.registrationNumber)
                : car.registrationNumber == null;
    }

    @Override
    public int hashCode() {
        return registrationNumber != null ? registrationNumber.hashCode() : 0;
    }
}