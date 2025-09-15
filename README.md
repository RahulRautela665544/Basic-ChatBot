# Java ChatBot GUI

## 🌟 Project Overview
**Java ChatBot GUI** is a simple desktop chatbot application built using **Java Swing**. The chatbot can respond to predefined commands, fetch your IP address, show the current date and time, open applications or websites, set timers, and even provide summaries from Wikipedia.  

This project demonstrates GUI programming in Java, event handling, and integrating web APIs.

---

## 🛠 Features
- **Interactive Chat Interface**: Type commands and get responses in a text area.
- **Command Handling**:
  - `exit` → Close the application.
  - `greet` → Receive a greeting from the bot.
  - `ip address` → Displays your local machine’s IP address.
  - `date time` → Displays the current date and time.
  - `set timer` → Set a timer in seconds and get notified when it finishes.
  - `wiki summary` → Fetch a summary of any topic from Wikipedia.
  - `open app` → Open applications like Notepad, Chrome, or websites like YouTube, Wikipedia, LinkedIn.
  - `call person` → Simulate calling a person (for demo purposes).
- **GUI Built with Java Swing**:
  - JTextArea for chat display.
  - JTextField for user input.
  - JButton to send commands.
- **Multithreading**:
  - Wikipedia API requests run in a separate thread to avoid freezing the GUI.

---

## 💻 Technologies Used
- Java 8+
- Java Swing
- `java.net` package for network operations
- Wikipedia REST API for fetching summaries
- `java.awt.Desktop` for opening websites

---

## ⚡ How to Run
1. **Clone the repository**:  
   ```bash
   git clone https://github.com/<your-username>/Basic-ChatBot.git
Navigate to the project folder:

bash
Copy code
cd Basic-ChatBot
Compile the Java file:

bash
Copy code
javac ChatBotGUI.java
Run the application:

bash
Copy code
java ChatBotGUI
📝 Usage
Type a command in the input field at the bottom of the window.

Press Enter or click the Send button.

Interact with the chatbot using the available commands.

🚀 Future Improvements
Add more intelligent responses using AI/ML.

Add voice recognition for speech commands.

Improve Wikipedia summary parsing for better readability.

Add a more interactive and modern GUI design.

