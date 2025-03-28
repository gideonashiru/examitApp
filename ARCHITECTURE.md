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
        MTO[Mocktest]
        TQO[TestQuestion]
        FO[Folder]
        
        UO --> SO
        UO --> TO
        SMO --> FCO
        SMO --> SGO
        SMO --> MTO
        MTO --> TQO
    end

    %% Presentation Layer
    subgraph Presentation
        LA[LoginActivity]
        SA[SignUpActivity]
        HA[HomeActivity]
        HPA[HomePageActivity]
        FCA[FlashCardActivity]
        FA[FolderActivity]
        MLA[MaterialListActivity]
        MTA[MocktestActivity]
        CCA[CreateContentActivity]
        CFCA[CreateFlashCardActivity]
        CMTA[CreateMocktestActivity]
    end

    %% Business Logic Layer
    subgraph Business
        UL[UserLogin]
        US[UserSignUp]
        FCS[FlashCardSet]
        FMD[FolderMaterialDisplay]
        MFBT[MakeFolderByTags]
        USMTT[UserStudyMaterialTotalTags]
    end

    %% Persistence Layer
    subgraph Persistence
        UP[UserPersistence]
        FCP[FlashCardPersistence]
        SGP[StudyGuidePersistence]
        SMP[StudyMaterialPersistence]
        MTP[MocktestPersistence]
        
        UPS[UserPersistenceStub]
        FCPS[FlashCardPersistenceStub]
        SGPS[StudyGuidePersistenceStub]
        SMPS[StudyMaterialPersistenceStub]
        MTPS[MocktestPersistenceStub]
        
        UP --> UPS
        FCP --> FCPS
        SGP --> SGPS
        SMP --> SMPS
        MTP --> MTPS
    end

    %% Application Layer
    subgraph Application
        SV[Services]
    end

    %% Relationships
    %% Presentation
    LA --> HPA
    SA
    SA --> HPA
    HPA --> HA
    HA --> FCA
    HA --> FA
    HA --> MTA
    
    CCA --> CFCA
    CCA --> CMTA
    
    %% Business to Persistence
    UL --> UP
    US --> UP
    FCS --> FCP
    MFBT --> SMP
    
    %% Application to Business
    SV --> UL
    SV --> US
    SV --> FCS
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
- `CreateContentActivity.java` → Acts as a centralized creation hub that lets users choose whether to create flashcards, study guides, or mocktests.
- `CreateStudyGuideActivity.java` → Lets users create detailed study guides and associate them with specific topics or tags.
- `MaterialListActivity.java` → Displays a list of all study materials (flashcards, guides, mocktests) the user has access to.
- `Messages.java` → : Possibly handles messaging or notifications between users or from the system. Clarify this if it supports any collaborative feature.
- `StudyGuideListActivity.java` → Shows a list of all study guides created by the user or accessible for learning.
- `UserProfileActivity.java` → Displays user-specific information like name, role (student/teacher), progress, and settings.
- `ViewContentActivity.java` → Allows users to view specific study materials in detail — flashcards, study guides, etc.
- `ViewStudyGuideActivity.java` → Dedicated activity for reading/viewing the full content of a selected study guide.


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
- `FlashCardManager.java` → Manages flashcard creation, editing, and organization logic.
- `MockTestManager.java` → Handles the creation and evaluation logic for mock tests.


---

##  Persistence Layer
The **persistence layer** is responsible for storing and retrieving data.

###  Files in Persistence Layer
 `comp3350.examit.persistence`
#### Interfaces
- `FlashCardPersistence.java` → Interface for accessing and managing flashcard data.
- `MocktestPersistence.java` → Interface for storing and retrieving mocktest data.
- `RatingPersistence.java` → Interface for managing rating data associated with study materials.
- `StudyGuidePersistence.java` → Interface for accessing study guides.
- `StudyMaterialPersistence.java` → Interface for handling generic study material operations.
- `TagPersistence.java` → Interface for storing and retrieving tag information.
- `UserPersistence.java` → Interface for user-related data storage and retrieval.

#### Stubs
- `FlashCardPersistenceStub.java` → In-memory stub for flashcard data (used during testing).
- `MocktestPersistenceStub.java` → Stub implementation of mocktest data storage.
- `RatingPersistenceStub.java` → Stub for rating data used in test environments (inferred).
- `StudyGuidePersistenceStub.java` → Temporary in-memory version of study guide storage.
- `StudyMaterialPersistenceStub.java` → Stub for storing study materials without using a real database.
- `UserPersistenceStub.java` → In-memory storage stub for user data

#### HSQLDB
- `FlashCardPersistenceHSQLDB.java` → HSQLDB implementation for storing and managing flashcards.
- `MocktestPersistenceHSQLDB.java` → Manages persistence of mocktest data in HSQLDB.
- `RatingPersistenceHSQLDB.java` → Connects to HSQLDB for saving and retrieving ratings.
- `StudyGuidePersistenceHSQLDB.java` → Handles database operations for study guides using HSQLDB.
- `StudyMaterialPersistenceHSQLDB.java` → Persists general study material records in HSQLDB.
- `TagPersistenceHSQLDB.java` → HSQLDB class to manage tagging and tag retrieval.
- `UserPersistenceHSQLDB.java` → Stores and fetches user-related data from HSQLDB.
- `PersistenceException.java` → Handles exceptions related to persistence layer failures.

## Domain Specific Object (DSO)
- `User` -> An abstract class which holds information and content related to the User
- `Student` -> A subclass of User
- `Teacher` -> A subclass of User
- `Folder` -> A class which stores a list of studyMaterial curruser have created 
- `StudyMaterial` -> An superclass which holds information for multiple types of StudyMaterial
- `FlashCard` -> A subclass of StudyMaterial which adds extra functionality specific to Flashcards
- `StudyGuide` -> A subclass of StudyMaterial which adds extra functionality specific to StudyGuides
- `Mocktest.java` → A class for mock exams composed of questions pulled from flashcards or custom input.
- `MockQuestion.java` → Represents individual questions used in a mocktest
- `Tag.java` → Represents a label or keyword assigned to StudyMaterial objects for filtering or categorization.