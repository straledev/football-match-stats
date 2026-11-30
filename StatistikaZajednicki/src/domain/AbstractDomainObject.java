/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.*;
import java.util.List;

/**
 *
 * @author User
 */
public interface AbstractDomainObject extends Serializable {
    String getTableName();
    
    default String getSelectQuery() {
        return "SELECT * FROM " + getTableName();
    }
    
    String getInsertColumns();
    
    String getInsertValues();
    
    String getPrimaryKeyCondition();
    
    String getUpdateValues();
    
    List<AbstractDomainObject> getList(ResultSet rs) throws SQLException;
    
    default void setId(Long id) {
        
    }
}
