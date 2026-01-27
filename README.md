# File Tamper Detector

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
- As a user, I want to be able to add/remove a new watch target (a folder or file path) to my watch list so that I can track/stop tracking the integrity of an arbitrary number of locations.  
- As a user, I want to be able to view the list of watch targets in my watch list so that I can confirm what locations are currently being tracked.  
- As a user, I want to be able to create a baseline snapshot for a selected watch target (including file metadata and hashes) so that I have a trusted reference state to compare against later.  
- As a user, I want to be able to run an integrity check for a selected watch target against its baseline snapshot so that I can detect files that were added, deleted, or modified.  
- As a user, I want to be able to browse my file system and select a folder or file to add as a watch target so that I can choose what to monitor without typing long paths.  