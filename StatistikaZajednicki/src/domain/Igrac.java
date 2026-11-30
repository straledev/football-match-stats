/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author User
 */
public class Igrac implements AbstractDomainObject {
    private Long idIgrac;
    private String ime;
    private String prezime;
    private LocalDate datumRodjenja;
    private String nacionalnost;
    private Pozicija pozicija;

    public Igrac() {
    }

    public Igrac(String ime, String prezime, LocalDate datumRodjenja, String nacionalnost, Pozicija pozicija) {
        this.ime = ime;
        this.prezime = prezime;
        this.datumRodjenja = datumRodjenja;
        this.nacionalnost = nacionalnost;
        this.pozicija = pozicija;
    }

    public Igrac(Long idIgrac, String ime, String prezime, LocalDate datumRodjenja, String nacionalnost, Pozicija pozicija) {
        this.idIgrac = idIgrac;
        this.ime = ime;
        this.prezime = prezime;
        this.datumRodjenja = datumRodjenja;
        this.nacionalnost = nacionalnost;
        this.pozicija = pozicija;
    }

    public Pozicija getPozicija() {
        return pozicija;
    }

    public void setPozicija(Pozicija pozicija) {
        this.pozicija = pozicija;
    }

    public Long getIdIgrac() {
        return idIgrac;
    }

    public void setIdIgrac(Long idIgrac) {
        this.idIgrac = idIgrac;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public LocalDate getDatumRodjenja() {
        return datumRodjenja;
    }

    public void setDatumRodjenja(LocalDate datumRodjenja) {
        this.datumRodjenja = datumRodjenja;
    }

    public String getNacionalnost() {
        return nacionalnost;
    }

    public void setNacionalnost(String nacionalnost) {
        this.nacionalnost = nacionalnost;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public String getTableName() {
        return "Igrac";
    }

    @Override
    public String getInsertColumns() {
        return "(ime, prezime, datumRodjenja, nacionalnost, pozicija)";
    }

    @Override
    public String getInsertValues() {
        return "'" + ime + "', '" + prezime + "', '" + datumRodjenja + "', '" + nacionalnost + "', '" + pozicija.name() + "'";
    }

    @Override
    public String getPrimaryKeyCondition() {
        return "idIgrac = " + idIgrac;
    }

    @Override
    public String getUpdateValues() {
        return "ime = '" + ime + "', prezime = '" + prezime + "', datumRodjenja = '" + datumRodjenja + "', nacionalnost = '" + nacionalnost + ", pozicija = '" + pozicija.name() + "'"; 
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> lista = new ArrayList<>();
        java.sql.Date d = rs.getDate("datumRodjenja");
        LocalDate datum = (d == null) ? null : d.toLocalDate();
        while(rs.next()) {
            lista.add(new Igrac(
                    rs.getLong("idIgrac"),
                    rs.getString("ime"),
                    rs.getString("prezime"),
                    datum,
                    rs.getString("nacionalnost"),
                    Pozicija.valueOf(rs.getString("pozicija"))
            ));
        }
        return lista;
    }

    @Override
    public void setId(Long id) {
        this.idIgrac = id;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 17 * hash + Objects.hashCode(this.idIgrac);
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
        final Igrac other = (Igrac) obj;
        return Objects.equals(this.idIgrac, other.idIgrac);
    }
    
    
}
