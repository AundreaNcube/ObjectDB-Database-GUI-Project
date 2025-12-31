import javax.persistence.*;
import java.util.List;

public class CarDatabaseManager {
    
    private static final String _UNIT_NAME = "CarDB";
    private EntityManagerFactory entityManagerFactory;
    
    public CarDatabaseManager() {
        try {
            entityManagerFactory = Persistence.createEntityManagerFactory(_UNIT_NAME);
        } catch (Exception e) {
            System.err.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public boolean saveCar(Car car) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            Car existingCar = em.find(Car.class, car.getRegistrationNumber());
            if (existingCar != null) {
                return false;
            }            
            em.persist(car);
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Error saving car: " + e.getMessage());
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public Car findCar(String registrationNumber) {
        EntityManager em = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            return em.find(Car.class, registrationNumber);
            
        } catch (Exception e) {
            System.err.println("Error finding car: " + e.getMessage());
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public Car findCarByName(String carName) {
        EntityManager em = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            
            TypedQuery<Car> query = em.createQuery(
                "SELECT c FROM Car c WHERE c.carName = :carName", Car.class);
            query.setParameter("carName", carName);
            
            List<Car> cars = query.getResultList();
            return cars.isEmpty() ? null : cars.get(0);
            
        } catch (Exception e) {
            System.err.println("Error finding car by name: " + e.getMessage());
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public Car findCarWithTrips(String carName) {
        EntityManager em = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            
            TypedQuery<Car> query = em.createQuery(
                "SELECT c FROM Car c LEFT JOIN FETCH c.trips WHERE c.carName = :carName", Car.class);
            query.setParameter("carName", carName);
            
            List<Car> cars = query.getResultList();
            return cars.isEmpty() ? null : cars.get(0);
            
        } catch (Exception e) {
            System.err.println("Error finding car with trips: " + e.getMessage());
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public boolean updateCar(Car updatedCar) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            Car existingCar = em.find(Car.class, updatedCar.getRegistrationNumber());
            if (existingCar == null) {
                return false;
            }
            
            existingCar.setMake(updatedCar.getMake());
            existingCar.setModel(updatedCar.getModel());
            existingCar.setYear(updatedCar.getYear());
            existingCar.setTopSpeed(updatedCar.getTopSpeed());
            existingCar.setCarName(updatedCar.getCarName());
            
            em.merge(existingCar);
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Error updating car: " + e.getMessage());
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public boolean deleteCar(String registrationNumber) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            Car car = em.find(Car.class, registrationNumber);
            if (car == null) {
                return false;
            }
            
            em.remove(car);
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Error deleting car: " + e.getMessage());
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public boolean deleteCarByName(String carName) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            Car car = findCarWithTrips(carName);
            if (car == null) {
                return false;
            }
            
            car = em.find(Car.class, car.getRegistrationNumber());
            em.remove(car);
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Error deleting car by name: " + e.getMessage());
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public boolean saveTrip(Trip trip, String carRegistrationNumber) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            Car car = em.find(Car.class, carRegistrationNumber);
            if (car == null) {
                return false;
            }
            
            trip.setCar(car);
            em.persist(trip);
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Error saving trip: " + e.getMessage());
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public boolean saveTripByCarName(Trip trip, String carName) {
        EntityManager em = null;
        EntityTransaction transaction = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            transaction = em.getTransaction();
            transaction.begin();
            
            Car car = findCarByName(carName);
            if (car == null) {
                return false;
            }
            
            car = em.merge(car);
            trip.setCar(car);
            em.persist(trip);
            transaction.commit();
            return true;
            
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Error saving trip by car name: " + e.getMessage());
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public double calculateAverageSpeed() {
        EntityManager em = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            
            TypedQuery<Double> query = em.createQuery(
                "SELECT AVG(c.topSpeed) FROM Car c", Double.class);
            
            Double average = query.getSingleResult();
            return average != null ? average : 0.0;
            
        } catch (Exception e) {
            System.err.println("Error calculating average speed: " + e.getMessage());
            return 0.0;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public List<Car> getAllCars() {
        EntityManager em = null;        
        try {
            em = entityManagerFactory.createEntityManager();
            
            TypedQuery<Car> query = em.createQuery("SELECT c FROM Car c", Car.class);
            return query.getResultList();            
        } catch (Exception e) {
            System.err.println("Error getting all cars: " + e.getMessage());
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public List<Car> getAllCarsWithTrips() {
        EntityManager em = null;        
        try {
            em = entityManagerFactory.createEntityManager();
            
            TypedQuery<Car> query = em.createQuery(
                "SELECT DISTINCT c FROM Car c LEFT JOIN FETCH c.trips ORDER BY c.carName", Car.class);
            return query.getResultList();            
        } catch (Exception e) {
            System.err.println("Error getting all cars with trips: " + e.getMessage());
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public long getCarCount() {
        EntityManager em = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            
            TypedQuery<Long> query = em.createQuery("SELECT COUNT(c) FROM Car c", Long.class);
            return query.getSingleResult();
            
        } catch (Exception e) {
            System.err.println("Error getting car count: " + e.getMessage());
            return 0;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public long getTripCount() {
        EntityManager em = null;
        
        try {
            em = entityManagerFactory.createEntityManager();
            
            TypedQuery<Long> query = em.createQuery("SELECT COUNT(t) FROM Trip t", Long.class);
            return query.getSingleResult();
            
        } catch (Exception e) {
            System.err.println("Error getting trip count: " + e.getMessage());
            return 0;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public void close() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
    }
}