package com.aditya.chatapp.Server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final List<ClientHandler> clients;
    private final PrintWriter out;
    private final BufferedReader in;
    public ClientHandler(Socket socket, List<ClientHandler> clients) throws  IOException {
        this.clients = clients;
        this.clientSocket = socket;
        this.out = new PrintWriter(clientSocket.getOutputStream(), true);
        this.in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
    }
    @Override
    public void run() {
        try{
            String input;
            while ((input = in.readLine())!=null){
                for(ClientHandler client: clients){
                    client.out.println(input);
                }
            }
        } catch (IOException e){
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            try{
                in.close();
                out.close();
                clientSocket.close();
            } catch (IOException e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }
}
public class ChatServer {
    private static final List<ClientHandler> clients = new ArrayList<>();
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)){
            System.out.println("Server Started");
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client Connected: " + clientSocket);
                ClientHandler clientThread = new ClientHandler(clientSocket, clients);
                clients.add(clientThread);
                new Thread(clientThread).start();
            }
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
