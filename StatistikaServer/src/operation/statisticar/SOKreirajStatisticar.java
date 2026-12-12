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
public class SOKreirajStatisticar extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (!(param instanceof Statisticar)) {
            throw new Exception("Sistem ne može da kreira statističara.");
        }
        Statisticar s = (Statisticar) param;
        
        if (prazno(s.getIme()) || prazno(s.getPrezime()) || prazno(s.getKorisnickoIme())
                || prazno(s.getSifra()) || prazno(s.getEmail())) {
            throw new Exception("Sva polja moraju biti popunjena.");
        }
        if (!s.getEmail().contains("@")) {
            throw new Exception("Email nije u ispravnom formatu.");
        }

        //provera da li postoji vec
        List<AbstractDomainObject> postojeci = broker.getByCondition(s,
                "korisnickoIme = '" + s.getKorisnickoIme() + "'");
        if (!postojeci.isEmpty()) {
            throw new Exception("Statističar sa korisničkim imenom "
                    + s.getKorisnickoIme() + " već postoji.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Statisticar s = (Statisticar) param;
        broker.insert(s);
        result = s;
    }
    
    private boolean prazno(String tekst) {
        return tekst == null || tekst.isBlank();
    }
    
}
