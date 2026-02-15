package ui;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import model.WatchList;
import model.WatchTarget;

public class FileTamperDetector {
    private WatchList watchList;
    private Scanner scanner;
    private boolean isRunning;

    public FileTamperDetector() {
        init();
        run();
    }

    private void init() {
        scanner = new Scanner(System.in);
        watchList = new WatchList();
        isRunning = true;
    }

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

    private void displayMenu() {
        System.out.println("\nSelect an option:");
        System.out.println("a -> Add a file/folder to watch list");
        System.out.println("d -> Delete a target from watch list");
        System.out.println("s -> Show all targets in watch list");
        System.out.println("t -> Take baseline snapshot for watch list");
        System.out.println("c -> Check integrity of all targets in watch list");
        System.out.println("q -> Quit");
    }

    private void processCommand(String command) throws Exception {
        if (command.equals("a")) {
            addTarget();
        } else if (command.equals("d")) {
            deleteTarget();
        } else if (command.equals("s")) {
            showWatchList();
        } else if (command.equals("t")) {
            takeSnapshot();
        } else if (command.equals("c")) {
            checkIntegrity();
        } else if (command.equals("q")) {
            isRunning = false;
        } else {
            System.out.println("[ERROR]: Unknown command, please try again.");
        }
    }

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

    private void showWatchList() {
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

    private void takeSnapshot() throws Exception {
        List<WatchTarget> targets = watchList.getWatchList();
        if (targets.isEmpty()) {
            System.out.println("The watch list is currently empty.");
            return;
        }

        for (WatchTarget target : targets) {
            target.takeSnapshot();
        }
        System.out.println("[OK] Baseline snapshot taken for all targets in the watch list.");
    }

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
}
