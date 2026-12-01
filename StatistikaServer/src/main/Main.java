/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;
import com.formdev.flatlaf.FlatLightLaf;
import form.FrmServer;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) throws Exception {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new FrmServer().setVisible(true));
    }
}
