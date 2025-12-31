# Car & Trip Management System

This presents a Java Swing application demonstrating One-to-Many relationships which manages car entities and their associated trip entities, showing the relationship between them.

## Overview

### Entity Relationships Implemented
- **Car Entity**: Contains car details and has a `@OneToMany` relationship with trips
- **Trip Entity**: Contains trip details and has a `@ManyToOne` relationship with car


### CRUD Operations Implemented
1. **Create/Store**: Save car names and associated trips
2. **Read**: Search car by name and display all associated trips
3. **Delete**: Delete car and all associated trips by car name

##  How to Run

### Compile
```bash
javac -cp "lib/objectdb-2.9.4.jar:lib/javax.persistence-api-2.2.jar" src/*.java
```

### Run
```bash
java -cp "src:lib/objectdb-2.9.4.jar:lib/javax.persistence-api-2.2.jar" Main
```

### Clean (Remove compiled files)
```bash
find . -name "*.class" -exec rm {} \;
```

##  Entity Relationships

### Car Entity (@OneToMany)

### Trip Entity (@ManyToOne)


##  Application Features

### Car Management
- **Save Car**: Enter car name, registration, make, model, year, and top speed
- **Search Car**: Find car by name and display all associated trips
- **Delete Car**: Remove car and ALL associated trips (cascading delete)

### Trip Management
- **Save Trip**: Associate trips with existing cars using car name
- **Car Association**: Trips are automatically linked to the specified car
- **Cascade Deletion**: Deleting a car automatically removes all its trips



## 🗃️ Database Schema

### Cars Table
- `registrationNumber` (Primary Key)
- `carName`
- `make`
- `model`
- `year`
- `topSpeed`

### Trips Table
- `id` (Primary Key, Auto-generated)
- `tripName`
- `destination`
- `startDate`
- `distance`
- `car_registration_number` (Foreign Key)
