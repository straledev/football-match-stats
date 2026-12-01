/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operation;
import repository.DBBroker;
/**
 *
 * @author User
 */
public abstract class AbstractSO {
    protected DBBroker broker;
    protected Object result;
    
    public AbstractSO() {
        broker = new DBBroker();
    }
    
    //isto za svih 41 SO, nijedna SO ne moze da promeni redosled
    public final void execute(Object param) throws Exception {
        try{
            broker.connect();
            precondition(param);
            executeOperation(param);
            broker.commit();
        } catch(Exception ex) {
            broker.rollback();
            throw ex;
        } finally {
            broker.disconnect();
        }
    }
    
    protected abstract void precondition(Object param) throws Exception;
    protected abstract void executeOperation(Object param) throws Exception;
    
    public Object getResult() {
        return result;
    }
    
    
}
