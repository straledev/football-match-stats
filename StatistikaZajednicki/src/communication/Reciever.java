/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;

/**
 *
 * @author User
 */
public class Reciever {
    private final ObjectInputStream in;

    public Reciever(Socket socket) throws IOException {
        in = new ObjectInputStream(socket.getInputStream());
    }
    
    public Object receive() throws IOException, ClassNotFoundException {
        return in.readObject();
    }
}
