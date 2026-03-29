# File Tamper Detector

<p align="center">
  <img src="assets/startup_icon.png" alt="Application Logo" width="512">
</p>

![Java](https://img.shields.io/badge/Java-Swing-blue.svg)
![Security](https://img.shields.io/badge/Security-File%20Integrity-success.svg)

## Project Overview

**File Tamper Detector** is a lightweight, Java-based desktop application designed to ensure the integrity of your important documents and directories. 

Whether you are a student, freelancer, or security enthusiast, this tool allows you to create cryptographic baseline snapshots of your files. By comparing current file states against these baselines, the application can instantly detect and report any unauthorized modifications, additions, or deletions.

## Key Features

- **Intuitive GUI:** Manage your watch list easily using a clean, Swing-based graphical user interface with real-time activity logs.
- **Directory & File Monitoring:** Add specific files or entire folders to your watch list using the built-in file browser.
- **Baseline Snapshots:** Generate secure baseline snapshots that store essential metadata and cryptographic hashes of your targets.
- **Integrity Verification:** Run on-demand scans to detect tampering. The system provides detailed alerts for any files that have been modified since the last snapshot.
- **Verify & Reset Modification:** Acknowledge legitimate changes (e.g., editing your own documents) and instantly reset the baseline for specific targets to prevent future false alarms.
- **Session Management:** Save your current watch list configuration to a JSON file and load it later to resume monitoring seamlessly.

## Quick Start Guide

### Prerequisites
- **Java Development Kit (JDK):** Make sure you have Java installed (JDK 8 or higher is recommended).

### Installation & Running
1. **Clone the repository:**
   > git clone [https://github.com/harkerx/file-tamper-detector.git](https://github.com/harkerx/file-tamper-detector.git)
   > cd file-tamper-detector

2. **Compile the source code:**
   Open your terminal in the `src/main` folder (or project root, depending on your setup) and run:
   > javac model/*.java ui/*.java persistence/*.java
   
   *(If you are using an IDE like IntelliJ IDEA, Eclipse, or VSCode, you can simply open the project and run the `Main` class directly).*

3. **Launch the application:**
   > java ui.Main

### How to Use
1. **Add Targets:** Click **"Add Target"** to open the file browser and select the files or folders you want to protect.
2. **Take Snapshot:** Click **"Take Snapshot"** to record the cryptographic baseline for your selected targets.
3. **Check Integrity:** Later, click **"Check Integrity"** to scan the targets. The application will alert you if any files have been tampered with.
4. **Verify/Reset:** If you made intentional changes to a file, select it and click **"Verify / Reset Selected"** to update its baseline.
5. **Save/Load:** Use the **File** menu at the top left to save your watch list to a `.json` file for future sessions.

## Architecture & Design
This project strictly follows the **Model-View-Controller (MVC)** design pattern. The backend (`model` and `persistence` packages) handles cryptographic hashing and data storage independently of the frontend (`ui` package), which is built entirely with Java Swing.


## User Stories
- As a user, I want to be able to add a new watch target (a folder or file path) to my watch list so that I can track the integrity of an arbitrary number of locations.  
- As a user, I want to be able to remove a watch target from my watch list so that I can stop monitoring locations I am no longer interested in.  
- As a user, I want to be able to view the list of watch targets in my watch list so that I can confirm what locations are currently being tracked.  
- As a user, I want to be able to create a baseline snapshot for my watch list (including file metadata and hashes) so that I have a trusted reference state to compare against later.  
- As a user, I want to be able to run an integrity check for my watch list against its baseline snapshot so that I can detect files that were modified.  
- As a user, when I select the quit option from the application menu, I want to be reminded to save my watch list to file and have the option to do so or not.  
- As a user, I want to be given the option to load my watch list from file and resume my file integrity monitoring exactly where I left off.  
- As a user, I want to be able to verify modifications and reset the baseline snapshot of selected targets, so that I can use the current state as the new trusted reference.  

## Instructions for End User
- You can view the panel that displays the watch targets that have already been added to the watch list by viewing the main window upon application startup; the targets are displayed continuously in the central list panel.  
- You can generate the first required action related to the user story "adding multiple watch targets to a watch list" by clicking the "Add Target" button and selecting a file or folder path to monitor.  
- You can generate the second required action related to the user story "adding multiple watch targets to a watch list" by selecting an existing target from the central list panel and clicking the "Remove Target" button to delete it from the list.  
- You can locate my visual component by running the application; a custom splash screen image (Application Logo) will be displayed for a few seconds before the main window opens.  
- You can save the state of my application by clicking the "Save Watch List" or "Save Watch List As..." button in the menu bar, or by clicking "Yes" when prompted by the popup dialog upon closing the application window.  
- You can reload the state of my application by clicking the "Load Watch List" button in the menu bar.  

## Phase 4: Task 2
- Sun Mar 29 03:21:04 PDT 2026
- Took new snapshot for target: C:\Users\Administrator\Desktop\Important Docs\bitcoin_seed_phrase.txt
- Sun Mar 29 03:21:04 PDT 2026
- Added watch target to watch list: C:\Users\Administrator\Desktop\Important Docs\bitcoin_seed_phrase.txt
- Sun Mar 29 03:21:23 PDT 2026
- Took new snapshot for target: C:\Users\Administrator\Desktop\Important Docs\google_password.txt
- Sun Mar 29 03:21:23 PDT 2026
- Added watch target to watch list: C:\Users\Administrator\Desktop\Important Docs\google_password.txt
- Sun Mar 29 03:22:48 PDT 2026
- Checked integrity for target: C:\Users\Administrator\Desktop\Important Docs\bitcoin_seed_phrase.txt
- Sun Mar 29 03:22:48 PDT 2026
- Took new snapshot for target: C:\Users\Administrator\Desktop\Important Docs\bitcoin_seed_phrase.txt
- Sun Mar 29 03:22:48 PDT 2026
- Checked integrity for target: C:\Users\Administrator\Desktop\Important Docs\google_password.txt
- Sun Mar 29 03:22:48 PDT 2026
- Took new snapshot for target: C:\Users\Administrator\Desktop\Important Docs\google_password.txt
- Sun Mar 29 03:23:12 PDT 2026
- Checked integrity for target: C:\Users\Administrator\Desktop\Important Docs\google_password.txt
- Sun Mar 29 03:23:12 PDT 2026
- Took new snapshot for target: C:\Users\Administrator\Desktop\Important Docs\google_password.txt
- Sun Mar 29 03:23:31 PDT 2026
- Took new snapshot for target: C:\Users\Administrator\Desktop\Important Docs\bitcoin_seed_phrase.txt
- Sun Mar 29 03:23:43 PDT 2026
- Removed watch target from watch list: C:\Users\Administrator\Desktop\Important Docs\google_password.txt
- Sun Mar 29 03:23:48 PDT 2026
- Removed watch target from watch list: C:\Users\Administrator\Desktop\Important Docs\bitcoin_seed_phrase.txt

## Phase 4: Task 3
If I had more time to work on the project, I would refactor the relationship between my user interface classes (FileTamperDetectorGUI / FileTamperDetector) and the primary model class (WatchList) by implementing the Observer Design Pattern. Currently, as reflected in the UML class diagram, the UI classes have a direct, tightly coupled association with the WatchList. Whenever a WatchTarget is added or removed, the GUI must manually synchronize its visual components (e.g., explicitly calling listModel.addElement() or removeElement()) to match the backend data.

By refactoring this, I would make the WatchList an observable "Subject" and the UI classes "Observers". When the state of the WatchList changes, it would automatically notify the active UI to update its display. This change would significantly reduce the tight coupling between the Model and the View, ensuring a cleaner MVC architecture. It removes the redundant synchronization logic from the UI classes, making the frontend purely reactive and ensuring that the visual representation is never out of sync with the underlying data model.