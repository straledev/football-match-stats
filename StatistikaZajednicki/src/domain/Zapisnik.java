package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Zapisnik implements AbstractDomainObject {

    private Long idZapisnik;
    private LocalDate datum;
    private String takmicenje;
    private Integer kolo;
    private String stadion;
    private Integer brojGledalaca;
    private Integer ukupnoGolova;
    private String napomena;
    private Statisticar statisticar;
    private Delegat delegat;
    private List<StavkaZapisnika> stavke = new ArrayList<>();

    public Zapisnik() {
    }

    public Zapisnik(LocalDate datum, String takmicenje, Integer kolo, String stadion,
            Integer brojGledalaca, Integer ukupnoGolova, String napomena,
            Statisticar statisticar, Delegat delegat) {
        this.datum = datum;
        this.takmicenje = takmicenje;
        this.kolo = kolo;
        this.stadion = stadion;
        this.brojGledalaca = brojGledalaca;
        this.ukupnoGolova = ukupnoGolova;
        this.napomena = napomena;
        this.statisticar = statisticar;
        this.delegat = delegat;
    }

    public Zapisnik(Long idZapisnik, LocalDate datum, String takmicenje, Integer kolo, String stadion,
            Integer brojGledalaca, Integer ukupnoGolova, String napomena,
            Statisticar statisticar, Delegat delegat) {
        this(datum, takmicenje, kolo, stadion, brojGledalaca, ukupnoGolova, napomena, statisticar, delegat);
        this.idZapisnik = idZapisnik;
    }

    // ---------- get / set ----------

    public Long getIdZapisnik() { return idZapisnik; }
    public void setIdZapisnik(Long idZapisnik) { this.idZapisnik = idZapisnik; }

    public LocalDate getDatum() { return datum; }
    public void setDatum(LocalDate datum) { this.datum = datum; }

    public String getTakmicenje() { return takmicenje; }
    public void setTakmicenje(String takmicenje) { this.takmicenje = takmicenje; }

    public Integer getKolo() { return kolo; }
    public void setKolo(Integer kolo) { this.kolo = kolo; }

    public String getStadion() { return stadion; }
    public void setStadion(String stadion) { this.stadion = stadion; }

    public Integer getBrojGledalaca() { return brojGledalaca; }
    public void setBrojGledalaca(Integer brojGledalaca) { this.brojGledalaca = brojGledalaca; }

    public Integer getUkupnoGolova() { return ukupnoGolova; }
    public void setUkupnoGolova(Integer ukupnoGolova) { this.ukupnoGolova = ukupnoGolova; }

    public String getNapomena() { return napomena; }
    public void setNapomena(String napomena) { this.napomena = napomena; }

    public Statisticar getStatisticar() { return statisticar; }
    public void setStatisticar(Statisticar statisticar) { this.statisticar = statisticar; }

    public Delegat getDelegat() { return delegat; }
    public void setDelegat(Delegat delegat) { this.delegat = delegat; }

    public List<StavkaZapisnika> getStavke() { return stavke; }
    public void setStavke(List<StavkaZapisnika> stavke) { this.stavke = stavke; }

    public void izracunajUkupnoGolova() {
        int zbir = 0;
        for (StavkaZapisnika s : stavke) {
            zbir += s.getGolovi();
        }
        ukupnoGolova = zbir;
    }

    // ---------- Object ----------

    @Override
    public String toString() {
        return takmicenje + ", " + kolo + ". kolo, " + datum;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idZapisnik);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return Objects.equals(idZapisnik, ((Zapisnik) obj).idZapisnik);
    }

    // ---------- AbstractDomainObject ----------

    @Override
    public String getTableName() {
        return "Zapisnik";
    }

    @Override
    public String getSelectQuery() {
        return "SELECT z.*, "
                + "s.ime AS sIme, s.prezime AS sPrezime, s.korisnickoIme, s.email, "
                + "d.ime AS dIme, d.prezime AS dPrezime, d.brojLicence, d.telefon "
                + "FROM Zapisnik z "
                + "JOIN Statisticar s ON z.idStatisticar = s.idStatisticar "
                + "JOIN Delegat d ON z.idDelegat = d.idDelegat";
    }

    @Override
    public String getInsertColumns() {
        return "(datum, takmicenje, kolo, stadion, brojGledalaca, ukupnoGolova, "
                + "napomena, idStatisticar, idDelegat)";
    }

    @Override
    public String getInsertValues() {
        return "'" + datum + "', '" + takmicenje + "', " + kolo + ", '" + stadion + "', "
                + brojGledalaca + ", " + ukupnoGolova + ", "
                + (napomena == null || napomena.isBlank() ? "NULL" : "'" + napomena + "'") + ", "
                + statisticar.getIdStatisticar() + ", " + delegat.getIdDelegat();
    }

    @Override
    public String getPrimaryKeyCondition() {
        return "idZapisnik = " + idZapisnik;
    }

    @Override
    public String getUpdateValues() {
        return "datum = '" + datum
                + "', takmicenje = '" + takmicenje
                + "', kolo = " + kolo
                + ", stadion = '" + stadion
                + "', brojGledalaca = " + brojGledalaca
                + ", ukupnoGolova = " + ukupnoGolova
                + ", napomena = " + (napomena == null || napomena.isBlank() ? "NULL" : "'" + napomena + "'")
                + ", idStatisticar = " + statisticar.getIdStatisticar()
                + ", idDelegat = " + delegat.getIdDelegat();
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> lista = new ArrayList<>();
        while (rs.next()) {
            Statisticar s = new Statisticar();
            s.setIdStatisticar(rs.getLong("idStatisticar"));
            s.setIme(rs.getString("sIme"));
            s.setPrezime(rs.getString("sPrezime"));
            s.setKorisnickoIme(rs.getString("korisnickoIme"));
            s.setEmail(rs.getString("email"));

            Delegat d = new Delegat();
            d.setIdDelegat(rs.getLong("idDelegat"));
            d.setIme(rs.getString("dIme"));
            d.setPrezime(rs.getString("dPrezime"));
            d.setBrojLicence(rs.getString("brojLicence"));
            d.setTelefon(rs.getString("telefon"));

            Zapisnik z = new Zapisnik();
            z.setIdZapisnik(rs.getLong("idZapisnik"));
            z.setDatum(rs.getDate("datum").toLocalDate());
            z.setTakmicenje(rs.getString("takmicenje"));
            z.setKolo(rs.getInt("kolo"));
            z.setStadion(rs.getString("stadion"));
            z.setBrojGledalaca(rs.getInt("brojGledalaca"));
            z.setUkupnoGolova(rs.getInt("ukupnoGolova"));
            z.setNapomena(rs.getString("napomena"));
            z.setStatisticar(s);
            z.setDelegat(d);

            lista.add(z);
        }
        return lista;
    }

    @Override
    public void setId(Long id) {
        this.idZapisnik = id;
    }
}