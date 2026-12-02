# File Tamper Detector

<p align="center">
  <img src="assets/startup_icon.png" alt="Application Logo" width="256">
</p>

![Java](https://img.shields.io/badge/Java-Swing-blue)
![Security](https://img.shields.io/badge/Security-File%20Integrity-success)
![Architecture](https://img.shields.io/badge/Architecture-MVC-orange)
![Testing](https://img.shields.io/badge/Testing-JUnit-purple)

## Project Overview

**File Tamper Detector** is a lightweight, Java-based desktop application designed to help users monitor the integrity of their important documents and directories.

Whether you are a student, freelancer, or security enthusiast, this tool allows you to create cryptographic baseline snapshots of your files. By comparing current file states against these baselines, the application can detect and report unexpected modifications, additions, or deletions.

## Key Features

- **Intuitive GUI:** Manage your watch list easily using a clean, Swing-based graphical user interface with real-time activity logs.
- **Directory & File Monitoring:** Add specific files or entire folders to your watch list using the built-in file browser.
- **Baseline Snapshots:** Generate secure baseline snapshots that store essential metadata and cryptographic hashes of your targets.
- **Integrity Verification:** Run on-demand scans to detect tampering. The system provides detailed alerts for any files that have been modified since the last snapshot.
- **Verify & Reset Modification:** Acknowledge legitimate changes (e.g., editing your own documents) and instantly reset the baseline for specific targets to prevent future false alarms.
- **Session Management:** Save your current watch list configuration to a JSON file and load it later to resume monitoring seamlessly.

## Quick Start

### Prerequisites

- Java Development Kit (JDK)
- Visual Studio Code with Extension Pack for Java, or another Java IDE

### Installation & Running

Clone the repository:

```bash
git clone https://github.com/harkerxia/file-tamper-detector.git
cd file-tamper-detector
```

1. Open the project folder in your IDE.
2. Ensure the JAR files in `lib/` are included in the project classpath.
3. Run the `Main` class in `src/main/ui/`.

### How to Use
1. **Add Targets:** Click **"Add Target"** to open the file browser and select the files or folders you want to monitor.
2. **Take Snapshot:** Click **"Take Snapshot"** to record the cryptographic baseline for your selected targets.
3. **Check Integrity:** Later, click **"Check Integrity"** to scan the targets. The application will report any changes detected since the last snapshot.
4. **Verify/Reset:** If you made intentional changes to a file, select it and click **"Verify / Reset Selected"** to update its baseline.
5. **Save/Load:** Use the **File** menu at the top left to save your watch list to a `.json` file for future sessions.

## Architecture & Design

The application follows an MVC-based architecture, separating domain logic, data persistence, and user interface components.

- `src/main/model/` — Watchlists, snapshots, file integrity checks, and event logging.
- `src/main/persistence/` — JSON serialization and deserialization.
- `src/main/ui/` — Java Swing interface and user interactions.
- `src/test/` — JUnit tests for core application logic.
- `lib/` — External dependencies.
- `assets/` — Application resources.

[View UML Design Diagram](./UML_Design_Diagram.png)