/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author User
 */
public class Mesto implements AbstractDomainObject {
    
    
    private Long idMesto;
    private String naziv;
    private String postanskiBroj;
    private String drzava;

    public Mesto() {
    }

    public Mesto(String naziv, String postanskiBroj, String drzava) {
        this.naziv = naziv;
        this.postanskiBroj = postanskiBroj;
        this.drzava = drzava;
    }

    public Mesto(Long idMesto, String naziv, String postanskiBroj, String drzava) {
        this.idMesto = idMesto;
        this.naziv = naziv;
        this.postanskiBroj = postanskiBroj;
        this.drzava = drzava;
    }

    public String getDrzava() {
        return drzava;
    }

    public void setDrzava(String drzava) {
        this.drzava = drzava;
    }

    public Long getIdMesto() {
        return idMesto;
    }

    public void setIdMesto(Long idMesto) {
        this.idMesto = idMesto;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getPostanskiBroj() {
        return postanskiBroj;
    }

    public void setPostanskiBroj(String postanskiBroj) {
        this.postanskiBroj = postanskiBroj;
    }

    @Override
    public String toString() {
        return naziv;
    }

    @Override
    public String getTableName() {
        return "Mesto";
    }

    @Override
    public String getInsertColumns() {
        return "(naziv, postanskiBroj, drzava)";
    }

    @Override
    public String getInsertValues() {
        return "'" + naziv + "', '" + postanskiBroj + "', '" + drzava + "'";
    }

    @Override
    public String getPrimaryKeyCondition() {
        return "idMesto = " + idMesto;
    }

    @Override
    public String getUpdateValues() {
        return "naziv = '" + naziv + "', postanskiBroj = '" + postanskiBroj + "', drzava = '" + drzava + "'";
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
       List<AbstractDomainObject> lista = new ArrayList<>();
       while(rs.next()) {
           lista.add(new Mesto(
                   rs.getLong("idMesto"),
                   rs.getString("naziv"),
                   rs.getString("postanskiBroj"),
                   rs.getString("drzava")
           ));
       }
       return lista;
    }

    @Override
    public void setId(Long id) {
        this.idMesto = id;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.idMesto);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Mesto other = (Mesto) obj;
        return Objects.equals(this.idMesto, other.idMesto);
    }
    
    
}
