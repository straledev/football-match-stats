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
public class Tim implements AbstractDomainObject {
    private Long idTim;
    private String naziv;
    private String skraceniNaziv;
    private String drzava;
    private Integer godinaOsnivanja;

    public Tim() {
    }

    public Tim(String naziv, String skraceniNaziv, String drzava, Integer godinaOsnivanja) {
        this.naziv = naziv;
        this.skraceniNaziv = skraceniNaziv;
        this.drzava = drzava;
        this.godinaOsnivanja = godinaOsnivanja;
    }

    public Tim(Long idTim, String naziv, String skraceniNaziv, String drzava, Integer godinaOsnivanja) {
        this.idTim = idTim;
        this.naziv = naziv;
        this.skraceniNaziv = skraceniNaziv;
        this.drzava = drzava;
        this.godinaOsnivanja = godinaOsnivanja;
    }

    public Integer getGodinaOsnivanja() {
        return godinaOsnivanja;
    }

    public void setGodinaOsnivanja(Integer godinaOsnivanja) {
        this.godinaOsnivanja = godinaOsnivanja;
    }

    public Long getIdTim() {
        return idTim;
    }

    public void setIdTim(Long idTim) {
        this.idTim = idTim;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getSkraceniNaziv() {
        return skraceniNaziv;
    }

    public void setSkraceniNaziv(String skraceniNaziv) {
        this.skraceniNaziv = skraceniNaziv;
    }

    public String getDrzava() {
        return drzava;
    }

    public void setDrzava(String drzava) {
        this.drzava = drzava;
    }

    @Override
    public String getTableName() {
        return "Tim";
    }

    @Override
    public String getInsertColumns() {
        return "(naziv, skraceniNaziv, drzava, godinaOsnivanja)";
    }

    @Override
    public String getInsertValues() {
        return "'" + naziv + "', '" + skraceniNaziv + "', '" + drzava + "', " + godinaOsnivanja;
    }

    @Override
    public String getPrimaryKeyCondition() {
       return "idTim = " + idTim;
    }

    @Override
    public String getUpdateValues() {
        return "naziv = '" + naziv
                + "', skraceniNaziv = '" + skraceniNaziv
                + "', drzava = '" + drzava
                + "', godinaOsnivanja = " + godinaOsnivanja;
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> lista = new ArrayList<>();
        
        while(rs.next()) {
           lista.add(new Tim(
                   rs.getLong("idTim"),
                   rs.getString("naziv"),
                   rs.getString("skraceniNaziv"),
                   rs.getString("drzava"),
                   rs.getObject("godinaOsnivanja", Integer.class)
           ));
        }
        return lista;
    }

    @Override
    public void setId(Long id) {
        this.idTim = id;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 73 * hash + Objects.hashCode(this.idTim);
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
        final Tim other = (Tim) obj;
        return Objects.equals(this.idTim, other.idTim);
    }

    @Override
    public String toString() {
        return naziv;
    }
}
