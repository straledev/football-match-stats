/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import communication.Communication;
import communication.Operation;
import communication.Request;
import communication.Response;
import communication.ResponseStatus;
import domain.Statisticar;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) throws Exception {
        Statisticar s = new Statisticar();
        s.setKorisnickoIme("pnikolic");
        s.setSifra("pera123");

        Request req = new Request(Operation.PRIJAVI_STATISTICAR, s);
        Response res = Communication.getInstance().send(req);

        if (res.getStatus() == ResponseStatus.SUCCESS) {
            System.out.println("Prijavljen: " + res.getResult());
        } else {
            System.out.println("Greska: " + res.getException().getMessage());
        }
    }
}
