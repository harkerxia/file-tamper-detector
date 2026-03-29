package ui;

import java.awt.*;
import java.io.*;
import javax.swing.*;
import java.util.List;

import model.Event;
import model.EventLog;
import model.WatchList;
import model.WatchTarget;

import persistence.WatchListReader;
import persistence.WatchListWriter;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

/**
 * The Graphical User Interface for the File Tamper Detector application.
 */
@ExcludeFromJacocoGeneratedReport
public class FileTamperDetectorGUI {
    private JFrame frame;
    private WatchList watchList;
    private DefaultListModel<String> listModel;
    private JList<String> targetList;
    private JTextArea logArea;
    private String currentWatchListPath = ".";

    // EFFECTS: initializes the GUI, shows splash screen, and sets up main window
    public FileTamperDetectorGUI() {
        frame = new JFrame("File Tamper Detector - Developed by HarkerX");
        watchList = new WatchList();
        
        showSplashScreen();
        
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setSize(1536, 864);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        frame.setIconImage(new ImageIcon("./assets/ui_icon.png").getImage());
        initMenu();
        initCenterPanel();
        initBottomPanel();
        initRightPanel();
        initWindowListener();

        frame.setVisible(true);
    }

    // EFFECTS: displays a splash screen with logo, text, and a progress bar
    private void showSplashScreen() {
        JWindow splash = new JWindow();
        splash.setLayout(new BorderLayout());

        ImageIcon originalIcon = new ImageIcon("./assets/startup_icon.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(512, 512, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(scaledImage));
        splash.add(logoLabel, BorderLayout.CENTER);

        JProgressBar progressBar = setupSplashBottom(splash);

        splash.pack();
        splash.setSize(Math.max(splash.getWidth(), 350), Math.max(splash.getHeight(), 234));
        splash.setLocationRelativeTo(null);
        splash.setVisible(true);

        runSplashAnimation(progressBar, splash);
    }

    // MODIFIES: splash
    // EFFECTS: sets up the bottom text and progress bar for the splash screen, returns the progress bar
    private JProgressBar setupSplashBottom(JWindow splash) {
        JPanel bottomPanel = new JPanel(new BorderLayout());
        JLabel textLabel = new JLabel("FileTamperDetector is initializing...", JLabel.CENTER);
        textLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setForeground(new Color(0, 120, 215));
        progressBar.setStringPainted(true);
        
        bottomPanel.add(textLabel, BorderLayout.NORTH);
        bottomPanel.add(progressBar, BorderLayout.SOUTH);
        splash.add(bottomPanel, BorderLayout.SOUTH);
        
        return progressBar;
    }

    // MODIFIES: progressBar
    // EFFECTS: animates the progress bar for a few seconds then closes the splash screen
    private void runSplashAnimation(JProgressBar progressBar, JWindow splash) {
        Integer t = 1;
        try {
            for (int i = 0; i <= 100; i++) {
                progressBar.setValue(i);
                Thread.sleep(t * 10); 
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        splash.dispose();
    }

    // MODIFIES: this
    // EFFECTS: sets up the top menu bar for saving and loading
    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        
        JMenuItem loadItem = new JMenuItem("Load Watch List");
        loadItem.addActionListener(e -> loadWatchList());
        
        JMenuItem saveItem = new JMenuItem("Save Watch List");
        saveItem.addActionListener(e -> saveWatchList("save"));

        JMenuItem saveAsItem = new JMenuItem("Save Watch List As...");
        saveAsItem.addActionListener(e -> saveWatchList("saveAs"));

        fileMenu.add(loadItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);
    }

    // MODIFIES: this
    // EFFECTS: sets up the central list panel to display watch targets and selection button
    private void initCenterPanel() {
        listModel = new DefaultListModel<>();
        targetList = new JList<>(listModel);
        targetList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        
        JScrollPane listScroller = new JScrollPane(targetList);
        listScroller.setBorder(BorderFactory.createTitledBorder("Watch Targets"));
        
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(listScroller, BorderLayout.CENTER);
        
        JButton btnSelectAll = new JButton("Select All / Deselect All");
        btnSelectAll.addActionListener(e -> toggleSelectAll());

        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        selectionPanel.add(btnSelectAll);
        centerPanel.add(selectionPanel, BorderLayout.SOUTH);
        
        frame.add(centerPanel, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: sets up the bottom text area for console-like logs
    private void initBottomPanel() {
        logArea = new JTextArea(15, 50);
        logArea.setEditable(false);
        JScrollPane logScroller = new JScrollPane(logArea);
        logScroller.setBorder(BorderFactory.createTitledBorder("Activity Logs"));
        frame.add(logScroller, BorderLayout.SOUTH);
        printLog("System started. Welcome to File Tamper Detector!");
    }

    // MODIFIES: this
    // EFFECTS: sets up the right panel with control buttons
    private void initRightPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(60, 10, 120, 10));

        JButton btnAdd = new JButton("Add Target");
        btnAdd.addActionListener(e -> addTarget());

        JButton btnRemove = new JButton("Remove Target");
        btnRemove.addActionListener(e -> removeTargets());

        JButton btnSnapshot = new JButton("Take Snapshot");
        btnSnapshot.addActionListener(e -> takeSnapshot());
        
        JButton btnVerify = new JButton("Verify / Reset Selected");
        btnVerify.addActionListener(e -> verifySelectedTargets());

        JButton btnCheck = new JButton("Check Integrity");
        btnCheck.addActionListener(e -> checkIntegrity());

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);
        buttonPanel.add(btnSnapshot);
        buttonPanel.add(btnVerify);
        buttonPanel.add(btnCheck);
        frame.add(buttonPanel, BorderLayout.EAST);
    }

    // EFFECTS: sets up the window closing event to prompt for save
    private void initWindowListener() {
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                if (watchList.getWatchList().isEmpty()) {
                    printAllLogs();
                    System.exit(0);
                }
                int option = JOptionPane.showConfirmDialog(frame, 
                        "Would you like to save your watch list before quitting?", 
                        "Quit", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
                if (option == JOptionPane.YES_OPTION) {
                    saveWatchList("save");
                    printAllLogs();
                    System.exit(0);
                } else if (option == JOptionPane.NO_OPTION) {
                    printAllLogs();
                    System.exit(0);
                }
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: appends a message to the bottom log area
    private void printLog(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    // EFFECTS: prints all logged events to the console before exiting
    private void printAllLogs() {
        for (Event log : EventLog.getInstance()) {
            System.out.println(log.toString());
        }
    }

    // MODIFIES: this
    // EFFECTS: toggles selection of all items in the list
    private void toggleSelectAll() {
        if (targetList.getSelectedIndices().length == listModel.getSize()) {
            targetList.clearSelection();
        } else {
            int end = listModel.getSize() - 1;
            if (end >= 0) {
                targetList.setSelectionInterval(0, end);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: opens file browser, adds selected file/folder to model and GUI list
    private void addTarget() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        int returnVal = chooser.showOpenDialog(frame);
        
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            String path = file.getAbsolutePath();
            if (listModel.contains(path)) {
                printLog("[WARNING] Target already exists: " + path);
                return;
            }
            try {
                WatchTarget target = new WatchTarget(path);
                watchList.addWatchTarget(target);
                listModel.addElement(path);
                printLog("[OK] Successfully added: " + path);
            } catch (Exception e) {
                printLog("[ERROR] Failed to add: " + e.getMessage());
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: removes selected targets from the model and GUI list
    private void removeTargets() {
        List<String> selectedPaths = targetList.getSelectedValuesList();
        if (selectedPaths.isEmpty()) {
            printLog("[WARNING] No targets selected for removal.");
            return;
        }
        
        for (String path : selectedPaths) {
            removeTarget(path);
        }
    }

    // MODIFIES: this
    // EFFECTS: helper method to find and remove a single target by path
    private void removeTarget(String path) {
        try {
            WatchTarget targetToRemove = null;
            for (WatchTarget t : watchList.getWatchList()) {
                if (t.getPath().equals(path)) {
                    targetToRemove = t;
                    break;
                }
            }
            if (targetToRemove != null) {
                watchList.removeWatchTarget(targetToRemove);
                listModel.removeElement(path);
                printLog("[OK] Successfully Removed: " + path);
            }
        } catch (Exception e) {
            printLog("[ERROR] Could not remove " + path);
        }
    }

    // EFFECTS: takes a new snapshot for selected targets to reset their baseline
    private void verifySelectedTargets() {
        List<String> selectedPaths = targetList.getSelectedValuesList();
        if (selectedPaths.isEmpty()) {
            JOptionPane.showMessageDialog(frame, 
                    "Please select targets from the list to verify/reset.", 
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        for (String path : selectedPaths) {
            resetBaselineForPath(path);
        }
    }

    // MODIFIES: this
    // EFFECTS: helper to find target by path and take a new snapshot. 
    //          Removes the target completely if it no longer exists on the disk.
    private void resetBaselineForPath(String path) {
        WatchTarget targetToReset = null;
        
        for (WatchTarget t : watchList.getWatchList()) {
            if (t.getPath().equals(path)) {
                targetToReset = t;
                break;
            }
        }
        
        if (targetToReset != null) {
            try {
                WatchTarget newTarget = new WatchTarget(path);
                watchList.removeWatchTarget(targetToReset);
                watchList.addWatchTarget(newTarget);
                printLog("[OK] Verified & Reset baseline for: " + path);
            } catch (Exception e) {
                printLog("[ERROR] Target no longer exists on disk: " + path);
                watchList.removeWatchTarget(targetToReset);
                listModel.removeElement(path); 
                printLog("[INFO] Automatically removed missing target from watch list.");
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: takes a baseline snapshot for selected targets, or all if none selected
    private void takeSnapshot() {
        if (watchList.getWatchList().isEmpty()) {
            printLog("[WARNING] Watch list is empty. Nothing to snapshot.");
            JOptionPane.showMessageDialog(frame, "The watch list is currently empty.\nPlease add targets first.", 
                    "Empty Watch List", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        List<String> selectedPaths = targetList.getSelectedValuesList();
        boolean processAll = selectedPaths.isEmpty();
        
        if (processAll) {
            printLog("[INFO] No targets selected. Taking snapshot for ALL targets.");
        } else {
            printLog("[INFO] Taking snapshot for " + selectedPaths.size() + " selected targets.");
        }

        processSnapshots(selectedPaths, processAll);
    }

    // MODIFIES: this
    // EFFECTS: helper method to iterate through targets and take snapshots
    private void processSnapshots(List<String> selectedPaths, boolean processAll) {
        int count = 0;
        for (WatchTarget target : watchList.getWatchList()) {
            if (processAll || selectedPaths.contains(target.getPath())) {
                try {
                    target.takeSnapshot();
                    count++;
                } catch (Exception e) {
                    printLog("[ERROR] Snapshot failed for " + target.getPath());
                }
            }
        }
        printLog("[OK] Baseline snapshot taken for " + count + " targets.");
    }

    // EFFECTS: checks integrity against snapshots and displays a summary pop-up
    private void checkIntegrity() {
        if (watchList.getWatchList().isEmpty()) {
            JOptionPane.showConfirmDialog(frame, 
                    "The watch list is currently empty.\nPlease add targets first.", 
                    "Empty Watch List", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        List<String> selectedPaths = targetList.getSelectedValuesList();
        boolean processAll = selectedPaths.isEmpty();
        
        if (processAll) {
            printLog("\n--- Running Integrity Check (ALL) ---");
        } else {
            printLog("\n--- Running Integrity Check (Selected " + selectedPaths.size() + " Files) ---");
        }
        
        int[] stats = {0, 0, 0}; 
        
        for (WatchTarget target : watchList.getWatchList()) {
            if (processAll || selectedPaths.contains(target.getPath())) {
                stats[0]++;
                processIntegrityTarget(target, stats);
            }
        }
        
        showIntegritySummary(stats);
    }

    // MODIFIES: stats
    // EFFECTS: helper method to process a single target and update statistics
    private void processIntegrityTarget(WatchTarget target, int[] stats) {
        try {
            List<String> report = target.checkIntegrity();
            if (!report.isEmpty()) {
                printLog("[ALERT] Changes found in: " + target.getPath());
                for (String issue : report) {
                    printLog("    -> " + issue);
                }
                stats[1]++;
                stats[2] += report.size();
            }
        } catch (Exception e) {
            printLog("[ERROR] Failed to check integrity for " + target.getPath());
        }
    }

    // EFFECTS: displays a summary pop-up after integrity check
    private void showIntegritySummary(int[] stats) {
        printLog("--- End of Integrity Check ---\n");
        String message = String.format("Integrity Check Complete!\n\n" 
                        + "Total files checked: %d\nFiles modified: %d\nTotal modifications found: %d", 
                stats[0], stats[1], stats[2]);
        
        int messageType = (stats[1] > 0) ? JOptionPane.WARNING_MESSAGE : JOptionPane.INFORMATION_MESSAGE;
        
        if (stats[1] == 0) {
            printLog("[OK] No changes detected. All files are secure.");
        }
        
        JOptionPane.showMessageDialog(frame, message, "Integrity Check Summary", messageType);
    }

    // EFFECTS: saves current watch list to JSON by opening file browser to choose save location
    private void saveWatchList(String mode) {
        if (mode.equals("save") && !currentWatchListPath.equals(".")) {
            executeSave(currentWatchListPath);
            return;
        }

        JFileChooser chooser = new JFileChooser(new java.io.File("."));
        chooser.setDialogTitle("Save Watch List As...");
        int userSelection = chooser.showSaveDialog(frame);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            if (!path.toLowerCase().endsWith(".json")) {
                path += ".json";
            }
            currentWatchListPath = path;
            executeSave(path);
        }
    }

    // EFFECTS: helper method that executes the actual file saving logic
    private void executeSave(String path) {
        try {
            WatchListWriter writer = new WatchListWriter(path);
            writer.open();
            writer.write(this.watchList);
            writer.close();
            printLog("[OK] Saved watch list to " + path);
            JOptionPane.showMessageDialog(frame, "The watch list is successfully saved to " + path + ".", 
                    "Watch List Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            printLog("[ERROR] Failed to save to " + path);
            JOptionPane.showMessageDialog(frame, "Failed to save the watch list to " + path + ".", 
                    "Save Watch List", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: opens file browser to choose load location and prompts for save
    private void loadWatchList() {
        JFileChooser chooser = new JFileChooser(new java.io.File("."));
        chooser.setDialogTitle("Open Watch List");
        int returnVal = chooser.showOpenDialog(frame);
        
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            if (!watchList.getWatchList().isEmpty()) {
                int option = JOptionPane.showConfirmDialog(frame, 
                        "Would you like to save your watch list before loading a new one?", 
                        "Save Watch List", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
                if (option == JOptionPane.YES_OPTION) {
                    saveWatchList("save");
                } else if (option == JOptionPane.CANCEL_OPTION || option == JOptionPane.CLOSED_OPTION) {
                    return;
                }
            }
            String path = chooser.getSelectedFile().getAbsolutePath();
            currentWatchListPath = path;
            executeLoad(path);
        }
    }

    // MODIFIES: this
    // EFFECTS: helper method that executes the actual file loading logic
    private void executeLoad(String path) {
        try {
            WatchListReader reader = new WatchListReader(path);
            this.watchList = reader.read();
            updateListModelAfterLoad();
            printLog("[OK] Loaded watch list from " + path);
            JOptionPane.showMessageDialog(frame, "The watch list is successfully loaded from " + path + ".", 
                    "Watch List Loaded", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            printLog("[ERROR] Failed to load data from " + path);
            JOptionPane.showMessageDialog(frame, "Failed to load the watch list from " + path + ".", 
                    "Load Watch List", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: helper to update the UI list after loading
    private void updateListModelAfterLoad() {
        listModel.clear();
        for (WatchTarget target : watchList.getWatchList()) {
            listModel.addElement(target.getPath());
        }
    }
}
