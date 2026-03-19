package ui;

import java.awt.*;
import java.io.*;
import javax.swing.*;
import java.util.List;

import model.WatchList;
import model.WatchTarget;
import persistence.WatchListReader;
import persistence.WatchListWriter;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

/**
 * The Graphical User Interface for the File Tamper Detector application.
 */
@ExcludeFromJacocoGeneratedReport
public class FileTamperDetectorGUI extends JFrame {
    private WatchList watchList;
    private DefaultListModel<String> listModel;
    private JList<String> targetList;
    private JTextArea logArea;

    // EFFECTS: initializes the GUI, shows splash screen, and sets up main window
    public FileTamperDetectorGUI() {
        super("File Tamper Detector - Developed by HarkerX");
        watchList = new WatchList();
        
        showSplashScreen();
        
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(1536, 864);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setIconImage(new ImageIcon("./assets/ui_icon.png").getImage());

        initMenu();
        initCenterPanel();
        initBottomPanel();
        initRightPanel();
        initWindowListener();

        setVisible(true);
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
        Integer t = 2;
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
        saveItem.addActionListener(e -> saveWatchList());

        fileMenu.add(loadItem);
        fileMenu.add(saveItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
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
        
        add(centerPanel, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: sets up the bottom text area for console-like logs
    private void initBottomPanel() {
        logArea = new JTextArea(11, 45);
        logArea.setEditable(false);
        JScrollPane logScroller = new JScrollPane(logArea);
        logScroller.setBorder(BorderFactory.createTitledBorder("Activity Logs"));
        add(logScroller, BorderLayout.SOUTH);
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
        btnRemove.addActionListener(e -> removeTarget());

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
        add(buttonPanel, BorderLayout.EAST);
    }

    // EFFECTS: sets up the window closing event to prompt for save
    private void initWindowListener() {
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                int option = JOptionPane.showConfirmDialog(FileTamperDetectorGUI.this, 
                        "Would you like to save your watch list before quitting?", 
                        "Quit", JOptionPane.YES_NO_CANCEL_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    saveWatchList();
                    System.exit(0);
                } else if (option == JOptionPane.NO_OPTION) {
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

    // MODIFIES: this
    // EFFECTS: toggles selection of all items in the list
    private void toggleSelectAll() {
        
    }

    // MODIFIES: this
    // EFFECTS: opens file browser, adds selected file/folder to model and GUI list
    private void addTarget() {
        
    }

    // MODIFIES: this
    // EFFECTS: removes selected targets from the model and GUI list
    private void removeTarget() {
        
    }

    // EFFECTS: takes a new snapshot for selected targets to reset their baseline
    private void verifySelectedTargets() {
        
    }

    // MODIFIES: this
    // EFFECTS: helper to find target by path and take a new snapshot
    private void resetBaselineForPath(String path) {
        
    }

    // MODIFIES: this
    // EFFECTS: takes a baseline snapshot for selected targets, or all if none selected
    private void takeSnapshot() {
        
    }

    // EFFECTS: checks integrity against snapshots and displays a summary pop-up
    private void checkIntegrity() {
        
    }

    // MODIFIES: stats
    // EFFECTS: helper method to process a single target and update statistics
    private void processIntegrityTarget(WatchTarget target, int[] stats) {
        
    }

    // EFFECTS: displays a summary pop-up after integrity check
    private void showIntegritySummary(int[] stats) {
        
    }

    // EFFECTS: saves current watch list to JSON by opening file browser to choose save location
    private void saveWatchList() {
        
    }

    // EFFECTS: helper method that executes the actual file saving logic
    private void executeSave(String path) {
        
    }

    // MODIFIES: this
    // EFFECTS: opens file browser to choose load location, then loads watch list from JSON and updates the GUI list
    private void loadWatchList() {
        
    }

    // MODIFIES: this
    // EFFECTS: helper to update the UI list after loading
    private void updateListModelAfterLoad() {
        
    }
}