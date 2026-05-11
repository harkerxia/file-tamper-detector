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
