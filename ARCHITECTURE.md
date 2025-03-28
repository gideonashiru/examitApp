# examit - Architecture Overview

## Diagram
```mermaid
graph TD
    %% ========== Domain Objects ==========
    subgraph Domain_Objects[Domain Specific Objects]
        User
        StudyMaterial
        StudyGuide
        FlashCard
        FlashCardSet 
        Mocktest
        MockQuestion
        Folder
        Tag
        Rating

        StudyMaterial --> FlashCardSet
        FlashCardSet --> FlashCard
        StudyMaterial --> StudyGuide
        StudyMaterial --> Mocktest
        Mocktest --> MockQuestion
        StudyMaterial --> Tag
        StudyMaterial --> Rating
    end

    %% ========== Presentation Layer ==========
    subgraph Presentation_Layer[Presentation Layer]
        LoginActivity
        SignUpActivity
        HomeActivity
        HomePageActivity
        FlashCardActivity
        FolderActivity
        MaterialListActivity
        MocktestActivity
        CreateContentActivity
        CreateFlashCardActivity
        CreateMocktestActivity
        CreateStudyGuideActivity
        StudyGuideListActivity
        ViewStudyGuideActivity
        UserProfileActivity
        ViewContentActivity
    end

    %% ========== Business Layer ==========
    subgraph Business_Layer[Business Logic Layer]
        UserLogin
        UserSignUp
        FolderMaterialDisplay
        MakeFolderByTags
        UserStudyMaterialTotalTags
    end

    %% ========== Persistence Layer ==========
    subgraph Persistence_Layer[Persistence Layer]
        %% Interfaces
        UserPersistence
        FlashCardPersistence
        StudyGuidePersistence
        StudyMaterialPersistence
        MocktestPersistence
        TagPersistence
        RatingPersistence
        
        %% Implementations
        UserPersistenceStub
        UserPersistenceHSQLDB
        FlashCardPersistenceStub
        FlashCardPersistenceHSQLDB
        StudyGuidePersistenceStub
        StudyGuidePersistenceHSQLDB
        StudyMaterialPersistenceStub
        StudyMaterialPersistenceHSQLDB
        MocktestPersistenceStub
        MocktestPersistenceHSQLDB
        TagPersistenceStub
        TagPersistenceHSQLDB
        RatingPersistenceStub
        RatingPersistenceHSQLDB
        
        %% Relationships
        UserPersistence --> UserPersistenceStub
        UserPersistence --> UserPersistenceHSQLDB
        FlashCardPersistence --> FlashCardPersistenceStub
        FlashCardPersistence --> FlashCardPersistenceHSQLDB
        StudyGuidePersistence --> StudyGuidePersistenceStub
        StudyGuidePersistence --> StudyGuidePersistenceHSQLDB
        StudyMaterialPersistence --> StudyMaterialPersistenceStub
        StudyMaterialPersistence --> StudyMaterialPersistenceHSQLDB
        MocktestPersistence --> MocktestPersistenceStub
        MocktestPersistence --> MocktestPersistenceHSQLDB
        TagPersistence --> TagPersistenceStub
        TagPersistence --> TagPersistenceHSQLDB
        RatingPersistence --> RatingPersistenceStub
        RatingPersistence --> RatingPersistenceHSQLDB
    end

    %% ========== Application Layer ==========
    subgraph Application_Layer[Application Layer]
        Services
    end

    %% ========== Relationships ==========
    %% Presentation Layer Flow
    LoginActivity --> HomePageActivity
    SignUpActivity --> HomePageActivity
    HomePageActivity --> HomeActivity
    HomeActivity --> FlashCardActivity
    FlashCardActivity --> CreateFlashCardActivity
    HomeActivity --> FolderActivity
    HomeActivity --> MocktestActivity
    MocktestActivity --> CreateMocktestActivity
    HomeActivity --> StudyGuideListActivity
    StudyGuideListActivity --> CreateStudyGuideActivity
    StudyGuideListActivity --> ViewStudyGuideActivity
    HomeActivity --> MaterialListActivity
    MaterialListActivity --> ViewContentActivity
    MaterialListActivity --> CreateContentActivity
    CreateContentActivity --> CreateFlashCardActivity
    CreateContentActivity --> CreateMocktestActivity
    HomeActivity --> UserProfileActivity

    %% Business Layer Connections
    UserLogin --> UserPersistence
    UserSignUp --> UserPersistence
    
    MakeFolderByTags --> StudyMaterialPersistence
    MakeFolderByTags --> TagPersistence
    FolderMaterialDisplay --> StudyMaterialPersistence
    UserStudyMaterialTotalTags --> TagPersistence

    %% Application Layer Connections
    Services --> UserPersistenceHSQLDB
    Services --> FlashCardPersistenceHSQLDB
    Services --> StudyGuidePersistenceHSQLDB
    Services --> StudyMaterialPersistenceHSQLDB
    Services --> MocktestPersistenceHSQLDB
    Services --> TagPersistenceHSQLDB
    Services --> RatingPersistenceHSQLDB
    Services --> UserLogin
    Services --> UserSignUp
    Services --> MakeFolderByTags
    Services --> FolderMaterialDisplay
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
- `FolderActivity.java` → Displays tags folders and selfmade study material according to the tags that the user assign.
- `CreateFlashCardActivity.java` → Handles the creation of new flashcards and sets of it.
- `MocktestActivity.java` → Displays mocktests after login, also handles process of taking a test.
- `CreateMocktestActivity.java` → Handles the creation of new mocktest, from flashcards and its sets.






---

## Business Logic Layer**
This layer processes the data and applies business rules.

###  Files in Business Layer
`comp3350.examit.business`
- `UserSignUp.java` → Handles validation & registration of new users.
- `UserLogin.java` → Authenticates users based on credentials.
- `Services.java` → synchronize all the activity and handle concurrency.
- `FlashCardSet.java` → handle flashcards set organization .
- `UserStudyMaterialTotalTags.java` → helper class , to find unique Tags
- `MakeFolderByTags.java` → Create folders with list of tags , and insert the study materials into correspond tag folders 
- `FolderMaterialDisplay.java` → helperclass  , Display the tag folders  




---

##  Persistence Layer
The **persistence layer** is responsible for storing and retrieving data.

###  Files in Persistence Layer
 `comp3350.examit.persistence`
 
 This folder contains Java interfaces for data storages of all classes.

 Example: `UserPersistence.java` → Interface for user storage.

 `comp3350.examit.persistence.stubs`

 This folder contains implementations of interfaces using in-memory data.

 Example: `UserPersistenceStub.java` → A temporary in-memory database (stub).

 `comp3350.examit.persistence.hsqldb`

 This This folder contains implementations of interfaces using HSQLDB in-memory database with a script.

 Example: `UserPersistenceHSQLDB.java` → A list of methods for accessing HSQLDB to handle User objects.

## Domain Specific Object (DSO)
- `User` -> An abstract class which holds information and content related to the User
- `Student` -> A subclass of User
- `Teacher` -> A subclass of User
- `Folder` -> A class which stores a list of studyMaterial curruser have created 
- `StudyMaterial` -> An superclass which holds information for multiple types of StudyMaterial
- `FlashCard` -> A subclass of StudyMaterial which adds extra functionality specific to Flashcards
- `StudyGuide` -> A subclass of StudyMaterial which adds extra functionality specific to StudyGuides