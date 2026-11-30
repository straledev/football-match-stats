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
public class Delegat implements AbstractDomainObject {
    private Long idDelegat;
    private String ime;
    private String prezime;
    private String brojLicence;
    private String telefon;
    private Mesto idMesto;

    public Delegat() {
    }

    public Delegat(String ime, String prezime, String brojLicence, String telefon, Mesto idMesto) {
        this.ime = ime;
        this.prezime = prezime;
        this.brojLicence = brojLicence;
        this.telefon = telefon;
        this.idMesto = idMesto;
    }

    public Delegat(String ime, String prezime, String brojLicence, String telefon) {
        this.ime = ime;
        this.prezime = prezime;
        this.brojLicence = brojLicence;
        this.telefon = telefon;
    }

    public Delegat(Long idDelegat, String ime, String prezime, String brojLicence, String telefon, Mesto idMesto) {
        this.idDelegat = idDelegat;
        this.ime = ime;
        this.prezime = prezime;
        this.brojLicence = brojLicence;
        this.telefon = telefon;
        this.idMesto = idMesto;
    }

    public Mesto getIdMesto() {
        return idMesto;
    }

    public void setIdMesto(Mesto idMesto) {
        this.idMesto = idMesto;
    }

    public Long getIdDelegat() {
        return idDelegat;
    }

    public void setIdDelegat(Long idDelegat) {
        this.idDelegat = idDelegat;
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

    public String getBrojLicence() {
        return brojLicence;
    }

    public void setBrojLicence(String brojLicence) {
        this.brojLicence = brojLicence;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 47 * hash + Objects.hashCode(this.idDelegat);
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
        final Delegat other = (Delegat) obj;
        return Objects.equals(this.idDelegat, other.idDelegat);
    }

    @Override
        public String getTableName() {
            return "Delegat";
        }

        @Override
        public String getSelectQuery() {
            return "SELECT * FROM Delegat d JOIN Mesto m ON d.idMesto = m.idMesto";
        }

        @Override
        public String getInsertColumns() {
            return "(ime, prezime, brojLicence, telefon, idMesto)";
        }

        @Override
        public String getInsertValues() {
            return "'" + ime + "', '" + prezime + "', '" + brojLicence + "', '"
                    + telefon + "', " + idMesto.getIdMesto();
        }

        @Override
        public String getPrimaryKeyCondition() {
            return "idDelegat = " + idDelegat;
        }

        @Override
        public String getUpdateValues() {
            return "ime = '" + ime
                    + "', prezime = '" + prezime
                    + "', brojLicence = '" + brojLicence
                    + "', telefon = '" + telefon
                    + "', idMesto = " + idMesto.getIdMesto();
        }

        @Override
        public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
            List<AbstractDomainObject> lista = new ArrayList<>();
            while (rs.next()) {
                Mesto m = new Mesto(
                        rs.getLong("idMesto"),
                        rs.getString("naziv"),
                        rs.getString("postanskiBroj"),
                        rs.getString("drzava")
                );
                lista.add(new Delegat(
                        rs.getLong("idDelegat"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("brojLicence"),
                        rs.getString("telefon"),
                        m
                ));
            }
            return lista;
        }

        @Override
        public void setId(Long id) {
            this.idDelegat = id;
        }

    
    
}
