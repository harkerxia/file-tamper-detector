package ui;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.WatchList;
import model.WatchTarget;
import persistence.WatchListReader;
import persistence.WatchListWriter;


/**
 * Represents the main console-based user interface for the File Tamper Detector application.
 * Handles user input, displays menus, and delegates actions to the underlying model
 * and persistence layers to manage and monitor file integrity.
 */
@ExcludeFromJacocoGeneratedReport
public class FileTamperDetector {
    private WatchList watchList;
    private Scanner scanner;
    private boolean isRunning;
    private static final String DEFAULT_PATH = "./data/watchlist.json";

    // EFFECTS: initializes the application, sets up the watch list, and starts the main menu loop
    public FileTamperDetector() {
        init();
        run();
    }

    // MODIFIES: this
    // EFFECTS: initializes the scanner, an empty watch list, and sets the running state to true
    private void init() {
        scanner = new Scanner(System.in);
        watchList = new WatchList();
        isRunning = true;
    }

    // EFFECTS: prompts the user for a file path for a specific action. 
    //          Returns the user input, or the DEFAULT_PATH if the user simply presses Enter.
    private String getPathFromUser(String action) {
        System.out.print("Enter path to " + action + " (Press Enter for default: " + DEFAULT_PATH + "): ");
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? DEFAULT_PATH : input;
    }

    // MODIFIES: this
    // EFFECTS: processes user input in a continuous loop until the user chooses to quit
    private void run() {
        System.out.println("--- File Tamper Detector Running ---");
        while (isRunning) {
            displayMenu();
            String command = scanner.nextLine().toLowerCase();
            try {
                processCommand(command);
            } catch (Exception e) {
                System.out.println("[ERROR]: " + e.getMessage());
            }
        }
        System.out.println("Cya nya!");
    }

    // EFFECTS: displays the main menu of options to the user
    private void displayMenu() {
        System.out.println("\nSelect an option:");
        System.out.println("a -> Add a file/folder to watch list");
        System.out.println("d -> Delete a target from watch list");
        System.out.println("v -> View all targets in watch list");
        System.out.println("t -> Take baseline snapshot for watch list");
        System.out.println("c -> Check integrity of all targets in watch list");
        System.out.println("s -> Save watch list to json file");
        System.out.println("l -> Load the watch list from json file");
        System.out.println("q -> Quit");
    }

    // EFFECTS: saves the current watch list to a JSON file at a user-specified or default path
    private void saveWatchList() {
        String path = getPathFromUser("save");
        try {
            WatchListWriter writer = new WatchListWriter(path);
            writer.open();
            writer.write(this.watchList);
            writer.close();
            System.out.println("[OK] Watch list successfully saved to " + path);
        } catch (Exception e) {
            System.out.println("[ERROR]: Failed to save to " + path + ". " + e.getMessage());
        }
    }

    // MODIFIES: this
    // EFFECTS: loads the watch list from a JSON file, replacing the current watch list in memory.
    //          Prompts the user to save first if the current watch list is not empty.
    private void loadWatchList() {
        if (!watchList.getWatchList().isEmpty()) {
            System.out.println("\n[WARNING]: Loading a new file will overwrite your current targets!");
            if (selectHelper("Do you want to save your current watch list first? (y/n): ")) {
                saveWatchList();
            }
        }
        
        String path = getPathFromUser("load");

        try {
            WatchListReader reader = new WatchListReader(path);
            this.watchList = reader.read();
            System.out.println("[OK] Watch list loaded from " + path);
        } catch (Exception e) {
            System.out.println("[ERROR]: Cannot load from " + path + ". (File might not exist yet)");
        }
    }

