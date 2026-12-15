package week12;
import javax.swing.*;
import java.awt.*;

public class Stopwatch extends JFrame{
    private int elapsedSecs = 0;
    private int recordCount = 0;
    private Timer timer;
    
    private JLabel timeLabel;
    private JTextArea area;
    private JButton startBtn;
    private JButton stopBtn;
    private JButton recordBtn;
    private JButton restartBtn;

    public Stopwatch() {
        setTitle("Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(15,15,5,15));
        
        JLabel titleLabel = new JLabel("Elapsed Time", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        timeLabel = new JLabel("00.00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Monospaced", Font.BOLD, 48));
        
        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(timeLabel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        
        JLabel recordedTitle = new JLabel("Recorded times");
        recordedTitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(area);
        
        centerPanel.add(recordedTitle, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));

        startBtn = new JButton("Start");
        stopBtn = new JButton("Stop");
        recordBtn = new JButton("Record");
        restartBtn = new JButton("Restart");

        buttonPanel.add(startBtn);
        buttonPanel.add(stopBtn);
        buttonPanel.add(recordBtn);
        buttonPanel.add(restartBtn);
        add(buttonPanel, BorderLayout.SOUTH);
        
        timer = new Timer(1000,(e) -> {
            elapsedSecs++;
            updateTimeLabel();
        });
        
        startBtn.addActionListener((e) -> {
            if(!timer.isRunning()) timer.start();
        });
        
        stopBtn.addActionListener((e) -> {
            if(timer.isRunning()) timer.stop();
        });
        
        recordBtn.addActionListener((e) -> {
            recordCount++;
            String entry = recordCount + " " + timeLabel.getText() + "\n";
            area.append(entry);
        });
        
        restartBtn.addActionListener((e) -> {
            elapsedSecs = 0;
            recordCount = 0;
            updateTimeLabel();
            area.setText("");
            timer.restart();
        });
    }
    
    private void updateTimeLabel() {
        int mins = elapsedSecs / 60;
        int secs = elapsedSecs % 60;
        timeLabel.setText(String.format("%02d:%02d", mins, secs));
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Stopwatch().setVisible(true);
        });
    }

    
}
