# Hospital Management System

A comprehensive CLI-based Hospital Management System built with Java, MySQL, and JDBC. This system manages patient registration, appointment booking, prescription management, and billing operations.

## Project Structure

```
hospital/
├── src/
│   ├── main/
│   │   ├── java/com/cognizant/
│   │   │   ├── App.java                    # Main CLI application
│   │   │   ├── dao/                        # Data Access Objects
│   │   │   │   ├── PatientDAO.java
│   │   │   │   ├── DoctorDAO.java
│   │   │   │   ├── AppointmentDAO.java
│   │   │   │   ├── PrescriptionDAO.java
│   │   │   │   └── BillingDAO.java
│   │   │   ├── model/                      # Entity Models
│   │   │   │   ├── Patient.java
│   │   │   │   ├── Doctor.java
│   │   │   │   ├── Appointment.java
│   │   │   │   ├── Prescription.java
│   │   │   │   └── Billing.java
│   │   │   ├── service/                    # Business Logic
│   │   │   │   ├── PatientService.java
│   │   │   │   ├── DoctorService.java
│   │   │   │   ├── AppointmentService.java
│   │   │   │   ├── PrescriptionService.java
│   │   │   │   └── BillingService.java
│   │   │   ├── exception/                  # Custom Exceptions
│   │   │   │   ├── PatientNotFoundException.java
│   │   │   │   ├── AppointmentNotFoundException.java
│   │   │   │   ├── DoctorNotFoundException.java
│   │   │   │   ├── DatabaseException.java
│   │   │   │   └── InvalidInputException.java
│   │   │   └── util/                       # Utility Classes
│   │   │       ├── DatabaseConnection.java
│   │   │       ├── InputValidator.java
│   │   │       └── ConsoleUI.java
│   │   └── resources/
│   │       └── schema.sql                  # Database schema
│   └── test/
│       └── java/com/cognizant/
│           └── AppTest.java
├── pom.xml                                 # Maven configuration
└── README.md                               # This file
```

## Features

### 1. Patient Management
- Register new patients
- View patient details
- View all patients
- Update patient information
- Delete patient records

### 2. Doctor Management
- Register new doctors
- View doctor details
- View all doctors
- Search doctors by specialization
- Update doctor information
- Delete doctor records

### 3. Appointment Management
- Book appointments
- View appointment details
- View all appointments
- View patient-specific appointments
- View doctor-specific appointments
- Update appointment status
- Cancel appointments

### 4. Prescription Management
- Create prescriptions
- View prescription details
- View all prescriptions
- View patient-specific prescriptions
- Update prescription information
- Delete prescriptions

### 5. Billing Management
- Generate bills
- View bill details
- View all bills
- View patient-specific bills
- Update payment status
- Delete bills

## Custom Exceptions

1. **PatientNotFoundException** - Thrown when a patient record is not found
2. **AppointmentNotFoundException** - Thrown when an appointment record is not found
3. **DoctorNotFoundException** - Thrown when a doctor record is not found
4. **DatabaseException** - Thrown for database connectivity and query execution errors
5. **InvalidInputException** - Thrown when user input is invalid or improperly formatted

## Technologies Used

- **Language:** Java 21
- **Database:** MySQL 8.0
- **JDBC Driver:** mysql-connector-java 8.0.33
- **Build Tool:** Maven 3.x
- **Testing:** JUnit 4.11

## Prerequisites

- Java 21 or higher
- MySQL Server 8.0 or higher
- Maven 3.6 or higher
- Git (optional)

## Installation & Setup

### 1. Clone or Download the Project
```bash
git clone <repository-url>
cd hospital
```

### 2. Database Setup

#### Option 1: Using MySQL Command Line
```bash
mysql -u root -p
```

Then execute the schema.sql file:
```sql
SOURCE src/main/resources/schema.sql;
```

#### Option 2: Execute Schema File
```bash
mysql -u root -p hospital_db < src/main/resources/schema.sql
```

### 3. Configure Database Connection

Edit `src/main/java/com/cognizant/util/DatabaseConnection.java` and update the database credentials:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/hospital_db";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "root";
```

### 4. Build the Project

```bash
mvn clean package
```

### 5. Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.cognizant.App"
```

Or run the JAR file:
```bash
java -cp target/hospital-1.0-SNAPSHOT.jar com.cognizant.App
```

