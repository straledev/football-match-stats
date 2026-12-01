/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;
import java.io.InputStream;
import java.sql.*;
import java.util.List;
import java.util.Properties;
import domain.AbstractDomainObject;
/**
 *
 * @author User
 */
public class DBBroker {
    private Connection connection;
    
    public void connect() throws Exception {
        try{
            Properties props = new Properties();
            InputStream in = getClass().getResourceAsStream("/config/config.properties");
            if(in == null) {
                throw new Exception("Nije pronadjen fajl config/config.properties");
            }
            props.load(in);
            String url = props.getProperty("url");
            String user = props.getProperty("username");
            String password = props.getProperty("password");
            
            connection = DriverManager.getConnection(url, user, password);
            connection.setAutoCommit(false);
            System.out.println("Uspesna konekcija!");
        } catch(SQLException ex) {
            ex.printStackTrace();
            throw ex;
        }
    }
    
    public void disconnect() throws Exception {
        try{
            if(connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Uspesno prekinuta konekcija!");
            }
        } catch(SQLException ex) {
            ex.printStackTrace();
            throw ex;
        }
    }
    
    public void commit() throws Exception {
        if(connection != null) {
            connection.commit();
        }
    }
    
    public void rollback() throws Exception {
        if(connection != null) {
            connection.rollback();
        }
    }
    
    public List<AbstractDomainObject> getAll(AbstractDomainObject odo) throws Exception {
        String upit = odo.getSelectQuery();
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(upit);
        List<AbstractDomainObject> lista = odo.getList(rs);
        rs.close();
        st.close();
        return lista;
    }
    
    public List<AbstractDomainObject> getByCondition(AbstractDomainObject odo, String uslov) throws Exception {
        String upit = odo.getSelectQuery() + " WHERE " + uslov;
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(upit);
        List<AbstractDomainObject> lista = odo.getList(rs);
        rs.close();
        st.close();
        return lista;
    }
    
    public void insert(AbstractDomainObject odo) throws Exception {
        String upit = "INSERT INTO " + odo.getTableName() + " " + odo.getInsertColumns() + " VALUES (" + odo.getInsertValues() + ")";
        System.out.println(upit);
        PreparedStatement ps = connection.prepareStatement(upit, Statement.RETURN_GENERATED_KEYS);
        ps.executeUpdate();
        ResultSet keys = ps.getGeneratedKeys();
        if(keys.next()) {
            odo.setId(keys.getLong(1));
        }
        keys.close();
        ps.close();
    }
    
    public void update(AbstractDomainObject odo) throws Exception {
        String upit = "UPDATE " + odo.getTableName() + " SET " + odo.getUpdateValues()
            + " WHERE " + odo.getPrimaryKeyCondition();
        System.out.println(upit);
        PreparedStatement ps = connection.prepareStatement(upit);
        ps.executeUpdate();
        ps.close();
    }
    
    public void delete(AbstractDomainObject odo) throws Exception {
        String upit = "DELETE FROM " + odo.getTableName() + " WHERE " + odo.getPrimaryKeyCondition();
        System.out.println(upit);
        PreparedStatement ps = connection.prepareStatement(upit);
        ps.executeUpdate();
        ps.close();
    }
}
