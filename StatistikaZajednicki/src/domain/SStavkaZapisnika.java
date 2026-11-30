package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SStavkaZapisnika implements AbstractDomainObject {

    private StavkaZapisnika stavka;
    private Integer rbSStavka;
    private Integer brojDresa;
    private Boolean startnaPostava = false;
    private Integer minutiIgre = 0;
    private Integer golovi = 0;
    private Integer asistencije = 0;
    private Integer udarci = 0;
    private Integer udarciUOkvir = 0;
    private Integer zutiKartoni = 0;
    private Boolean crveniKarton = false;
    private Igrac igrac;

    public SStavkaZapisnika() {
    }

    public SStavkaZapisnika(StavkaZapisnika stavka, Integer rbSStavka, Integer brojDresa,
            Boolean startnaPostava, Integer minutiIgre, Integer golovi, Integer asistencije,
            Integer udarci, Integer udarciUOkvir, Integer zutiKartoni, Boolean crveniKarton,
            Igrac igrac) {
        this.stavka = stavka;
        this.rbSStavka = rbSStavka;
        this.brojDresa = brojDresa;
        this.startnaPostava = startnaPostava;
        this.minutiIgre = minutiIgre;
        this.golovi = golovi;
        this.asistencije = asistencije;
        this.udarci = udarci;
        this.udarciUOkvir = udarciUOkvir;
        this.zutiKartoni = zutiKartoni;
        this.crveniKarton = crveniKarton;
        this.igrac = igrac;
    }

    public StavkaZapisnika getStavka() { return stavka; }
    public void setStavka(StavkaZapisnika stavka) { this.stavka = stavka; }

    public Integer getRbSStavka() { return rbSStavka; }
    public void setRbSStavka(Integer rbSStavka) { this.rbSStavka = rbSStavka; }

    public Integer getBrojDresa() { return brojDresa; }
    public void setBrojDresa(Integer brojDresa) { this.brojDresa = brojDresa; }

    public Boolean getStartnaPostava() { return startnaPostava; }
    public void setStartnaPostava(Boolean startnaPostava) { this.startnaPostava = startnaPostava; }

    public Integer getMinutiIgre() { return minutiIgre; }
    public void setMinutiIgre(Integer minutiIgre) { this.minutiIgre = minutiIgre; }

    public Integer getGolovi() { return golovi; }
    public void setGolovi(Integer golovi) { this.golovi = golovi; }

    public Integer getAsistencije() { return asistencije; }
    public void setAsistencije(Integer asistencije) { this.asistencije = asistencije; }

    public Integer getUdarci() { return udarci; }
    public void setUdarci(Integer udarci) { this.udarci = udarci; }

    public Integer getUdarciUOkvir() { return udarciUOkvir; }
    public void setUdarciUOkvir(Integer udarciUOkvir) { this.udarciUOkvir = udarciUOkvir; }

    public Integer getZutiKartoni() { return zutiKartoni; }
    public void setZutiKartoni(Integer zutiKartoni) { this.zutiKartoni = zutiKartoni; }

    public Boolean getCrveniKarton() { return crveniKarton; }
    public void setCrveniKarton(Boolean crveniKarton) { this.crveniKarton = crveniKarton; }

    public Igrac getIgrac() { return igrac; }
    public void setIgrac(Igrac igrac) { this.igrac = igrac; }


    private Long idZapisnika() {
        return (stavka == null || stavka.getZapisnik() == null) ? null : stavka.getZapisnik().getIdZapisnik();
    }

    private Integer rbStavke() {
        return stavka == null ? null : stavka.getRbStavka();
    }


    @Override
    public String toString() {
        return brojDresa + " " + igrac;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idZapisnika(), rbStavke(), rbSStavka);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        SStavkaZapisnika other = (SStavkaZapisnika) obj;
        return Objects.equals(idZapisnika(), other.idZapisnika())
                && Objects.equals(rbStavke(), other.rbStavke())
                && Objects.equals(rbSStavka, other.rbSStavka);
    }
    
    
    @Override
    public String getTableName() {
        return "SStavkaZapisnika";
    }

    @Override
    public String getSelectQuery() {
        return "SELECT * FROM SStavkaZapisnika ss JOIN Igrac i ON ss.idIgrac = i.idIgrac";
    }

    @Override
    public String getInsertColumns() {
        return "(idZapisnik, rbStavka, rbSStavka, brojDresa, startnaPostava, minutiIgre, golovi, "
                + "asistencije, udarci, udarciUOkvir, zutiKartoni, crveniKarton, idIgrac)";
    }

    @Override
    public String getInsertValues() {
        return idZapisnika() + ", " + rbStavke() + ", " + rbSStavka + ", "
                + brojDresa + ", " + (startnaPostava ? 1 : 0) + ", " + minutiIgre + ", "
                + golovi + ", " + asistencije + ", " + udarci + ", " + udarciUOkvir + ", "
                + zutiKartoni + ", " + (crveniKarton ? 1 : 0) + ", " + igrac.getIdIgrac();
    }

    @Override
    public String getPrimaryKeyCondition() {
        return "idZapisnik = " + idZapisnika()
                + " AND rbStavka = " + rbStavke()
                + " AND rbSStavka = " + rbSStavka;
    }

    @Override
    public String getUpdateValues() {
        return "brojDresa = " + brojDresa
                + ", startnaPostava = " + (startnaPostava ? 1 : 0)
                + ", minutiIgre = " + minutiIgre
                + ", golovi = " + golovi
                + ", asistencije = " + asistencije
                + ", udarci = " + udarci
                + ", udarciUOkvir = " + udarciUOkvir
                + ", zutiKartoni = " + zutiKartoni
                + ", crveniKarton = " + (crveniKarton ? 1 : 0)
                + ", idIgrac = " + igrac.getIdIgrac();
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> lista = new ArrayList<>();
        while (rs.next()) {
            Zapisnik z = new Zapisnik();
            z.setIdZapisnik(rs.getLong("idZapisnik"));

            StavkaZapisnika st = new StavkaZapisnika();
            st.setZapisnik(z);
            st.setRbStavka(rs.getInt("rbStavka"));

            java.sql.Date d = rs.getDate("datumRodjenja");
            LocalDate datumRodjenja = (d == null) ? null : d.toLocalDate();

            Igrac i = new Igrac(
                    rs.getLong("idIgrac"),
                    rs.getString("ime"),
                    rs.getString("prezime"),
                    datumRodjenja,
                    rs.getString("nacionalnost"),
                    Pozicija.valueOf(rs.getString("pozicija")));

            SStavkaZapisnika ss = new SStavkaZapisnika(
                    st,
                    rs.getInt("rbSStavka"),
                    rs.getInt("brojDresa"),
                    rs.getBoolean("startnaPostava"),
                    rs.getInt("minutiIgre"),
                    rs.getInt("golovi"),
                    rs.getInt("asistencije"),
                    rs.getInt("udarci"),
                    rs.getInt("udarciUOkvir"),
                    rs.getInt("zutiKartoni"),
                    rs.getBoolean("crveniKarton"),
                    i);
            lista.add(ss);
        }
        return lista;
    }
}