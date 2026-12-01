/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 *
 * @author User
 */
public class ServerThread extends Thread {
    private ServerSocket serverSocket;
    private final List<ClientHandler> klijenti = new ArrayList<>();
    
    public ServerThread() throws Exception {
        Properties props = new Properties();
        InputStream in = getClass().getResourceAsStream("/config/config.properties");
        props.load(in);
        int port = Integer.parseInt(props.getProperty("port"));
        serverSocket = new ServerSocket(port);
    }

    @Override
    public void run() {
        System.out.println("Cekam klijente");
        try{
            while(!serverSocket.isClosed()) {
                Socket socket = serverSocket.accept();
                System.out.println("Povezan klijent: " + socket.getInetAddress());
                ClientHandler ch = new ClientHandler(socket);
                klijenti.add(ch);
                ch.start();
            }
        } catch (Exception ex) {
            System.out.println("Server je zaustavljen.");
        }
    }
    
    public void zaustavi() throws Exception {
        for (ClientHandler ch : klijenti) {
            ch.zatvori();
        }
        serverSocket.close();   // accept() baca izuzetak i petlja se zavrsava
    }
}
