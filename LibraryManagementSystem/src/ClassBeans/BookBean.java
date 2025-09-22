/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClassBeans;

/**
 *
 * @author Faizan Hussain S
 */
public class BookBean {
    
    private int bookId;
    private String bookName;
    private String authorEditor;
    private String volumeEdition;
    private int quantity;
    private int price;
    private String purchaseFrom;
    private String dateOfPurchase;
    private String isbNo;
    private String acceessNo;
    private String yearOfPublish;
    private int numberOfPage;
    private String publisherName;

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorEditor() {
        return authorEditor;
    }

    public void setAuthorEditor(String authorEditor) {
        this.authorEditor = authorEditor;
    }

    public String getVolumeEdition() {
        return volumeEdition;
    }

    public void setVolumeEdition(String volumeEdition) {
        this.volumeEdition = volumeEdition;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getPurchaseFrom() {
        return purchaseFrom;
    }

    public void setPurchaseFrom(String purchaseFrom) {
        this.purchaseFrom = purchaseFrom;
    }

    public String getDateOfPurchase() {
        return dateOfPurchase;
    }

    public void setDateOfPurchase(String dateOfPurchase) {
        this.dateOfPurchase = dateOfPurchase;
    }

    public String getIsbNo() {
        return isbNo;
    }

    public void setIsbNo(String isbNo) {
        this.isbNo = isbNo;
    }

    public String getAcceessNo() {
        return acceessNo;
    }

    public void setAcceessNo(String acceessNo) {
        this.acceessNo = acceessNo;
    }

    public String getYearOfPublish() {
        return yearOfPublish;
    }

    public void setYearOfPublish(String yearOfPublish) {
        this.yearOfPublish = yearOfPublish;
    }

    public int getNumberOfPage() {
        return numberOfPage;
    }

    public void setNumberOfPage(int numberOfPage) {
        this.numberOfPage = numberOfPage;
    }

    public String getPublisherName() {
        return publisherName;
    }

    public void setPublisherName(String publisherName) {
        this.publisherName = publisherName;
    }

    @Override
    public String toString() {
        return bookName ;
    }
    
    
    
    
    
}
