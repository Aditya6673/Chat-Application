package com.aditya.chatapp.Client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.function.Consumer;

public class ChatClient {
    private final BufferedReader in;
    private final PrintWriter out;
    private final Consumer<String> onMessageReceived;
    public ChatClient(String serverAddress, int serverPort, Consumer<String> onMessageReceived) throws IOException {
        Socket socket = new Socket(serverAddress, serverPort);
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.out = new PrintWriter(socket.getOutputStream(), true);
        this.onMessageReceived = onMessageReceived;
    }
    public void sendMessage(String message) {
        out.println(message);
    }
    public void startClient() {
        new Thread(() -> {
            try {
                String line;
                while((line=in.readLine())!=null){
                    onMessageReceived.accept(line);
                }
            } catch (IOException e) {
                System.out.println("Client Disconnected");
            }
        }).start();
    }
}
