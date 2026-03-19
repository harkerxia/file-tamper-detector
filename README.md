# File Tamper Detector

## Quick Start Guide (Windows & macOS)

1. **Compile & Run:** Open terminal in your `main` folder and run:
   ```bash
   javac model/*.java ui/*.java
   java ui.Main
2. **Input Path:**
   * **Windows:** Copy & paste full path from File Explorer (e.g., `C:\Users\Name\Desktop\Target`).
   * **macOS:** Drag and drop the file/folder into the terminal to auto-fill the path (e.g., `/Users/Name/Desktop/Target`).

## Project Questions

### What will the application do?
The application will:
- Create a *baseline snapshot* of the selected files/folders across different regions (store **metadata** and **cryptographic hashes**).
- Scan manually/automatically and **detect tampering** by comparing the current files to the baseline.
- Show a report of changes such as **modified**, **added**, or **deleted** files.

### Who will use it?
This application is for individual users such as students, freelancers, and anyone who wants an easy integrity-check tool to verify the integrity of their important documents.

### Why is this project of interest to you?
This project interests me because:
- I want a practical tool that helps me detect unexpected changes to my files.
- I’m interested in **security** and **data integrity**, and want to learn more about hashes, salt, and cryptography etc.

## User Stories
- As a user, I want to be able to add a new watch target (a folder or file path) to my watch list so that I can track the integrity of an arbitrary number of locations.  
- As a user, I want to be able to remove a watch target from my watch list so that I can stop monitoring locations I am no longer interested in.  
- As a user, I want to be able to view the list of watch targets in my watch list so that I can confirm what locations are currently being tracked.  
- As a user, I want to be able to create a baseline snapshot for my watch list (including file metadata and hashes) so that I have a trusted reference state to compare against later.  
- As a user, I want to be able to run an integrity check for my watch list against its baseline snapshot so that I can detect files that were modified.  
- As a user, when I select the quit option from the application menu, I want to be reminded to save my watch list to file and have the option to do so or not.  
- As a user, I want to be given the option to load my watch list from file and resume my file integrity monitoring exactly where I left off.  

# Instructions for End User

- You can view the panel that displays the watch targets that have already been added to the watch list by viewing the main window upon application startup; the targets are displayed continuously in the central list panel.  
- You can generate the first required action related to the user story "adding multiple watch targets to a watch list" by clicking the "Add Target" button and selecting a file or folder path to monitor.  
- You can generate the second required action related to the user story "adding multiple watch targets to a watch list" by selecting an existing target from the central list panel and clicking the "Remove Target" button to delete it from the list.  
- You can locate my visual component by running the application; a custom splash screen image (Application Logo) will be displayed for 3 seconds before the main window opens.  
- You can save the state of my application by clicking the "Save Watch List" button in the menu bar, or by clicking "Yes" when prompted by the popup dialog upon closing the application window.  
- You can reload the state of my application by clicking the "Load Watch List" button in the menu bar.  