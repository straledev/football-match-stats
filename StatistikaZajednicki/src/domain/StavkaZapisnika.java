package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StavkaZapisnika implements AbstractDomainObject {

    private Zapisnik zapisnik;
    private Integer rbStavka;
    private Uloga uloga;
    private Integer golovi = 0;
    private Integer posedLopte = 0;
    private Integer udarci = 0;
    private Integer udarciUOkvir = 0;
    private Double preciznostUdaraca = 0.0;
    private Integer korneri = 0;
    private Integer prekrsaji = 0;
    private Integer zutiKartoni = 0;
    private Integer crveniKartoni = 0;
    private Integer ofsajdi = 0;
    private Tim tim;
    private List<SStavkaZapisnika> igraci = new ArrayList<>();

    public StavkaZapisnika() {
    }

    public StavkaZapisnika(Zapisnik zapisnik, Integer rbStavka, Uloga uloga, Integer golovi,
            Integer posedLopte, Integer udarci, Integer udarciUOkvir, Double preciznostUdaraca,
            Integer korneri, Integer prekrsaji, Integer zutiKartoni, Integer crveniKartoni,
            Integer ofsajdi, Tim tim) {
        this.zapisnik = zapisnik;
        this.rbStavka = rbStavka;
        this.uloga = uloga;
        this.golovi = golovi;
        this.posedLopte = posedLopte;
        this.udarci = udarci;
        this.udarciUOkvir = udarciUOkvir;
        this.preciznostUdaraca = preciznostUdaraca;
        this.korneri = korneri;
        this.prekrsaji = prekrsaji;
        this.zutiKartoni = zutiKartoni;
        this.crveniKartoni = crveniKartoni;
        this.ofsajdi = ofsajdi;
        this.tim = tim;
    }

    // ---------- get / set ----------

    public Zapisnik getZapisnik() { return zapisnik; }
    public void setZapisnik(Zapisnik zapisnik) { this.zapisnik = zapisnik; }

    public Integer getRbStavka() { return rbStavka; }
    public void setRbStavka(Integer rbStavka) { this.rbStavka = rbStavka; }

    public Uloga getUloga() { return uloga; }
    public void setUloga(Uloga uloga) { this.uloga = uloga; }

    public Integer getGolovi() { return golovi; }
    public void setGolovi(Integer golovi) { this.golovi = golovi; }

    public Integer getPosedLopte() { return posedLopte; }
    public void setPosedLopte(Integer posedLopte) { this.posedLopte = posedLopte; }

    public Integer getUdarci() { return udarci; }
    public void setUdarci(Integer udarci) { this.udarci = udarci; }

    public Integer getUdarciUOkvir() { return udarciUOkvir; }
    public void setUdarciUOkvir(Integer udarciUOkvir) { this.udarciUOkvir = udarciUOkvir; }

    public Double getPreciznostUdaraca() { return preciznostUdaraca; }
    public void setPreciznostUdaraca(Double preciznostUdaraca) { this.preciznostUdaraca = preciznostUdaraca; }

    public Integer getKorneri() { return korneri; }
    public void setKorneri(Integer korneri) { this.korneri = korneri; }

    public Integer getPrekrsaji() { return prekrsaji; }
    public void setPrekrsaji(Integer prekrsaji) { this.prekrsaji = prekrsaji; }

    public Integer getZutiKartoni() { return zutiKartoni; }
    public void setZutiKartoni(Integer zutiKartoni) { this.zutiKartoni = zutiKartoni; }

    public Integer getCrveniKartoni() { return crveniKartoni; }
    public void setCrveniKartoni(Integer crveniKartoni) { this.crveniKartoni = crveniKartoni; }

    public Integer getOfsajdi() { return ofsajdi; }
    public void setOfsajdi(Integer ofsajdi) { this.ofsajdi = ofsajdi; }

    public Tim getTim() { return tim; }
    public void setTim(Tim tim) { this.tim = tim; }

    public List<SStavkaZapisnika> getIgraci() { return igraci; }
    public void setIgraci(List<SStavkaZapisnika> igraci) { this.igraci = igraci; }

    public void izracunajPreciznost() {
        if (udarci == null || udarci == 0) {
            preciznostUdaraca = 0.0;
        } else {
            preciznostUdaraca = Math.round(udarciUOkvir * 10000.0 / udarci) / 100.0;
        }
    }

    @Override
    public String toString() {
        return tim + " (" + uloga + ")";
    }

    @Override
    public int hashCode() {
        return Objects.hash(zapisnik == null ? null : zapisnik.getIdZapisnik(), rbStavka);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        StavkaZapisnika other = (StavkaZapisnika) obj;
        Long ovaj = zapisnik == null ? null : zapisnik.getIdZapisnik();
        Long drugi = other.zapisnik == null ? null : other.zapisnik.getIdZapisnik();
        return Objects.equals(ovaj, drugi) && Objects.equals(rbStavka, other.rbStavka);
    }

    // ---------- AbstractDomainObject ----------

    @Override
    public String getTableName() {
        return "StavkaZapisnika";
    }

    @Override
    public String getSelectQuery() {
        return "SELECT * FROM StavkaZapisnika st JOIN Tim t ON st.idTim = t.idTim";
    }

    @Override
    public String getInsertColumns() {
        return "(idZapisnik, rbStavka, uloga, golovi, posedLopte, udarci, udarciUOkvir, "
                + "preciznostUdaraca, korneri, prekrsaji, zutiKartoni, crveniKartoni, ofsajdi, idTim)";
    }

    @Override
    public String getInsertValues() {
        return zapisnik.getIdZapisnik() + ", " + rbStavka + ", '" + uloga.name() + "', "
                + golovi + ", " + posedLopte + ", " + udarci + ", " + udarciUOkvir + ", "
                + preciznostUdaraca + ", " + korneri + ", " + prekrsaji + ", "
                + zutiKartoni + ", " + crveniKartoni + ", " + ofsajdi + ", " + tim.getIdTim();
    }

    @Override
    public String getPrimaryKeyCondition() {
        return "idZapisnik = " + zapisnik.getIdZapisnik() + " AND rbStavka = " + rbStavka;
    }

    @Override
    public String getUpdateValues() {
        return "uloga = '" + uloga.name()
                + "', golovi = " + golovi
                + ", posedLopte = " + posedLopte
                + ", udarci = " + udarci
                + ", udarciUOkvir = " + udarciUOkvir
                + ", preciznostUdaraca = " + preciznostUdaraca
                + ", korneri = " + korneri
                + ", prekrsaji = " + prekrsaji
                + ", zutiKartoni = " + zutiKartoni
                + ", crveniKartoni = " + crveniKartoni
                + ", ofsajdi = " + ofsajdi
                + ", idTim = " + tim.getIdTim();
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> lista = new ArrayList<>();
        while (rs.next()) {
            Zapisnik z = new Zapisnik();
            z.setIdZapisnik(rs.getLong("idZapisnik"));

            Tim t = new Tim(
                    rs.getLong("idTim"),
                    rs.getString("naziv"),
                    rs.getString("skraceniNaziv"),
                    rs.getString("drzava"),
                    rs.getInt("godinaOsnivanja"));

            StavkaZapisnika s = new StavkaZapisnika(
                    z,
                    rs.getInt("rbStavka"),
                    Uloga.valueOf(rs.getString("uloga")),
                    rs.getInt("golovi"),
                    rs.getInt("posedLopte"),
                    rs.getInt("udarci"),
                    rs.getInt("udarciUOkvir"),
                    rs.getDouble("preciznostUdaraca"),
                    rs.getInt("korneri"),
                    rs.getInt("prekrsaji"),
                    rs.getInt("zutiKartoni"),
                    rs.getInt("crveniKartoni"),
                    rs.getInt("ofsajdi"),
                    t);
            lista.add(s);
        }
        return lista;
    }
}