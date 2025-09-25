# Madrasati Education Platform Prototype

## Overview
This is a simple Java-based prototype simulating a core feature of the Madrasati platform: student exam submission.  
It demonstrates key **reliability principles**:
- **Fault Avoidance**: Input validation for uploaded files.
- **Fault Tolerance**: Redundant saving of exam data on multiple servers.

## Features
- Concurrent student exam submissions.
- Validation of file size and null files.
- Redundant data saving on primary and backup servers.
- Simple notification system for submission events.

## Structure
- `MadrasatiApp.java` : Main application that simulates multiple students uploading exams.
- `Server.java` : Simulates a server with random failure probability.
- `ExamService.java` : Handles exam uploads, validation, and redundant saving.
- `NotificationService.java` : Sends notifications after a successful upload.

## How to Run
1. Clone this repository:
   ```
   git clone https://github.com/yourusername/MadrasatiPrototype.git
   ```
2. Navigate to the `src` folder:
   ```
   cd MadrasatiPrototype/src
   ```
3. Compile all Java files:
   ```
   javac *.java
   ```
4. Run the main application:
   ```
   java MadrasatiApp
   ```

## Example Usage
- The program simulates 5 students uploading exam files concurrently.
- The console will show:
  - Validation results
  - Any errors due to simulated server failures
  - Notifications of successful submissions

## Notes
- Server failures are randomly simulated (10% chance per save attempt).
- This prototype is for demonstration and reliability testing purposes.