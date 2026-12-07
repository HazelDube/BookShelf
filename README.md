# BookShelf – Personal Library Manager

## About the Project

BookShelf is a Kotlin console application that allows users to manage their personal book collection.

The application helps users organise their books, keep track of their reading progress and manage information about authors.

This project was developed for the Software Development Tools module at SETU.

## Features

- Add, view, update and delete books.
- Add, view, update and delete authors.
- Link books to multiple authors.
- Search for books and authors.
- Filter books by genre and reading status.
- Rate books from 1 to 5.
- Add and remove favourite books.
- Get a random book recommendation.
- View reading statistics.
- Save and load data using JSON.

## Data Models

The two main models in this project are Book and Author.

The BookAuthor model is used to link books and authors together.

This creates a many-to-many relationship, meaning a book can have multiple authors and an author can have multiple books.

## Project Structure

| Package | Description |
|---|---|
| models | Stores book and author information |
| services | Handles the main application functions |
| persistence | Saves and loads data |
| utils | Handles user input and validation |
| ui | Displays the console menus |

Main.kt is used to start the application.

The test folder contains the unit tests for the project.

## Technologies Used

- Kotlin
- IntelliJ IDEA
- Java 21
- Gradle
- Git and GitHub
- JUnit 5
- Jackson JSON
- JaCoCo
- Dokka
- Ktlint
- GitHub Actions

## How to Run the Application

Clone the project from GitHub:

    git clone https://github.com/HazelDube/BookShelf.git
    cd BookShelf

Build the project:

    ./gradlew build

Run the application:

    ./gradlew run

The application can also be started by running Main.kt in IntelliJ.

Java 21 is required for the current Gradle setup.

## Main Menu

    ==============================
             BOOKSHELF
       Personal Library Manager
    ==============================
    1. Manage Books
    2. Manage Authors
    3. Manage Book-Author Links
    4. Search and Filter
    5. Reports and Statistics
    6. Favourites
    7. Recommend a Book
    8. Save Library
    9. Load Library
    0. Exit

## Testing

JUnit was used to test different parts of the application.

The tests cover:

- Adding, updating and deleting books.
- Adding, updating and deleting authors.
- Linking books and authors.
- Preventing duplicate relationships.
- Checking invalid input.
- Calculating reading statistics.
- Saving and loading data.

Test Driven Development (TDD) was used during parts of the project by writing tests before implementing the functions.

To run the tests:

    ./gradlew test

## Gradle Tasks

| Task | Description |
|---|---|
| build | Builds and checks the project |
| run | Runs the application |
| test | Runs unit tests |
| jacocoTestReport | Generates code coverage reports |
| dokkaGeneratePublicationHtml | Generates documentation |
| ktlintCheck | Checks code formatting |
| ktlintFormat | Formats the code |
| projectInfo | Displays project information |
| qualityCheck | Runs tests, coverage and documentation |

The projectInfo and qualityCheck tasks were added as extra Gradle tasks for this project.

## GitHub Workflow

GitHub was used throughout the development of this project.

- Issues were used to plan tasks.
- Branches were used to develop different features.
- Commits were used to save changes.
- Pull requests were used to merge changes.
- Releases were used to track different versions.
- GitHub Actions was used to automatically build and test the project.

## Saving and Loading Data

JSON is used to save books, authors and their relationships.

The data is saved in a file called library.json. This allows users to load their library again after closing the application.

## Project Versions

| Version | Description |
|---|---|
| v0.1.0 | Book and author management |
| v0.2.0 | Searching, filtering and reports |
| v0.3.0 | JSON saving and loading |
| v0.4.0 | Gradle tools and GitHub Actions |

## Future Improvements

If I had more time, I would like to add:

- Reading goals.
- Book borrowing and lending.
- Search books using ISBN.
- A graphical user interface.

## What I Learned

This project helped me improve my understanding of Kotlin, unit testing, Gradle and GitHub.

I also learned how to manage relationships between different data models, organise code into packages and fix errors during development.

## Acknowledgements

Lecture notes and sample projects were used as learning resources.

AI assistance was used for testing, debugging, documentation and code development.