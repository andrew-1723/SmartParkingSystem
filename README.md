# Smart Parking & Vehicle Management System — Professional UI Edition

A Java 17+ Swing desktop application designed as a polished college working model.

## Features
- Modern dark dashboard UI with sidebar navigation
- Manager / Attendant role-based login
- Live 3-floor parking layout with slot status
- Car/Bike type-aware nearest-slot allocation
- Ticket generation and active-ticket management
- Automatic checkout fee calculation
- Revenue, occupancy and transaction analytics
- Persistent parking data in `parking-data.dat`
- Thread-safe parking allocation and checkout
- OOP: abstraction, inheritance, polymorphism, encapsulation and Singleton

## Demo accounts
- Manager: `admin` / `admin123`
- Attendant: `staff` / `staff123`

## Run in IntelliJ IDEA
Open this `SmartParkingSystem` folder as a project.
Make sure Project SDK is JDK 17.
Open `src/main/java/com/smartparking/Main.java` and run `Main.main()`.

## Run from terminal
```bash
javac -d out src/main/java/com/smartparking/*.java
java -cp out com.smartparking.Main
```

Or double-click/run the included `SmartParkingSystem.jar`.
