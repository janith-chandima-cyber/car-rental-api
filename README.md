# Car Rental Management REST API

A modular, layered Spring Boot REST API for managing vehicles, customers, rentals, and payments. Built with OOP principles, SOLID design practices, and clean separation of concerns.

## Architecture
- Model Layer (model): Abstract BaseEntity, abstract Vehicle hierarchy (Car, SUV, Van), Customer, Rental, and Payment.
- Repository Layer (repository): In-memory HashMap-based data access layer.
- Service Layer (service): Business logic, validation rules, availability tracking, and polymorphic rental cost calculation.
- Controller Layer (controller): RESTful API endpoints returning standardized HTTP responses (ResponseEntity).
- Exception Handling (exception): Centralized @RestControllerAdvice (GlobalExceptionHandler) with custom exceptions.
- Configuration (config): DataInitializer (CommandLineRunner) to seed sample data on startup.

## REST API Endpoints

### Vehicles (/api/vehicles)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/vehicles/cars | Add a new Car |
| POST | /api/vehicles/suvs | Add a new SUV |
| POST | /api/vehicles/vans | Add a new Van |
| GET | /api/vehicles | Get all vehicles |
| GET | /api/vehicles/available | Get available vehicles |
| GET | /api/vehicles/{id} | Get vehicle by ID |
| GET | /api/vehicles/{id}/cost?days=3 | Calculate estimated rental cost |
| DELETE | /api/vehicles/{id} | Delete a vehicle |

### Customers (/api/customers)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/customers | Register a new customer |
| GET | /api/customers | Get all customers |
| GET | /api/customers/{id} | Get customer by ID |
| GET | /api/customers/search?email=... | Find customer by email |
| DELETE | /api/customers/{id} | Delete a customer |

### Rentals (/api/rentals)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/rentals?customerId=...&vehicleId=...&startDate=...&endDate=... | Create a new rental |
| PUT | /api/rentals/{id}/return | Return a rented vehicle |
| GET | /api/rentals | Get all rentals |
| GET | /api/rentals/{id} | Get rental by ID |
| GET | /api/rentals/customer/{customerId} | Get rentals by customer ID |

### Payments (/api/payments)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/payments?rentalId=...&amount=...&paymentMethod=CARD | Process a payment (CARD, CASH, BANK_TRANSFER) |
| GET | /api/payments | Get all payments |
| GET | /api/payments/{id} | Get payment by ID |
| GET | /api/payments/rental/{rentalId} | Get payments for a rental |

## Quick Start & Viva Demo
1. Run the application: ./mvnw spring-boot:run
2. Sample data auto-loaded: Vehicles (V-101, V-102, V-103) and Customers (C-101, C-102).
3. Test endpoints via Postman at http://localhost:8080/api/vehicles
