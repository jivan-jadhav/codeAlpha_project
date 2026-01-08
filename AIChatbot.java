import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class AIChatbot extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private Map<String, String> knowledgeBase;

    public AIChatbot() {
        // 1. Setup the GUI Window
        setTitle("AI Chatbot (Task 3)");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 2. Chat Area (Display)
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(new Color(240, 248, 255)); // Light Alice Blue
        chatArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        // 3. Input Area (Bottom panel)
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JButton sendButton = new JButton("Send");

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        // 4. Initialize "Knowledge Base" (Rule-Based Logic)
        knowledgeBase = new HashMap<>();
        loadKnowledge();

        // 5. Event Listeners (Handle button click and Enter key)
        ActionListener sendAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userText = inputField.getText().trim();
                if (!userText.isEmpty()) {
                    appendMessage("You: " + userText);
                    String botResponse = getResponse(userText);
                    appendMessage("Bot: " + botResponse);
                    inputField.setText("");
                }
            }
        };

        sendButton.addActionListener(sendAction);
        inputField.addActionListener(sendAction); 

        // Initial Greeting
        appendMessage("Bot: Hello! I am your AI assistant. Ask me anything!\n(Try: 'hi', 'time', 'weather', 'java')");
    }

    // Define the Bot's "Brain" here
    private void loadKnowledge() {
        knowledgeBase.put("hi", "Hello there! How can I help you?");
        knowledgeBase.put("hello", "Hi! What's on your mind?");
        knowledgeBase.put("how are you", "I'm just a code, but I'm running bug-free! Thanks for asking.");
        knowledgeBase.put("weather", "I can't check real clouds, but it's always sunny in the Java world!");
        knowledgeBase.put("time", "The current system time is: " + java.time.LocalTime.now().toString().substring(0, 5));
        knowledgeBase.put("java", "Java is a powerful, class-based, object-oriented programming language.");
        knowledgeBase.put("who made you", "I was created by a developer as part of an internship task.");
        knowledgeBase.put("bye", "Goodbye! Have a great day ahead.");
    }

    // Logic to determine response (Simulated NLP)
    private String getResponse(String input) {
        String lowerInput = input.toLowerCase();
        
        // Check if input contains any known keywords
        for (String key : knowledgeBase.keySet()) {
            if (lowerInput.contains(key)) {
                return knowledgeBase.get(key);
            }
        }
        
        // Fallback response for unknown inputs
        return "I'm sorry, I don't understand that yet. Try asking about 'time' or 'Java'.";
    }

    private void appendMessage(String message) {
        chatArea.append(message + "\n\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength()); // Auto-scroll to bottom
    }

    public static void main(String[] args) {
        // Run GUI in the Event Dispatch Thread for thread safety
        SwingUtilities.invokeLater(() -> {
            new AIChatbot().setVisible(true);
        });
    }
}