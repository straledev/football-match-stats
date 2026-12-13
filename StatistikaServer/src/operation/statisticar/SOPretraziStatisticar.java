/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operation.statisticar;

import domain.AbstractDomainObject;
import domain.Statisticar;
import domain.StatisticarKvalif;
import java.util.ArrayList;
import java.util.List;
import operation.AbstractSO;

/**
 *
 * @author User
 */
public class SOPretraziStatisticar extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (!(param instanceof Statisticar) || ((Statisticar) param).getIdStatisticar() == null) {
            throw new Exception("Sistem ne može da nađe statističara.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Statisticar kriterijum = (Statisticar) param;

        List<AbstractDomainObject> lista = broker.getByCondition(kriterijum,
                "idStatisticar = " + kriterijum.getIdStatisticar());
        if (lista.isEmpty()) {
            throw new Exception("Sistem ne može da nađe statističara.");
        }
        
        Statisticar s = (Statisticar) lista.get(0);
        
        List<AbstractDomainObject> kv = broker.getByCondition(new StatisticarKvalif(),
                "sk.idStatisticar = " + s.getIdStatisticar());
        List<StatisticarKvalif> kvalifikacije = new ArrayList<>();
        for (AbstractDomainObject o : kv) {
            StatisticarKvalif sk = (StatisticarKvalif) o;
            sk.setStatisticar(s);
            kvalifikacije.add(sk);
        }
        s.setKvalifikacije(kvalifikacije);

        result = s;
    }
    
}
