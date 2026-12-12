/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operation.statisticar;

import domain.AbstractDomainObject;
import domain.Statisticar;
import domain.Zapisnik;
import java.util.List;
import operation.AbstractSO;

/**
 *
 * @author User
 */
public class SOObrisiStatisticar extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (!(param instanceof Statisticar) || ((Statisticar) param).getIdStatisticar() == null) {
            throw new Exception("Sistem ne može da obriše statističara.");
        }
        Statisticar s = (Statisticar) param;
        
        List<AbstractDomainObject> postoji = broker.getByCondition(s,
                "idStatisticar = " + s.getIdStatisticar());
        if (postoji.isEmpty()) {
            throw new Exception("Statističar ne postoji u sistemu.");
        }
        
        List<AbstractDomainObject> zapisnici = broker.getByCondition(new Zapisnik(),
                "z.idStatisticar = " + s.getIdStatisticar());
        if (!zapisnici.isEmpty()) {
            throw new Exception("Sistem ne može da obriše statističara jer je sastavio "
                    + zapisnici.size() + " zapisnik(a).");
        }

    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Statisticar s = (Statisticar) param;
        broker.delete(s);
        result = s;
    }
    
}
