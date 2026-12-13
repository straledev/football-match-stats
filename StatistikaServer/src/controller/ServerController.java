/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domain.Statisticar;
import operation.statisticar.SOKreirajStatisticar;
import operation.statisticar.SOObrisiStatisticar;
import operation.statisticar.SOPretraziStatisticar;
import operation.statisticar.SOPrijaviStatisticar;
/**
 *
 * @author User
 */
public class ServerController {
    private static ServerController instance;

    public ServerController() {
    }
    
    public static ServerController getInstance() {
        if(instance == null) {
            instance = new ServerController();
        }
        return instance;
    }
    
    public Statisticar prijavi(Statisticar statisticar) throws Exception {
        SOPrijaviStatisticar so = new SOPrijaviStatisticar();
        so.execute(statisticar);
        return (Statisticar) so.getResult();
    }
    
    public Statisticar kreirajStatisticar(Statisticar statisticar) throws Exception {
        SOKreirajStatisticar so = new SOKreirajStatisticar();
        so.execute(statisticar);
        return (Statisticar) so.getResult();
    }
    
    public void obrisiStatisticar(Statisticar statisticar) throws Exception {
        new SOObrisiStatisticar().execute(statisticar);
    }
    
    public Statisticar pretraziStatisticar(Statisticar s) throws Exception {
        SOPretraziStatisticar so = new SOPretraziStatisticar();
        so.execute(s);
        return (Statisticar) so.getResult();
    }
}
