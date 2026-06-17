# Hero Guild Against The Demon King

SENG201 Project - Team 20

This project is a JavaFX adventure management game. The player creates a hero guild, chooses starting adventurers, manages gold and items, buys and sells items in the market, recruits new adventurers, and sends the main party on expeditions.


---

## Authors

- Kaicheng Wu
- Jinhang Li

---

## Requirements

To build and run this project, you need:

- Java JDK 25
- IntelliJ IDEA
- Git
- Gradle wrapper included in this project

You do not need to install Gradle separately because this project includes:

```text
gradlew
gradlew.bat
gradle/wrapper
```

---

## How to Clone the Project

Open a terminal and run:

```bash
git clone https://eng-git.canterbury.ac.nz/seng201-2026/team-20.git
cd team-20
```

---

## How to Open the Project in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Click `Open`.
3. Select the `team-20` project folder.
4. If IntelliJ asks whether to trust the project, click `Trust Project`.
5. If IntelliJ asks to load Gradle scripts, click `Load Gradle Project`.
6. Wait for IntelliJ to finish importing the Gradle project.

If the project does not load correctly, open the Gradle panel on the right side of IntelliJ and click the refresh button.

---

## How to Run the Program from IntelliJ

1. Open this file:

```text
src/main/java/seng201/team0/App.java
```

2. Click the green run button next to the `main` method.
3. The JavaFX game window should open.

---

## How to Run the Program from the Terminal

### Windows

```bash
.\gradlew.bat run
```

### Linux / Mac

```bash
./gradlew run
```

The JavaFX game window should open after the command runs.

---

## How to Run Unit Tests

### Windows

```bash
.\gradlew.bat test
```

### Linux / Mac

```bash
./gradlew test
```

The unit tests are stored in:

```text
src/test/java/seng201/team0/unittests
```

The tests focus on the main non-GUI logic, including:

- Adventurer behaviour
- Guild management
- Market buying and selling
- Expedition data
- Game environment logic

GUI behaviour is tested manually by running the application.

---

## How to Generate Javadocs

### Windows

```bash
.\gradlew.bat javadoc
```

### Linux / Mac

```bash
./gradlew javadoc
```

The generated Javadoc files will be created in:

```text
build/docs/javadoc
```

---

## How to Build the Project

### Windows

```bash
.\gradlew.bat build
```

### Linux / Mac

```bash
./gradlew build
```

This will compile the project and run the unit tests.

---

## How to Build the JAR

### Windows

```bash
.\gradlew.bat jar
```

### Linux / Mac

```bash
./gradlew jar
```

The JAR file will be created in:

```text
build/libs
```

---

## How to Run the Built JAR

After building the JAR, run:

```bash
java -jar build/libs/seng201_team0-1.0-SNAPSHOT.jar
```

Note: The final submitted JAR should be built and tested on Linux Mint as required by the project instructions.

---

## Project Structure

```text
src/main/java/seng201/team0
├── App.java
├── gui
│   ├── SetupWindow.java
│   ├── SetupController.java
│   ├── MainGameController.java
│   ├── GuildHallController.java
│   ├── GuildOverviewController.java
│   ├── MarketController.java
│   ├── ExpeditionController.java
│   └── EndScreenController.java
├── models
│   ├── Adventurer.java
│   ├── Expedition.java
│   ├── Guild.java
│   └── Item.java
└── services
    ├── GameEnvironment.java
    └── MarketService.java
```

FXML and CSS files are stored in:

```text
src/main/resources/fxml
```

Unit tests are stored in:

```text
src/test/java/seng201/team0/unittests
```

---

## Game Overview

The game starts with a setup screen where the player chooses:

- Guild name
- Number of expeditions
- Difficulty
- Three starting heroes

After setup, the player can:

- View guild information
- Recruit adventurers from the guild hall
- Buy and sell items in the market
- Move adventurers between the main party and reserves
- Retire adventurers
- Use items on adventurers
- Choose and complete expeditions
- Trigger random events after expeditions
- Reach the final end screen after completing all expeditions or losing the game

---

## Notes

- The main game logic is stored in the `models` and `services` packages.
- JavaFX controllers are stored in the `gui` package.
- The GUI uses FXML files and a CSS file for simple styling.
- Unit tests focus on model and service logic rather than JavaFX GUI components.
- Generated files such as `.gradle`, `.idea`, `build`, `.DS_Store`, `.class`, and `out` are ignored by Git.

## Use of AI Tools

ChatGPT was used as a support tool during development. It was used to help with debugging, explaining Java/JavaFX concepts, planning tests, improving documentation, and reviewing code structure.

All final code was reviewed, edited, and understood by the team members before submission. The team is responsible for the submitted implementation.

A copy of the relevant ChatGPT conversation is included in the final submission as required by the project specification.