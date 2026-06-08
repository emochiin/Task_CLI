# Task CLI
 
A command-line task manager built in Java - no external libraries, just pure Java.
 
## Features
 
- Add, update, and delete tasks
- Mark tasks as in-progress or done
- Filter tasks by status
- Data is persisted locally in a `tasks.json` file in your home directory
- Custom JSON parser (no external libraries)
## Requirements
 
- Java 21+
## Build
 
Open the project in IntelliJ IDEA and run:
 
**Build → Build Artifacts → Task_Tracker:jar → Build**
 
The JAR will be created at `out/artifacts/Task_Tracker_jar/Task_Tracker.jar`.
 
## Usage
 
**Windows (via batch script):**
```bash
.\task add "Buy groceries"
.\task update 1 "Buy groceries and cook dinner"
.\task delete 1
.\task mark-in-progress 1
.\task mark-done 1
.\task list
.\task list todo
.\task list in-progress
.\task list done
.\task help
```
 
**Direct JAR:**
```bash
java -jar Task_Tracker.jar add "Buy groceries"
java -jar Task_Tracker.jar update 1 "Buy groceries and cook dinner"
java -jar Task_Tracker.jar delete 1
java -jar Task_Tracker.jar mark-in-progress 1
java -jar Task_Tracker.jar mark-done 1
java -jar Task_Tracker.jar list
java -jar Task_Tracker.jar list todo
java -jar Task_Tracker.jar list in-progress
java -jar Task_Tracker.jar list done
java -jar Task_Tracker.jar help
```
 
## Project Structure
 
```
src/main/java/
├── Main.java            # Entry point, argument parsing
├── TaskCli.java         # Business logic
├── TaskRepository.java  # File I/O
├── JsonParser.java      # Custom JSON parser
├── Task.java            # Task model
└── Status.java          # Status enum (TODO, IN_PROGRESS, DONE)
```
 
## How it works
 
Tasks are stored in `~/tasks.json` in your home directory (e.g. `C:\Users\yourname\tasks.json` on Windows). The JSON is parsed manually using string operations - no external libraries like Gson or Jackson are used.
 
## Inspiration
 
This project is based on the [roadmap.sh Task Tracker project](https://roadmap.sh/projects/task-tracker).
