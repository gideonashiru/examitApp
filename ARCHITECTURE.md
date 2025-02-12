# examit - Architecture Overview

## Three-Layer Architecture
The project follows a **three-layer architecture** consisting of:
1. **Presentation Layer (UI)**
2. **Business Logic Layer**
3. **Persistence Layer (Data Storage)**

---
## Helper Class**
- `Services.java` → handle task concurrency issue.



## Presentation Layer (UI)
The **presentation layer** consists of **activities and XML layouts** that allow users to interact with the system.

### Files in Presentation Layer
`comp3350.examit.presentation`
- `HomePageActivity.java` → First screen with SignUp and Login buttons.
- `HomeActivity.java` → First screen after Login, show type of study material.
- `SignUpActivity.java` → Handles user registration and calls the business logic.
- `LoginActivity.java` → Handles user login and redirects to FlashCardActivity.
- `FlashCardActivity.java` → Displays flashcards after successful login.
- `CreateFlashCardActivity.java` → Handles the creation of new flashcards and sets of it.
- `MocktestActivity.java` → Displays mocktests after login,also handles taking any test available.
- `CreateMocktestActivity.java` → Handles the creation of new mocktest.




---

## Business Logic Layer
This layer processes the data and applies business rules.

###  Files in Business Layer
`comp3350.examit.business`
- `UserSignUp.java` → Handles validation & registration of new users.
- `UserLogin.java` → Authenticates users based on credentials.
- `FlashCardSet.java` → handle flashcards set organization .

## Helper Class
- `Services.java` → handle task concurrency issue.
- `Main.java` → handles database instantiation.




---

##  Persistence Layer
The **persistence layer** is responsible for storing and retrieving data.

###  Files in Persistence Layer
 `comp3350.examit.persistence`
- `UserPersistence.java` → Interface for user storage.
- `StudyMaterialPersistence.java` → Interface for Study Material storage.
- `StudyGuidePersistence.java` → Interface for StudyGuide storage.
- `FlashCardPersistence.java` → Interface for FlashCard storage.
- `MocktestPersistence.java` → Interface for Mocktests storage.


 `comp3350.examit.persistence.stubs`
- `UserPersistenceStub.java` → A temporary in-memory database (stub).
- `StudyMaterialPersistenceStub.java` → A temporary Study Material database(stub).
- `StudyGuidePersistenceStub.java` → A temporary StudyGuide database(stub).
- `FlashCardPersistenceStub.java` → A temporary FlashCard database(stub).
- `MocktestPersistenceStub.java` → A temporary Mocktests database(stub).

`comp3350.examit.persistence.hsqldb`
- `UserPersistenceHSQLDB.java` → A permanent in memory storage for User information using a live database.
- `StudyMaterialPersistenceHSQLDB.java` → A permanent in memory storage for Study Materialsusing a live database.
- `StudyGuidePersistenceHSQLDB.java` → A permanent in memory storage for Study Guides using a live database.
- `FlashCardPersistenceHSQLDB.java` → A permanent in memory storage for Flashcards using a live database.


