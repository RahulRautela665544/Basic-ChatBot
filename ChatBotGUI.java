import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Timer;
import java.util.TimerTask;

public class ChatBotGUI extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatBotGUI() {
        setTitle("Java ChatBot");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> processInput());
        inputField.addActionListener(e -> processInput());

        appendMessage("Hello! I am your chatbot. How can I assist you today?");
    }

    private void appendMessage(String message) {
        chatArea.append(message + "\n");
    }

    private void processInput() {
        String input = inputField.getText().trim();
        if (input.isEmpty()) return;

        appendMessage("You: " + input);
        inputField.setText("");

        switch (input.toLowerCase()) {
            case "exit":
                appendMessage("Goodbye!");
                System.exit(0);
                break;
            case "greet":
                appendMessage("Bot: Hello! How can I help you today?");
                break;
            case "ip address":
                getIpAddress();
                break;
            case "date time":
                getDateTime();
                break;
            case "set timer":
                String secondsStr = JOptionPane.showInputDialog("Enter timer in seconds:");
                try {
                    int seconds = Integer.parseInt(secondsStr);
                    setTimer(seconds);
                } catch (NumberFormatException e) {
                    appendMessage("Invalid timer input.");
                }
                break;
            case "wiki summary":
                String word = JOptionPane.showInputDialog("Enter word to search on Wikipedia:");
                getWikipediaSummary(word);
                break;
            case "open app":
                String appName = JOptionPane.showInputDialog("Enter application name:");
                openApp(appName);
                break;
            case "call person":
                String person = JOptionPane.showInputDialog("Enter person's name:");
                appendMessage("Calling " + person + "...");
                break;
            default:
                appendMessage("Bot: Sorry, I didn't understand that command.");
        }
    }

    private void getIpAddress() {
        try {
            InetAddress inet = InetAddress.getLocalHost();
            appendMessage("Your IP address: " + inet.getHostAddress());
        } catch (UnknownHostException e) {
            appendMessage("Unable to get IP address.");
        }
    }

    private void getDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); 
        appendMessage("Current date and time: " + now.format(formatter));
    }

    private void setTimer(int seconds) {
        appendMessage("Timer set for " + seconds + " seconds.");
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                appendMessage("Timer finished!");
            }
        }, seconds * 1000L);
    }

    private void openApp(String appName) {
        try {
            switch (appName.toLowerCase()) {
                case "notepad":
                    Runtime.getRuntime().exec("notepad");
                    break;
                case "cmd":
                case "command prompt":
                    Runtime.getRuntime().exec("cmd");
                    break;
                case "chrome":
                    Runtime.getRuntime().exec("start chrome");
                    break;
                case "youtube":
                    openWebsite("https://www.youtube.com");
                    break;
                case "wikipedia":
                    openWebsite("https://www.wikipedia.org");
                    break;
                case "linkedin":
                    openWebsite("https://www.linkedin.com");
                    break;
                default:
                    appendMessage("Application not recognized.");
                    return;
            }
            appendMessage(appName + " opened.");
        } catch (IOException e) {
            appendMessage("Error opening " + appName);
        }
    }

    private void openWebsite(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (IOException | URISyntaxException e) {
            appendMessage("Failed to open " + url);
        }
    }

    private void getWikipediaSummary(String word) {
        new Thread(() -> {
            try {
                String apiUrl = "https://en.wikipedia.org/api/rest_v1/page/summary/" + URLEncoder.encode(word, "UTF-8");
                HttpURLConnection conn = (HttpURLConnection) new URL(apiUrl).openConnection();
                conn.setRequestMethod("GET");
                conn.setRequestProperty("User-Agent", "Mozilla/5.0");

                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                String summary = extractSummary(response.toString());
                if (summary != null) {
                    String[] words = summary.split("\\s+");
                    StringBuilder shortSummary = new StringBuilder();
                    for (int i = 0; i < Math.min(50, words.length); i++) {
                        shortSummary.append(words[i]).append(" ");
                    }
                    appendMessage("Wiki Summary: " + shortSummary.toString().trim());
                } else {
                    appendMessage("No summary found for " + word);
                }
            } catch (Exception e) {
                appendMessage("Error fetching summary.");
            }
        }).start();
    }

    private String extractSummary(String jsonResponse) {
        String marker = "\"extract\":\"";
        int startIndex = jsonResponse.indexOf(marker);
        if (startIndex == -1) return null;
        startIndex += marker.length();
        int endIndex = jsonResponse.indexOf("\"", startIndex);
        if (endIndex == -1) return null;
        return jsonResponse.substring(startIndex, endIndex).replace("\\n", " ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatBotGUI bot = new ChatBotGUI();
            bot.setVisible(true);
        });
    }
}
r