    // EFFECTS: helper method that repeatedly prompts the user with the given message 
    //          until they enter a valid 'y' (returns true) or 'n' (returns false)
    private boolean selectHelper(String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y")) {
                return true;
            } else if (input.equals("n")) {
                return false;
            } else {
                System.out.print("Invalid input. Please enter 'y' or 'n': ");
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: evaluates the user's command string and executes the corresponding application feature
    private void processCommand(String command) throws Exception {
        if (command.equals("a")) {
            addTarget();
        } else if (command.equals("d")) {
            deleteTarget();
        } else if (command.equals("v")) {
            viewWatchList();
        } else if (command.equals("t")) {
            takeSnapshot();
        } else if (command.equals("c")) {
            checkIntegrity();
        } else if (command.equals("s")) {
            saveWatchList();
        } else if (command.equals("l")) {
            loadWatchList();
        } else if (command.equals("q")) {
            quitApplication();
        } else {
            System.out.println("[ERROR]: Unknown command, please try again.");
        }
    }

    // MODIFIES: this
    // EFFECTS: prompts user for a path, creates a new WatchTarget, and adds it to the watch list
    private void addTarget() throws Exception {
        System.out.print("Enter the path to add to the watch list: ");
        String path = scanner.nextLine();
        try {
            WatchTarget target = new WatchTarget(path);
            watchList.addWatchTarget(target);
            System.out.println("[OK] Successfully added: " + path);
        } catch (IOException e) {
            System.out.println("[ERROR]: Cannot find file at " + path);
        } catch (Exception e) {
            System.out.println("[ERROR]: " + e.getMessage());
        }
    }

    // MODIFIES: this
    // EFFECTS: prompts user for a path and removes the corresponding target from the watch list if found
    private void deleteTarget() throws Exception {
        List<WatchTarget> targets = watchList.getWatchList();
        if (targets.isEmpty()) {
            System.out.println("The watch list is currently empty.");
            return;
        }

        System.out.print("Enter the path to delete from the watch list: ");
        String path = scanner.nextLine();
        WatchTarget targetToRemove = null;
        for (WatchTarget target : targets) {
            if (target.getPath().equals(path)) {
                targetToRemove = target;
                break;
            }
        }
        if (targetToRemove != null) {
            watchList.removeWatchTarget(targetToRemove);
            System.out.println("[OK] Successfully deleted: " + path);
        } else {
            System.out.println("[ERROR]: Path not found in watch list: " + path);
        }
    }

    // EFFECTS: prints all currently monitored paths in the watch list to the console
    private void viewWatchList() {
        List<WatchTarget> targets = watchList.getWatchList();
        if (targets.isEmpty()) {
            System.out.println("The watch list is currently empty.");
        } else {
            System.out.println("Current Watch List:");
            for (WatchTarget target : targets) {
                System.out.println(" - " + target.getPath());
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: takes a new baseline snapshot for every target currently in the watch list
    private void takeSnapshot() throws Exception {
        List<WatchTarget> targets = watchList.getWatchList();
        if (targets.isEmpty()) {
            System.out.println("The watch list is currently empty.");
            return;
        }

        int count = 0;
        for (WatchTarget target : targets) {
            try {
                target.takeSnapshot();
                count++;
            } catch (IOException e) {
                System.out.println("[ERROR]: Cannot take snapshot for " + target.getPath() + ". File might not exist.");
            } catch (Exception e) {
                System.out.println("[ERROR]: " + e.getMessage());
            }
        }
        System.out.println("[OK] Baseline snapshot taken for " + count + " targets in the watch list.");
    }

    // MODIFIES: this
    // EFFECTS: compares current file states against their baselines and prints a report of any changes
    private void checkIntegrity() throws Exception {
        System.out.println("Running integrity check...");
        List<WatchTarget> targets = watchList.getWatchList();
        boolean isAlert = false;
        for (WatchTarget target : targets) {
            List<String> report = target.checkIntegrity();
            if (!report.isEmpty()) {
                System.out.println(target.getPath());
                for (String issue : report) {
                    System.out.println(" - [ALERT] " + issue);
                }
                isAlert = true;
            }
        }
        if (!isAlert) {
            System.out.println("[OK] No changes detected for targets in the watch list.");
        }
    }

    // MODIFIES: this
    // EFFECTS: prompts the user to save their progress, then terminates the application loop
    private void quitApplication() {
        if (selectHelper("Would you like to save your watch list before quitting? (y/n): ")) {
            saveWatchList();
        }
        isRunning = false;
    }
}