## Database Schema

### Patient Table
Stores patient information including personal details and medical history.

### Doctor Table
Stores doctor information including specialization and consultation fees.

### Appointment Table
Manages appointment bookings between patients and doctors.

### Prescription Table
Records prescriptions issued during appointments.

### Billing Table
Tracks billing and payment information for services.

## Usage Guide

### Starting the Application
```
========================================
  HOSPITAL MANAGEMENT SYSTEM
========================================

Welcome to the Hospital Management System!

--- Main Menu ---
1. Patient Management
2. Doctor Management
3. Appointment Management
4. Prescription Management
5. Billing Management
6. Exit
Enter your choice:
```

### Example Workflow

1. **Register a Patient:**
   - Select "1" for Patient Management
   - Select "1" for Register New Patient
   - Enter patient details when prompted

2. **Register a Doctor:**
   - Select "2" for Doctor Management
   - Select "1" for Register New Doctor
   - Enter doctor details when prompted

3. **Book an Appointment:**
   - Select "3" for Appointment Management
   - Select "1" for Book Appointment
   - Enter patient ID, doctor ID, and appointment date/time

4. **Create a Prescription:**
   - Select "4" for Prescription Management
   - Select "1" for Create Prescription
   - Enter appointment ID and prescription details

5. **Generate a Bill:**
   - Select "5" for Billing Management
   - Select "1" for Generate Bill
   - Enter patient ID and charges

## Input Formats

- **Date Format:** `yyyy-MM-dd` (e.g., 2024-03-18)
- **DateTime Format:** `yyyy-MM-dd HH:mm:ss` (e.g., 2024-03-18 14:30:00)
- **Email Format:** Standard email format (e.g., john@example.com)
- **Phone Number:** 10-digit number (e.g., 9876543210)

## Error Handling

The application includes comprehensive error handling with specific custom exceptions:

- Database errors are caught and reported with meaningful messages
- Invalid user inputs are validated and rejected with helpful prompts
- Record not found scenarios throw appropriate exceptions
- All database operations are wrapped in try-catch blocks

## Logging & Debugging

Messages are displayed to the console with clear formatting:
- `✓ SUCCESS:` - Operation completed successfully
- `✗ ERROR:` - Error occurred during operation
- `---` - Section separators

## Project Layers

### Presentation Layer (App.java)
- CLI interface for user interaction
- Menu-driven navigation
- Input handling and validation

### Service Layer (service/)
- Business logic implementation
- Service methods for CRUD operations
- Data processing and validation

### Data Access Layer (dao/)
- Database connectivity
- SQL query execution
- Result set mapping to objects

### Utility Layer (util/)
- Database connection management
- Input validation utilities
- Console UI formatting

### Model Layer (model/)
- Entity classes representing database tables
- Getters and setters for properties
- toString() for display

## Maven Dependencies

```xml
<dependency>
    <groupId>junit</groupId>
    <artifactId>junit</artifactId>
    <version>4.11</version>
    <scope>test</scope>
</dependency>

<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
    <scope>compile</scope>
</dependency>
```

## Common Issues & Solutions

### Issue: "Connection refused"
**Solution:** Ensure MySQL server is running and credentials are correct in DatabaseConnection.java

### Issue: "Database doesn't exist"
**Solution:** Execute schema.sql to create the database and tables

### Issue: "Table doesn't exist"
**Solution:** Verify schema.sql was executed successfully

### Issue: "Invalid date format"
**Solution:** Use `yyyy-MM-dd` format for dates and `yyyy-MM-dd HH:mm:ss` for datetime

## Performance Considerations

- Database indexes are created on frequently queried columns
- Connection pooling can be added for better performance
- Prepared statements are used to prevent SQL injection

## Future Enhancements

- Add user authentication and authorization
- Implement connection pooling (HikariCP)
- Add more complex reporting features
- Implement notification system
- Add file export functionality (PDF, Excel)
- Develop a GUI interface using JavaFX
- Add more advanced search and filtering capabilities
- Implement transaction management

## Contributing

To contribute to this project:
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## License

This project is provided as-is for educational purposes.

## Support

For issues or questions, please contact the development team or create an issue in the repository.

## Author

Created as a Hospital Management System project using Java, MySQL, and JDBC.

## Version

1.0-SNAPSHOT

## Last Updated

March 18, 2026
