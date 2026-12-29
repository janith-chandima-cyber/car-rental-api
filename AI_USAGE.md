# AI Usage Declaration (5COSC019W - Car Rental API)

This log documents how generative AI (Gemini) was used responsibly across 4 weeks of development—focusing on debugging, error handling, brainstorming, mind mapping, and learning new Spring Boot/OOP concepts.

## Week 1: Setup, OOP Design & Mind Mapping (Dec 19, 2026)
| Date | Tool & Version | Purpose | Prompt (summary) | What was generated | What I changed and why | Commit hash |
|------|----------------|---------|------------------|--------------------|------------------------|-------------|
| 2026-12-19 | Gemini | Debugging (Git & SSH) | Troubleshoot 'Repository not found' and DNS resolution errors during git push | Diagnostic steps for empty remote repo creation and ipconfig /flushdns | Verified SSH auth, created empty repo car-rental-api, and flushed DNS to push initial commits | e89c0aa / 979ff37 |
| 2026-12-19 | Gemini | Brainstorming & Mind Mapping | Map out abstract BaseEntity and Vehicle inheritance hierarchy | Conceptual class relationships for Vehicle, Car, Van, and ElectricVehicle | Adapted hierarchy to match Domain 2 requirements and wrote custom cost calculation overrides | ae7fd99 / f9fd30f |
| 2026-12-19 | Gemini | Learning New Things | Understand polymorphism and @Override in Spring Boot domain models | Explanation of abstract methods vs concrete subclass overrides | Implemented calculateRentalCost() in Car and Van subclasses using own surcharge rates | 4a1443c / a4d3990 |

## Week 2: Domain Models & In-Memory Repositories (Dec 23 - Dec 24, 2026)
| Date | Tool & Version | Purpose | Prompt (summary) | What was generated | What I changed and why | Commit hash |
|------|----------------|---------|------------------|--------------------|------------------------|-------------|
| 2026-12-23 | Gemini | Brainstorming | Design Customer, Rental, and Payment models extending BaseEntity | Suggested fields and LocalDate usage for rental day calculations | Added encapsulation (private fields, getters/setters) and verified day calculation logic | 9385806 / 1f252ff |
| 2026-12-23 | Gemini | Learning New Things | Learn HashMap-based in-memory repositories and defensive copying | Explanation of CrudStore interface and returning new ArrayList<>(...) | Implemented repositories with lookup queries using Java Streams | 932ebd1 / 05d6b8a |
| 2026-12-24 | Gemini | Error Handling & Design | Query patterns for rentals by customer, vehicle, and payment status | Stream filter examples for Optional and List return types | Built RentalRepository and PaymentRepository with clean lookup methods | 29da794 / ed17bb4 |

## Week 3: Service Layer, Business Rules & Exception Handling (Dec 26 - Dec 28, 2026)
| Date | Tool & Version | Purpose | Prompt (summary) | What was generated | What I changed and why | Commit hash |
|------|----------------|---------|------------------|--------------------|------------------------|-------------|
| 2026-12-26 | Gemini | Error Handling & Debugging | Design custom exceptions for missing IDs and booking conflicts | Patterns for ResourceNotFoundException and ConflictException | Integrated exceptions into VehicleService, CustomerService, and RentalService | ee599be / 1797dac |
| 2026-12-26 | Gemini | Brainstorming | Plan duplicate email and rental overlap validation rules | Pseudocode for date-range overlap checking (start < end2 && start2 < end) | Implemented checks in CustomerService and RentalService returning 400/409 appropriately | d6f87a2 / 11f111d |
| 2026-12-28 | Gemini | Learning New Things | Centralize REST error handling with @RestControllerAdvice | Example buildErrorResponse helper returning JSON with HTTP status codes | Customized GlobalExceptionHandler for 404, 409, and 400 responses with timestamps | 4f8d422 |
| 2026-12-28 | Gemini | Debugging (REST Controllers) | Resolve abstract Vehicle JSON deserialization issue in POST endpoints | Explanation of why Jackson cannot instantiate abstract classes | Split VehicleController POST endpoints into /cars, /vans, and /evs | ecd4609 / 5f3cda5 |

## Week 4: Finalization, Refactoring & Compilation Fixes (Dec 29, 2026)
| Date | Tool & Version | Purpose | Prompt (summary) | What was generated | What I changed and why | Commit hash |
|------|----------------|---------|------------------|--------------------|------------------------|-------------|
| 2026-12-29 | Gemini | Learning New Things | Use @PathVariable vs @RequestParam and @DateTimeFormat in Spring | Examples for ISO date parsing in RentalController and PaymentController | Applied proper HTTP verbs (PUT for returnVehicle, POST for create) and ResponseEntity codes | 89f04ac / e8fae55 |
| 2026-12-29 | Gemini | Brainstorming & Debugging | Auto-seed sample data on startup and align with Domain 2 spec | CommandLineRunner DataInitializer and legacy cleanup script | Removed legacy classes, ensured springdoc Swagger UI in pom.xml, seeded 5+ records per entity | e6da619 / 9227ddf |
| 2026-12-29 | Gemini | Documentation & PowerShell | Debug PowerShell nested backtick paste issue when creating README.md | Cleaned README.md script without nested backticks | Ran script, verified file creation, and pushed updated README to GitHub | 86924db |
| 2026-12-29 | Gemini | Debugging (Encoding & Syntax) | Fix javac illegal character '\ufeff' (UTF-8 BOM) and corrupted ResponseEntity> generics | PowerShell script using UTF8Encoding(False) and ASCII char replacement | Re-encoded all Java files without BOM and restored ResponseEntity> signatures | (this commit) |
| 2026-12-29 | Gemini | Debugging (Spring Boot 4 Tests) | Fix missing WebMvcTest package error in VehicleControllerTest | Updated import path for Spring Boot 4.x | Replaced deprecated import with org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest | (this commit) |