# examit - Architecture Overview

## Diagram
```mermaid
graph TD
    %% Domain Specific Objects
    subgraph DSO
        UO[User]
        SO[Student]
        TO[Teacher]
        SMO[StudyMaterial]
        SGO[StudyGuide]
        FCO[FlashCard]
        
        UO --> SO
        UO --> TO
        SMO --> FCO
        SMO --> SGO
    end

    %% Presentation Layer
    subgraph Presentation
        LA[LoginActivity]
        SA[SignUpActivity]
        HA[HomeActivity]
        HPA[HomePageActivity]
        FCA[FlashCardActivity]
    end

    %% Business Logic Layer
    subgraph Business
        UL[UserLogin]
        US[UserSignUp]
        S[Services]
        FCS[FlashCardSet]
    end

    %% Persistence Layer
    subgraph Persistence
        UP[UserPersistence]
        FCP[FlashCardPersistence]
    end

    %% Relationships
    %% Presentation
    LA --> HPA
    SA --> HPA
    
    SA --> US
    FCA --> FCS
    UL --> S
    US --> S
    S --> UP
    FCS --> FCP
```

## Three-Layer Architecture
The project follows a **three-layer architecture** consisting of:
1. **Presentation Layer (UI)**
2. **Business Logic Layer**
3. **Persistence Layer (Data Storage)**

---




## Presentation Layer (UI)
The **presentation layer** consists of **activities and XML layouts** that allow users to interact with the system.

### Files in Presentation Layer
`comp3350.examit.presentation`
- `HomePageActivity.java` → First screen with SignUp and Login buttons.
- `HomeActivity.java` → First screen after Login, show type of study material.
- `SignUpActivity.java` → Handles user registration and calls the business logic.
- `LoginActivity.java` → Handles user login and redirects to FlashCardActivity.
- `FlashCardActivity.java` → Displays flashcards after successful login.





---

## Business Logic Layer**
This layer processes the data and applies business rules.

###  Files in Business Layer
`comp3350.examit.business`
- `UserSignUp.java` → Handles validation & registration of new users.
- `UserLogin.java` → Authenticates users based on credentials.
- `Services.java` → synchronize all the activity and handle concurrency.
- `FlashCardSet.java` → handle flashcards set organization .



---

##  Persistence Layer
The **persistence layer** is responsible for storing and retrieving data.

###  Files in Persistence Layer
 `comp3350.examit.persistence`
- `UserPersistence.java` → Interface for user storage.

 `comp3350.examit.persistence.stubs`
- `UserPersistenceStub.java` → A temporary in-memory database (stub).

## Domain Specific Object (DSO)
- `User` -> An abstract class which holds information and content related to the User
- `Student` -> A subclass of User
- `Teacher` -> A subclass of User

- `StudyMaterial` -> An superclass which holds information for multiple types of StudyMaterial
- `FlashCard` -> A subclass of StudyMaterial which adds extra functionality specific to Flashcards
- `StudyGuide` -> A subclass of StudyMaterial which adds extra functionality specific to StudyGuides