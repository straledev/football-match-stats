/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

import java.io.Serializable;

/**
 *
 * @author User
 */
public class Response implements Serializable {
    //Ono sto server vraca(rezultat ako je operacija uspela ili gresku ako nije uspela
    private Object result;
    private Exception exception;
    private ResponseStatus status; //SUCESS, ERROR

    public Response() {
    }

    public Response(Object result, Exception exception, ResponseStatus status) {
        this.result = result;
        this.exception = exception;
        this.status = status;
    }

    public Object getResult() {
        return result;
    }

    public void setResult(Object result) {
        this.result = result;
    }

    public Exception getException() {
        return exception;
    }

    public void setException(Exception exception) {
        this.exception = exception;
    }

    public ResponseStatus getStatus() {
        return status;
    }

    public void setStatus(ResponseStatus status) {
        this.status = status;
    }
}
