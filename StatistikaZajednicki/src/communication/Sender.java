/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author User
 */
public class Sender {
    //Salje objekat kroz soket, receiver ga prima. Obe klase imaju Socket u konstruktoru.
    
    private final ObjectOutputStream out;
    
    public Sender(Socket socket) throws IOException {
        out = new ObjectOutputStream(socket.getOutputStream());
        out.flush(); //odmah salje sve sto ceka u baferu, umesto da se ceka da se bafer napuni
    }
    
    public void send(Object obj) throws IOException {
        out.writeObject(obj);
        out.flush();
        out.reset();
    }
}
