/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClassBeans;

/**
 *
 * @author Faizan Hussain S
 */
public class BookIssueBean {

    private int bookIssueId;
    private int bookId;
    private int customerId;
    private String dateOfIssued;
    private String dateOfReturn;
    private int fine;

    public int getBookIssueId() {
        return bookIssueId;
    }

    public void setBookIssueId(int bookIssueId) {
        this.bookIssueId = bookIssueId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getDateOfIssued() {
        
        return dateOfIssued;
    }

    public void setDateOfIssued(String dateOfIssued) {

        this.dateOfIssued = dateOfIssued;
    }

    public String getDateOfReturn() {
        return dateOfReturn;
    }

    public void setDateOfReturn(String dateOfReturn) {
        this.dateOfReturn = dateOfReturn;
    }

    public int getFine() {
        return fine;
    }

    public void setFine(int fine) {
        this.fine = fine;
    }

    @Override
    public String toString(){
     
       return dateOfIssued;
    }
    
    
    
    

}
