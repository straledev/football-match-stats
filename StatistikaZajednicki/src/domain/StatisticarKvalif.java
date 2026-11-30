package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StatisticarKvalif implements AbstractDomainObject {

    private Statisticar statisticar;
    private Kvalifikacija kvalifikacija;
    private LocalDate datumSticanja;
    private LocalDate datumVazenja;

    public StatisticarKvalif() {
    }

    public StatisticarKvalif(Statisticar statisticar, Kvalifikacija kvalifikacija,
            LocalDate datumSticanja, LocalDate datumVazenja) {
        this.statisticar = statisticar;
        this.kvalifikacija = kvalifikacija;
        this.datumSticanja = datumSticanja;
        this.datumVazenja = datumVazenja;
    }


    public Statisticar getStatisticar() { return statisticar; }
    public void setStatisticar(Statisticar statisticar) { this.statisticar = statisticar; }

    public Kvalifikacija getKvalifikacija() { return kvalifikacija; }
    public void setKvalifikacija(Kvalifikacija kvalifikacija) { this.kvalifikacija = kvalifikacija; }

    public LocalDate getDatumSticanja() { return datumSticanja; }
    public void setDatumSticanja(LocalDate datumSticanja) { this.datumSticanja = datumSticanja; }

    public LocalDate getDatumVazenja() { return datumVazenja; }
    public void setDatumVazenja(LocalDate datumVazenja) { this.datumVazenja = datumVazenja; }

    @Override
    public String toString() {
        return kvalifikacija + " (vazi do " + datumVazenja + ")";
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                statisticar == null ? null : statisticar.getIdStatisticar(),
                kvalifikacija == null ? null : kvalifikacija.getIdKvalifikacija());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        StatisticarKvalif other = (StatisticarKvalif) obj;
        return Objects.equals(statisticar, other.statisticar)
                && Objects.equals(kvalifikacija, other.kvalifikacija);
    }

    @Override
    public String getTableName() {
        return "StatisticarKvalif";
    }

    @Override
    public String getSelectQuery() {
        return "SELECT * FROM StatisticarKvalif sk "
                + "JOIN Statisticar s ON sk.idStatisticar = s.idStatisticar "
                + "JOIN Kvalifikacija k ON sk.idKvalifikacija = k.idKvalifikacija";
    }

    @Override
    public String getInsertColumns() {
        return "(idStatisticar, idKvalifikacija, datumSticanja, datumVazenja)";
    }

    @Override
    public String getInsertValues() {
        return statisticar.getIdStatisticar() + ", " + kvalifikacija.getIdKvalifikacija() + ", '"
                + datumSticanja + "', '" + datumVazenja + "'";
    }

    @Override
    public String getPrimaryKeyCondition() {
        return "idStatisticar = " + statisticar.getIdStatisticar()
                + " AND idKvalifikacija = " + kvalifikacija.getIdKvalifikacija();
    }

    @Override
    public String getUpdateValues() {
        return "datumSticanja = '" + datumSticanja
                + "', datumVazenja = '" + datumVazenja + "'";
    }

    @Override
    public List<AbstractDomainObject> getList(ResultSet rs) throws SQLException {
        List<AbstractDomainObject> lista = new ArrayList<>();
        while (rs.next()) {
            Statisticar s = new Statisticar();
            s.setIdStatisticar(rs.getLong("idStatisticar"));
            s.setIme(rs.getString("ime"));
            s.setPrezime(rs.getString("prezime"));
            s.setKorisnickoIme(rs.getString("korisnickoIme"));
            s.setEmail(rs.getString("email"));

            Kvalifikacija k = new Kvalifikacija();
            k.setIdKvalifikacija(rs.getLong("idKvalifikacija"));
            k.setNaziv(rs.getString("naziv"));
            k.setNivo(rs.getString("nivo"));
            k.setOpis(rs.getString("opis"));

            lista.add(new StatisticarKvalif(
                    s,
                    k,
                    rs.getDate("datumSticanja").toLocalDate(),
                    rs.getDate("datumVazenja").toLocalDate()));
        }
        return lista;
    }
}