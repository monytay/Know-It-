Quiz Time (Android)

Overview
Quiz Time is a lightweight Android quiz app that challenges users across four categories: Geography, History, Art, and Nature. 
Each session contains 10 randomized questions. At the end of the quiz, the user receives a total score and tailored feedback per category.
The app is built in Java with XML layouts, uses multiple Activities (one per question and one for results), and includes unit tests for data integrity.

Features
-Randomized question order every run (stable within a session).
-4 categories with per-category attempt and correct counters.
-10 sequential screens (Question1 → Question10) + Final summary featuring feedback.
-Simple, built with plain Java and XML layouts, without extra libraries.
-Unit tests for the repository and store logic.

Project Structure
MainActivity: Entry point of the app, provides a start button to launch the quiz.
Question1 – Question10: Ten nearly identical screens that display questions, answer options, and update state.
QuestionRepo: Holds the full dataset of questions, correct answers, and wrong answers, organized by category.
QuestionStore: Provides a session-scoped shuffled copy of questions. Can be reset when the game restarts.
Final: Displays the score, per-category results, and feedback messages.
QuestionRepoAndQuestionStoreTest: JUnit tests for validating the data structure and shuffling logic.

app/
    src/
        java/com.example.quiz_time/
            MainActivity.java - handling starting the quiz
            Question1.java - Question10.java - handling individual random questions, answers, score and categories of answers
            QuestionRepo.java - holding the data structure of questions, methods for retrieving data, all questions.
            QuestionStore.java - handles mixing questions so the user recieves random questions on every new quiz start, and resting thes same data
            Final.java - recieves final score and handles the feedback logic
        res/layout/
            activity_main.xml
            activity_question1.xml - activity_question10.xml
            activity_final.xml
    test [unitTest]/java/com.example.quiz_time/
        QuestionRepoAndQuestionStoreTest.java


State Flow
Data passed between activities:
Score.
Current question index.
Per-category attempts and correct answers.
At each question screen:
The app loads the question by index.
Determines its category and increments attempts.
If correct, increments both score and correct counter for the category.
After a short delay, transitions to the next screen until reaching Final.

User Interface Flow
MainActivity → Question1 → Question2 … → Question10 → Final → Home → MainActivity.
Each screen displays a question, four answer options, and the current score
The Final screen shows:
Total score.
Feedback message tailored to each category attempted.
A button to return Home.

Testing
Unit tests cover:
Repository integrity:
Ensures the dataset is not empty.
Ensures each question has text, a correct answer, and exactly three wrong answers.
Shuffle contract:
Ensures shuffleAll returns a list of the same size.
Ensures shuffled list is a different instance than the original.
Tests are written with JUnit and located in the test [unitTest] folder.

Implementation Notes
MainActivity: Minimal entry screen that starts the quiz.
Question screens: Template based, identical except for layout IDs. They handle state passing and scoring logic.
QuestionRepo: Contains the question and answer data structure, methods and all the questions.
QuestionStore: A static store that ensures a single shuffled dataset is used consistently during a session. Reset when returning to MainActivity.
Final: Summarizes the results, displays encouragement or humor depending on scores, and resets the app on restart.

Build and Run
-Run from Android Studio
-CLI
    ./gradlew assembleDebug
    ./gradlew installDebug
-Test
    ./gradlew test

Packaging and APK
-Android Studio: Build → Build Bundle(s) / APK(s) → Build APK(s) → 
copy APK from the notification (or app/build/outputs/apk/debug/).

-Share the APK via email/Drive/WhatsApp. Testers must enable “Install unknown apps”
on their device.

