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
        
    }

    // MODIFIES: this
    // EFFECTS: sets up the central list panel to display watch targets and selection button
    private void initCenterPanel() {
        
    }

    // MODIFIES: this
    // EFFECTS: sets up the bottom text area for console-like logs
    private void initBottomPanel() {
        
    }

    // MODIFIES: this
    // EFFECTS: sets up the right panel with control buttons
    private void initRightPanel() {
        
    }

    // EFFECTS: sets up the window closing event to prompt for save
    private void initWindowListener() {
        
    }
}