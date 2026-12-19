# Week 1: Development Log

**Project:** Car Rental API (Spring Boot / Java)  
**Repository:** janith-chandima-cyber/car-rental-api  
**Date:** December 19, 2026  

## Summary of Progress
- Initialized the Spring Boot Maven project structure and configured Git with SSH (ed25519) authentication linked to GitHub.
- Established a modular layered architecture by creating model, epository, service, and controller packages.
- Implemented the core domain model layer applying Object-Oriented Programming (OOP) principles:
  - **Abstraction & Encapsulation:** Created BaseEntity abstract class to share common fields (id, createdAt) with getters and setters.
  - **Inheritance:** Created Vehicle abstract class extending BaseEntity with shared vehicle attributes (rand, model, dailyRate, vailable) and an abstract calculateRentalCost(int days) method.
  - **Polymorphism:** Implemented concrete subclasses Car (standard daily rate calculation) and SUV (with an optional AWD daily surcharge using a static final constant).
- Used a CLI-driven PowerShell workflow for automated file creation and Git version control.

## Commits Completed (Week 1)
1. e89c0aa – Initialize Spring Boot Maven project structure
2. e7fd99 – Add project packages and abstract BaseEntity class
3. 9fd30f – Add abstract Vehicle model extending BaseEntity
4. 4a1443c – Add Car subclass overriding rental cost calculation
5. 4d3990 – Add SUV subclass with AWD surcharge rental calculation

## Next Week Plan (Week 2)
- Complete remaining domain models (Van, Customer, Rental, Payment).
- Implement Repository and Service layers with CRUD operations and business logic.
