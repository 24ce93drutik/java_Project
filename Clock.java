import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import javax.swing.*;


public class Clock extends JFrame {

    private JLabel timeLabel, dateLabel;
    private Timer timer;
    private JComboBox<String> timezoneBox;
    private String selectedZone = "Asia/Kolkata"; // default timezone

    public Clock() {
        // Frame setup
        setTitle("Digital Clock");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null); // Center window

        // ========== TIME LABEL ==========
        timeLabel = new JLabel();
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        timeLabel.setFont(new Font("Consolas", Font.BOLD, 60));
        timeLabel.setForeground(Color.CYAN);
        timeLabel.setOpaque(true);
        timeLabel.setBackground(Color.BLACK);

        // ========== DATE LABEL ==========
        dateLabel = new JLabel();
        dateLabel.setHorizontalAlignment(SwingConstants.CENTER);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        dateLabel.setForeground(Color.LIGHT_GRAY);
        dateLabel.setOpaque(true); 
        dateLabel.setBackground(Color.DARK_GRAY);

        // Add labels to frame
        add(timeLabel, BorderLayout.CENTER);
        add(dateLabel, BorderLayout.NORTH);

        // ========== TIMER ==========
        timer = new Timer(1000, e -> updateTime());
        timer.start();

        // ========== CONTROL PANEL ==========
        JPanel controlPanel = new JPanel();

        JButton fontButton = new JButton("Change Font");
        JButton textColorButton = new JButton("Text Color");
        JButton bgColorButton = new JButton("Background Color");

        // Popular time zones
        String[] timezones = {
                "Asia/Kolkata",
                "Asia/Dubai",
                "Europe/London",
                "Europe/Paris",
                "America/New_York",
                "America/Los_Angeles",
                "Australia/Sydney",
                "UTC"
        };

        timezoneBox = new JComboBox<>(timezones);
        timezoneBox.setSelectedItem(selectedZone);

        // Add controls
        controlPanel.add(fontButton);
        controlPanel.add(textColorButton);
        controlPanel.add(bgColorButton);
        controlPanel.add(new JLabel("Time Zone:"));
        controlPanel.add(timezoneBox);

        add(controlPanel, BorderLayout.SOUTH);

        // ========== BUTTON ACTIONS ==========
        fontButton.addActionListener(e -> changeFont());

        textColorButton.addActionListener(e -> 
        {
            Color newColor = JColorChooser.showDialog(this, "Choose Text Color", timeLabel.getForeground());
            if (newColor != null) timeLabel.setForeground(newColor);
        });

        bgColorButton.addActionListener(e -> {
            Color newColor = JColorChooser.showDialog(this, "Choose Background Color", timeLabel.getBackground());
            if (newColor != null) timeLabel.setBackground(newColor);
        });

        timezoneBox.addActionListener(e -> {
            selectedZone = (String) timezoneBox.getSelectedItem();
            updateTime(); // Refresh immediately
        });

        // Initial time and date
        updateTime();
        setVisible(true);
    }

    private void updateTime() {
        TimeZone tz = TimeZone.getTimeZone(selectedZone);
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMMM dd yyyy");
        timeFormat.setTimeZone(tz);
        dateFormat.setTimeZone(tz);

        Date now = new Date();
        timeLabel.setText(timeFormat.format(now));
        dateLabel.setText(dateFormat.format(now) + " (" + selectedZone + ")");
    }

    private void changeFont() {
        String[] fonts = GraphicsEnvironment.getLocalGraphicsEnvironment()
                .getAvailableFontFamilyNames();

        String selectedFont = (String) JOptionPane.showInputDialog(
                this,
                "Choose Font:",
                "Font Selection",
                JOptionPane.PLAIN_MESSAGE,
                null,
                fonts,
                timeLabel.getFont().getFamily()
        );

        if (selectedFont != null) {
            timeLabel.setFont(new Font(selectedFont, Font.BOLD,60));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Clock::new);
    }
}
