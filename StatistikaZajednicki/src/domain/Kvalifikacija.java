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
public class Kvalifikacija implements AbstractDomainObject {
    private Long idKvalifikacija;
    private String naziv;
    private String nivo;
    private String opis;

    public Kvalifikacija() {
    }

    public Kvalifikacija(String naziv, String nivo, String opis) {
        this.naziv = naziv;
        this.nivo = nivo;
        this.opis = opis;
    }

    public Kvalifikacija(Long idKvalifikacija, String naziv, String nivo, String opis) {
        this.idKvalifikacija = idKvalifikacija;
        this.naziv = naziv;
        this.nivo = nivo;
        this.opis = opis;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public Long getIdKvalifikacija() {
        return idKvalifikacija;
    }

    public void setIdKvalifikacija(Long idKvalifikacija) {
        this.idKvalifikacija = idKvalifikacija;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getNivo() {
        return nivo;
    }

    public void setNivo(String nivo) {
        this.nivo = nivo;
    }

    @Override
    public String toString() {
        return naziv;
    }

    @Override
    public String getTableName() {
        return "Kvalifikacija";
    }

    @Override
    public String getInsertColumns() {
        return "(naziv, nivo, opis)";
    }

    @Override
    public String getInsertValues() {
        return "'" + naziv + "', '" + nivo + "', '" + (opis == null || opis.isBlank() ? "NULL" : "'" + opis + "'");
    }

    @Override
    public String getPrimaryKeyCondition() {
        return "idKvalifikacija = " + idKvalifikacija;
    }

    @Override
    public String getUpdateValues() {
        return "naziv = '" + naziv
                + "', nivo = '" + nivo
                + "', opis = '" + (opis == null || opis.isBlank() ? "NULL" : "'" + opis + "'");
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> lista = new ArrayList<>();
        while(rs.next()) {
            lista.add(new Kvalifikacija(
                    rs.getLong("idKvalifikacija"),
                    rs.getString("naziv"),
                    rs.getString("nivo"),
                    rs.getString("opis")
            ));
        }
        return lista;
    }

    @Override
    public void setId(Long id) {
        this.idKvalifikacija = id;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 41 * hash + Objects.hashCode(this.idKvalifikacija);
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
        final Kvalifikacija other = (Kvalifikacija) obj;
        return Objects.equals(this.idKvalifikacija, other.idKvalifikacija);
    }
    
    
}
