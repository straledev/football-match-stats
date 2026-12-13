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
public class Statisticar implements AbstractDomainObject {
    private Long idStatisticar;
    private String ime;
    private String prezime;
    private String korisnickoIme;
    private String sifra;
    private String email;
    private List<StatisticarKvalif> kvalifikacije = new ArrayList<>();

    public Statisticar() {
    }

    public Statisticar(String ime, String prezime, String korisnickoIme, String sifra, String email) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
        this.email = email;
    }

    public Statisticar(Long idStatisticar, String ime, String prezime, String korisnickoIme, String sifra, String email) {
        this.idStatisticar = idStatisticar;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.sifra = sifra;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getIdStatisticar() {
        return idStatisticar;
    }

    public void setIdStatisticar(Long idStatisticar) {
        this.idStatisticar = idStatisticar;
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

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }
    
    public List<StatisticarKvalif> getKvalifikacije() {
        return kvalifikacije;
    }

    public void setKvalifikacije(List<StatisticarKvalif> kvalifikacije) {
        this.kvalifikacije = kvalifikacije;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 47 * hash + Objects.hashCode(this.idStatisticar);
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
        final Statisticar other = (Statisticar) obj;
        return Objects.equals(this.idStatisticar, other.idStatisticar);
    }

    @Override
    public String getTableName() {
        return "Statisticar";
    }

    @Override
    public String getInsertColumns() {
        return "(ime, prezime, korisnickoIme, sifra, email)";
    }

    @Override
    public String getInsertValues() {
        return "'" + ime + "', '" + prezime + "', '" + korisnickoIme + "', '"
                + sifra + "', '" + email + "'";
    }

    @Override
    public String getPrimaryKeyCondition() {
        return "idStatisticar = " + idStatisticar;
    }

    @Override
    public String getUpdateValues() {
            return "ime = '" + ime
                    + "', prezime = '" + prezime
                    + "', korisnickoIme = '" + korisnickoIme
                    + "', sifra = '" + sifra
                    + "', email = '" + email + "'";
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(new Statisticar(
                    rs.getLong("idStatisticar"),
                    rs.getString("ime"),
                    rs.getString("prezime"),
                    rs.getString("korisnickoIme"),
                    rs.getString("sifra"),
                    rs.getString("email")
            ));
        }
        return lista;
    }

    @Override
    public void setId(Long id) {
        this.idStatisticar = id;
    }
    
    
}
