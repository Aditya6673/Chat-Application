# 💬 Chat Application

A multi-client Java chat application built with socket programming and Swing GUI. This application allows multiple clients to connect to a central server and exchange messages in real-time.

## ✨ Features

- 👥 **Multi-client Support**: Multiple clients can connect to the server simultaneously
- ⚡ **Real-time Messaging**: Messages are broadcast to all connected clients instantly
- 🖥️ **Graphical User Interface**: User-friendly GUI built with Java Swing
- 🕐 **Timestamp Support**: Each message includes a timestamp (HH:mm:ss format)
- 👤 **User Identification**: Users can set their name when connecting
- 🔌 **Connection Status**: Visual feedback when users join and leave the chat
- 🎨 **Clean UI**: Modern interface with customizable colors and fonts

## 📁 Project Structure

```
ChatApp/
├── src/com/aditya/chatapp/
│   ├── Server/
│   │   └── ChatServer.java          # 🖥️ Server implementation
│   ├── Client/
│   │   └── ChatClient.java          # 📱 Client-side logic
│   └── gui/
│       └── ChatClientGUI.java       # 🎨 GUI implementation
├── ChatApp.iml                       # IntelliJ IDEA project file
└── README.md                         # This file
```

## 🏗️ Architecture

### 🖥️ ChatServer.java
- 🔗 **Main Server**: Listens on port 5000 for incoming connections
- 🧵 **ClientHandler**: Thread-safe handler for managing individual client connections
- 📢 **Broadcast Mechanism**: Forwards messages from any client to all connected clients

### 📱 ChatClient.java
- 🔌 **Connection Management**: Establishes connection to the server
- 📤 **Message Sending**: Sends messages to the server
- 📥 **Message Receiving**: Listens for incoming messages in a separate thread
- 🔄 **Callback System**: Uses Consumer interface for message reception

### 🎨 ChatClientGUI.java
- 🖼️ **Swing Interface**: Provides the user interface for the chat application
- 📋 **Message Area**: Displays all chat messages in a scrollable text area
- ⌨️ **Input Field**: Text field for typing messages
- 🚪 **Exit Button**: Graceful disconnection from the chat
- 📝 **User Setup**: Dialog for entering username at startup

## ⚙️ System Requirements

- ☕ **Java Version**: Java 8 or higher
- 🖥️ **Platform**: Windows, macOS, or Linux
- 💾 **Memory**: Minimal resource requirements
- 🌐 **Network**: Local network or internet connectivity

## 🚀 How to Run

### 1️⃣ Compile the Project
```bash
javac -d bin src/com/aditya/chatapp/Server/ChatServer.java
javac -d bin src/com/aditya/chatapp/Client/ChatClient.java
javac -d bin src/com/aditya/chatapp/gui/ChatClientGUI.java
```

### 2️⃣ Start the Server
```bash
java -cp bin com.aditya.chatapp.Server.ChatServer
```
You should see: `Server Started`

### 3️⃣ Run Client Applications
In separate terminal windows, run:
```bash
java -cp bin com.aditya.chatapp.gui.ChatClientGUI
```

When prompted, enter your username and click OK.

## 💡 Usage

1. 🔗 **Connect**: Launch the application and enter your name in the dialog
2. 📝 **Send Messages**: Type your message in the text field at the bottom and press Enter
3. 👀 **View Messages**: All messages from all users appear in the message area with timestamps
4. 🚪 **Exit**: Click the "Exit" button to disconnect gracefully

## 🔧 Technical Details

### 📡 Communication Protocol
- 🔗 **Transport**: TCP/IP sockets
- 🚪 **Port**: 5000 (configurable in ChatClient.java)
- 📨 **Message Format**: `[HH:mm:ss] username: message text`
- 📢 **Broadcasting**: Server relays all messages to connected clients

### 🧵 Threading
- 🖥️ **Server**: Main thread accepts connections; separate thread handles each client
- 📱 **Client**: Main thread for GUI; separate thread listens for incoming messages
- 🎨 **GUI Updates**: SwingUtilities.invokeLater() ensures thread-safe GUI updates

### 🛡️ Error Handling
- ❌ Connection failures display error dialogs
- ✅ Graceful client disconnection
- 🔄 Server continues operating if a client disconnects
- 📋 Exception logging to console

## ⚡ Configuration

### 🚪 Server Port
To change the server port, modify line in `ChatServer.java`:
```java
ServerSocket serverSocket = new ServerSocket(5000)  // Change 5000 to desired port
```

### 🌐 Server Address
To change the server address in `ChatClientGUI.java`:
```java
this.client = new ChatClient("127.0.0.1", 5000, this::onMessageReceived);
// Change "127.0.0.1" to your server IP address
```

### 🎨 UI Customization
Colors and fonts can be modified in `ChatClientGUI.java`:
```java
Color backgroundColor = new Color(240, 240, 240);
Color buttonColor = new Color(75, 75, 75);
Font textFont = new Font("Arial", Font.PLAIN, 14);
```

## ⚠️ Limitations

- 📭 Messages are not persisted (history lost when server restarts)
- 🔓 No user authentication or encryption
- 🔌 No direct peer-to-peer messaging
- 📁 No file transfer capability
- 🖥️ Server runs on a single machine (not distributed)

## 🎯 Future Enhancements

- 🔐 User authentication and login system
- 🔒 Message encryption (SSL/TLS)
- 💾 Message history/database storage
- 👥 User list display
- 🤝 Private messaging between users
- 📁 File transfer capability
- 🏠 Multiple chat rooms
- 🔔 Desktop notifications

## 👤 Author

Created by Aditya

## 📜 License

This project is provided as-is for educational purposes.

## 🐛 Troubleshooting

### ❌ Cannot Connect to Server
- 🔍 Ensure the server is running on the specified port
- 🔥 Check if the port (5000) is not blocked by firewall
- ✓ Verify the server address is correct (127.0.0.1 for local)

### 💭 Messages Not Appearing
- 🔗 Check that all clients are properly connected
- 📱 Ensure the server console shows "Client Connected"
- 🌐 Verify network connectivity

### 🛑 Server Won't Start
- 🚪 Check if port 5000 is already in use
- 👑 Run with administrator privileges if needed
- ☕ Check Java installation
