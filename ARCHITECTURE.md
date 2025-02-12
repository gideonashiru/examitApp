# Examit - Architecture Overview

## Three-Layer Architecture
The project follows a **three-layer architecture** consisting of:
1. **Presentation Layer (UI)**
2. **Business Logic Layer**
3. **Persistence Layer (Data Storage)**

---




## Presentation Layer (UI)
The **presentation layer** consists of **activities and XML layouts** that allow users to interact with the system.

### Files in Presentation Layer
`comp3350.Examit.presentation`
- `HomePageActivity.java` → First screen with SignUp and Login buttons.
- `SignUpActivity.java` → Handles user registration and calls the business logic.
- `LoginActivity.java` → Handles user login and redirects to FlashCardActivity.
- `FlashCardActivity.java` → Displays flashcards after successful login.





---

## Business Logic Layer**
This layer processes the data and applies business rules.

###  Files in Business Layer
`comp3350.Examit.business`
- `UserSignUp.java` → Handles validation & registration of new users.
- `UserLogin.java` → Authenticates users based on credentials.
- `PasswordManager.java` → Hashes and verifies passwords.

Utilities
- `PasswordManager.java` → Implements SHA-256 password hashing.

---

##  Persistence Layer
The **persistence layer** is responsible for storing and retrieving data.

###  Files in Persistence Layer
 `comp3350.Examit.persistence`
- `UserPersistence.java` → Interface for user storage.

 `comp3350.Examit.persistence.stubs`
- `UserPersistenceStub.java` → A temporary in-memory database (stub).

