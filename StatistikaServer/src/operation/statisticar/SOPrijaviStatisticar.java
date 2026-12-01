/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operation.statisticar;
import domain.AbstractDomainObject;
import domain.Statisticar;
import java.util.List;
import operation.AbstractSO;
/**
 *
 * @author User
 */
public class SOPrijaviStatisticar extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        //ako objekat nije statisticar
        if(!(param instanceof Statisticar))  {
            throw new Exception("Sistem ne može da prijavi statističara.");
        }
        Statisticar s = (Statisticar) param;
        //sifra i korisnicko ime
        if (s.getKorisnickoIme() == null || s.getKorisnickoIme().isBlank()|| s.getSifra() == null || s.getSifra().isBlank()) {
            throw new Exception("Korisničko ime i šifra moraju biti uneti.");
        }
        
        
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Statisticar s = (Statisticar) param;
        String uslov = "korisnickoIme = '" + s.getKorisnickoIme()
                + "' AND sifra = '" + s.getSifra() + "'";
        List<AbstractDomainObject> lista = broker.getByCondition(s, uslov);
        if (lista.size() != 1) {
            throw new Exception("Korisničko ime i šifra nisu ispravni.");
        }
        result = lista.get(0);
    }
    
}
