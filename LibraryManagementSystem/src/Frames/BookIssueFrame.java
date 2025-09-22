/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Frames;

import ClassBeans.BookBean;
import ClassBeans.BookIssueBean;
import ClassBeans.CustomerBean;
import DatabaseControllers.DatabaseManager;
import java.util.Vector;
import javax.swing.JOptionPane;

/**
 *
 * @author Faizan Hussain S
 */
public class BookIssueFrame extends javax.swing.JFrame {

    /**
     * Creates new form BookIssueFrame
     */
    public BookIssueFrame() {
        initComponents();
        getCustomer();
        setBounds(00, 00, 1200, 650);
    }
    
    private void getCustomer(){
    
        try{
        Vector v=DatabaseManager.getCustomerView();
        customerIdComboBox.removeAllItems();
        
        for(int i=0; i<v.size(); i++){
            
            CustomerBean bean=(CustomerBean)v.elementAt(i);
            customerIdComboBox.addItem(bean);
            getBookIsseList();
        }
        
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"GetCustomer11 Exception : "+e.getMessage());
        }
    }
    
    
    
    private void getBook(int bookId){
    
        try{
        Vector v=DatabaseManager.getBookIssueViewSecond(bookId);
            BookBean bean=(BookBean)v.elementAt(0);
            
            bookIdTextField.setText(""+bean.getBookId());
            bookNameTextField.setText(bean.getBookName());
            authorEditorTextField.setText(bean.getAuthorEditor());
            volumeEditionTextField.setText(bean.getVolumeEdition());
            quantityTextField.setText(""+bean.getQuantity());
            priceTextField.setText(""+bean.getPrice());
            purchaseFromTextField.setText(bean.getPurchaseFrom());
            dateOfPurchaseTextField.setText(bean.getDateOfPurchase());
            isbNoTextField.setText(bean.getIsbNo());
            accessNoTextField.setText(bean.getAcceessNo());
            yearOfPublishTextField.setText(bean.getYearOfPublish());
            numberOfPageTextField.setText(""+bean.getNumberOfPage());
            publisherNameTextField.setText(bean.getPublisherName());
          
       
        
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"GetBook Exception : "+e.getMessage());
        }
    }
    
    private void getCustomer(int customerId){
    
        try{
             Vector v=DatabaseManager.getCustomerViewSecord(customerId);
            CustomerBean bean=(CustomerBean)v.elementAt(0);
            
            customerIdTextField.setText(""+bean.getCustomerId());
             customerNameTextField.setText(bean.getCustomerName());
            gmailTextField.setText(bean.getGmail());
            contactNumberTextField.setText(bean.getContact());
            
            
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"GetCustomer222 Exception : "+e.getMessage());
        }
    
    }
    
    private void getBookIsseList(){// book Issue List start
    
        CustomerBean bean=(CustomerBean)customerIdComboBox.getSelectedItem();
        if(bean==null)return;
        
        try{
            Vector v=DatabaseManager.getBookIsseView(bean.getCustomerId());
            bookIssueList.setListData(v);
            dateOfIssueComboBox.setSelectedItem("BOOK+CUSTOMER");
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"GetBookIssueList Exception : "+e.getMessage());
        }
    }// book Issue List End
    
    private void bookListChange(){
        try{
            Vector v=DatabaseManager.getBookView();
            bookIssueList.setListData(v);

        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"GetBook Exception : "+e.getMessage());
        }
    }
    
    private void cutomerListChange(){
    
        try{
            Vector v=DatabaseManager.getCustomerView();
            bookIssueList.setListData(v);
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"GetCustomer Exception : "+e.getMessage());
        }
    }
    
    
    
    private void getClear(){
        
        bookIdTextField.setText("");
        bookNameTextField.setText("");
        authorEditorTextField.setText("");
        volumeEditionTextField.setText("");
        quantityTextField.setText("");
        priceTextField.setText("");
        purchaseFromTextField.setText("");
        dateOfPurchaseTextField.setText("");
        isbNoTextField.setText("");
        accessNoTextField.setText("");
        yearOfPublishTextField.setText("");
        numberOfPageTextField.setText("");
        publisherNameTextField.setText("");
        
        
        customerIdTextField.setText("");
        customerNameTextField.setText("");
        gmailTextField.setText("");
        contactNumberTextField.setText("");
        
        bookIssueIdTextField.setText("");
        fineTextField.setText("");
        dateOfIssueTextField.setText("");
        dateOfReturnTextField.setText("");
    
    
    }
    
    
    
    private void addRecord(){
        
        String customerIdStr=customerIdTextField.getText();
        int customerId=Integer.parseInt(customerIdStr);
        
        String bookIdStr=bookIdTextField.getText();
        int bookId=Integer.parseInt(bookIdStr);
        
     
        
        String dateOfIssue= dateOfIssueTextField.getText();
        String dateOfReturn=dateOfReturnTextField.getText();
        String fineStr=fineTextField.getText();
        int fine=Integer.parseInt(fineStr);
    
        try{
            int rows=DatabaseManager.insertBookIssue(bookId, customerId, dateOfIssue, dateOfReturn, fine);
            if(rows==1){
                 JOptionPane.showMessageDialog(null, "addRecord : "+rows);
                 getBookIsseList();
                 getClear();
            }
        
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "addRecord Exception : "+e.getMessage());
        }
    }
    
    private void UpdateRecord(){
        
        
        String customerIdStr=customerIdTextField.getText();
        int customerId=Integer.parseInt(customerIdStr);
        
        String bookIssueIdStr=bookIssueIdTextField.getText();
        int bookIssueId=Integer.parseInt(bookIssueIdStr);
        String bookIdStr=bookIdTextField.getText();
        int bookId=Integer.parseInt(bookIdStr);
        String dateOfIssue= dateOfIssueTextField.getText();
        String dateOfReturn=dateOfReturnTextField.getText();
        String fineStr=fineTextField.getText();
        int fine=Integer.parseInt(fineStr);
    
        try{
            int rows=DatabaseManager.updateBookIssue(bookIssueId, bookId, customerId, dateOfIssue, dateOfReturn, fine);
            if(rows==1){
                 JOptionPane.showMessageDialog(null, "UpdateRecord : "+rows);
                 getBookIsseList();
                 getClear();
            }
        
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "UpdateRecord Exception : "+e.getMessage());
        }
    }
    
    
    private void deleteRecord(){
        
       BookIssueBean bean=(BookIssueBean)bookIssueList.getSelectedValue();
        
        try{
            int rows=DatabaseManager.deleteBookIssue(bean.getBookIssueId());
            if(rows==1){
                 JOptionPane.showMessageDialog(null, "deleteRecord : "+rows);
                 getBookIsseList();
                 getClear();
            }
        
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "deleteRecord Exception : "+e.getMessage());
        }
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        customerIdTextField = new javax.swing.JTextField();
        gmailTextField = new javax.swing.JTextField();
        contactNumberTextField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        authorEditorTextField = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        volumeEditionTextField = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        quantityTextField = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        priceTextField = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        purchaseFromTextField = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        dateOfPurchaseTextField = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        isbNoTextField = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        accessNoTextField = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        publisherNameTextField = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        dateOfIssueTextField = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        yearOfPublishTextField = new javax.swing.JTextField();
        numberOfPageTextField = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        bookIdTextField = new javax.swing.JTextField();
        dateOfReturnTextField = new javax.swing.JTextField();
        fineTextField = new javax.swing.JTextField();
        bookIssueIdTextField = new javax.swing.JTextField();
        bookNameTextField = new javax.swing.JTextField();
        addButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        bookIssueList = new javax.swing.JList();
        jLabel24 = new javax.swing.JLabel();
        customerIdComboBox = new javax.swing.JComboBox();
        jLabel6 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        dateOfIssueComboBox = new javax.swing.JComboBox();
        jLabel27 = new javax.swing.JLabel();
        customerNameTextField = new javax.swing.JTextField();

        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("BOOK ISSUE ");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, -10, 1140, 90);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("CUSTOMER");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(470, 130, 140, 30);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("CUSTOMER NAME");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(470, 210, 140, 30);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("CONTACT NUMBER");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(470, 290, 140, 30);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("GMAIL");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(480, 250, 130, 30);

        customerIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        customerIdTextField.setToolTipText("");
        customerIdTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerIdTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(customerIdTextField);
        customerIdTextField.setBounds(620, 170, 150, 30);

        gmailTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        gmailTextField.setToolTipText("");
        getContentPane().add(gmailTextField);
        gmailTextField.setBounds(620, 250, 290, 30);

        contactNumberTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        contactNumberTextField.setToolTipText("");
        getContentPane().add(contactNumberTextField);
        contactNumberTextField.setBounds(620, 290, 290, 30);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("AUTHOR EDITOR");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(30, 220, 130, 30);

        authorEditorTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(authorEditorTextField);
        authorEditorTextField.setBounds(170, 220, 290, 30);

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("VOLUME EDITION");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(30, 260, 130, 30);

        volumeEditionTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(volumeEditionTextField);
        volumeEditionTextField.setBounds(170, 260, 290, 30);

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("QUANTITY");
        getContentPane().add(jLabel9);
        jLabel9.setBounds(30, 300, 130, 30);

        quantityTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(quantityTextField);
        quantityTextField.setBounds(170, 300, 110, 30);

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("PRICE");
        getContentPane().add(jLabel10);
        jLabel10.setBounds(280, 300, 50, 30);

        priceTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(priceTextField);
        priceTextField.setBounds(340, 300, 120, 30);

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel11.setText("PURCHASE FROM");
        getContentPane().add(jLabel11);
        jLabel11.setBounds(30, 340, 130, 30);

        purchaseFromTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(purchaseFromTextField);
        purchaseFromTextField.setBounds(170, 340, 290, 30);

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel12.setText("DATE OF PURCHASE");
        getContentPane().add(jLabel12);
        jLabel12.setBounds(0, 380, 160, 30);

        jLabel13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel13.setText("ISB NO");
        getContentPane().add(jLabel13);
        jLabel13.setBounds(280, 380, 50, 30);

        dateOfPurchaseTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(dateOfPurchaseTextField);
        dateOfPurchaseTextField.setBounds(170, 380, 110, 30);

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel14.setText("PUBLISHER NAME");
        getContentPane().add(jLabel14);
        jLabel14.setBounds(30, 540, 130, 30);

        isbNoTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(isbNoTextField);
        isbNoTextField.setBounds(340, 380, 120, 30);

        jLabel15.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel15.setText("ACCESS NO");
        getContentPane().add(jLabel15);
        jLabel15.setBounds(40, 420, 130, 30);

        accessNoTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(accessNoTextField);
        accessNoTextField.setBounds(170, 420, 290, 30);

        jLabel16.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel16.setText("YEAR OF PUBLISH");
        getContentPane().add(jLabel16);
        jLabel16.setBounds(20, 460, 140, 30);

        publisherNameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(publisherNameTextField);
        publisherNameTextField.setBounds(170, 540, 290, 30);

        jLabel17.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel17.setText("DATE OF ISSUE");
        getContentPane().add(jLabel17);
        jLabel17.setBounds(470, 440, 130, 30);

        dateOfIssueTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(dateOfIssueTextField);
        dateOfIssueTextField.setBounds(610, 440, 290, 30);

        jLabel18.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel18.setText("BOOK NAME");
        getContentPane().add(jLabel18);
        jLabel18.setBounds(30, 180, 130, 30);

        yearOfPublishTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(yearOfPublishTextField);
        yearOfPublishTextField.setBounds(170, 460, 290, 30);

        numberOfPageTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(numberOfPageTextField);
        numberOfPageTextField.setBounds(170, 500, 290, 30);

        jLabel19.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel19.setText("NUMBER OF PAGE");
        getContentPane().add(jLabel19);
        jLabel19.setBounds(20, 500, 140, 30);

        jLabel20.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel20.setText("BOOK ID");
        getContentPane().add(jLabel20);
        jLabel20.setBounds(40, 140, 130, 30);

        jLabel21.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel21.setText("DATE OF RETURN");
        getContentPane().add(jLabel21);
        jLabel21.setBounds(470, 480, 130, 30);

        jLabel22.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel22.setText("FINE");
        getContentPane().add(jLabel22);
        jLabel22.setBounds(730, 400, 40, 30);

        jLabel23.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel23.setText("BOOK ISSUE ID");
        getContentPane().add(jLabel23);
        jLabel23.setBounds(470, 400, 130, 30);

        bookIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(bookIdTextField);
        bookIdTextField.setBounds(170, 140, 110, 30);

        dateOfReturnTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(dateOfReturnTextField);
        dateOfReturnTextField.setBounds(610, 480, 290, 30);

        fineTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(fineTextField);
        fineTextField.setBounds(780, 400, 120, 30);

        bookIssueIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(bookIssueIdTextField);
        bookIssueIdTextField.setBounds(610, 400, 110, 30);

        bookNameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(bookNameTextField);
        bookNameTextField.setBounds(170, 180, 290, 30);

        addButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addButton.setText("ADD");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(470, 530, 90, 40);

        updateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        updateButton.setText("UPDATE");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(updateButton);
        updateButton.setBounds(570, 530, 110, 40);

        deleteButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        deleteButton.setText("DELETE");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        getContentPane().add(deleteButton);
        deleteButton.setBounds(690, 530, 110, 40);

        clearButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        clearButton.setText("CLEAR");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(810, 530, 110, 40);

        backButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        backButton.setText("BACK");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        getContentPane().add(backButton);
        backButton.setBounds(970, 530, 110, 40);

        bookIssueList.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        bookIssueList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                bookIssueListValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(bookIssueList);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(920, 160, 200, 350);

        jLabel24.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("BOOK ISSUE LIST");
        getContentPane().add(jLabel24);
        jLabel24.setBounds(920, 50, 200, 50);

        customerIdComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        customerIdComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerIdComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(customerIdComboBox);
        customerIdComboBox.setBounds(620, 130, 290, 30);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("BOOK");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(0, 80, 460, 50);

        jLabel25.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("BOOK ISSUE");
        getContentPane().add(jLabel25);
        jLabel25.setBounds(470, 330, 440, 50);

        jLabel26.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("CUSTOMER");
        getContentPane().add(jLabel26);
        jLabel26.setBounds(470, 60, 430, 50);

        dateOfIssueComboBox.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        dateOfIssueComboBox.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "BOOK+CUSTOMER", "CUSTOMER", "BOOK" }));
        dateOfIssueComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateOfIssueComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(dateOfIssueComboBox);
        dateOfIssueComboBox.setBounds(920, 112, 200, 40);

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel27.setText("CUSTOMER ID");
        getContentPane().add(jLabel27);
        jLabel27.setBounds(470, 170, 140, 30);

        customerNameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        customerNameTextField.setToolTipText("");
        customerNameTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerNameTextFieldActionPerformed(evt);
            }
        });
        getContentPane().add(customerNameTextField);
        customerNameTextField.setBounds(620, 210, 290, 30);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void customerIdTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerIdTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_customerIdTextFieldActionPerformed

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed
        // TODO add your handling code here:
        addRecord();
    }//GEN-LAST:event_addButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        // TODO add your handling code here:
        
        deleteRecord();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void customerIdComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerIdComboBoxActionPerformed
        // TODO add your handling code here:
        getClear();
        CustomerBean beanCustomer=(CustomerBean)customerIdComboBox.getSelectedItem();
        customerIdTextField.setText(""+beanCustomer.getCustomerId());
        customerNameTextField.setText(beanCustomer.getCustomerName());
        gmailTextField.setText(beanCustomer.getGmail());
        contactNumberTextField.setText(beanCustomer.getContact());
        getBookIsseList();
       
    }//GEN-LAST:event_customerIdComboBoxActionPerformed

    private void bookIssueListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_bookIssueListValueChanged
        // TODO add your handling code here:
        
         String selected = (String) dateOfIssueComboBox.getSelectedItem();

        if(selected.equals("BOOK+CUSTOMER")){// yeh book or cutomer dono ki issue book ki liye hai
            BookIssueBean bean=(BookIssueBean)bookIssueList.getSelectedValue();
            if(bean==null)return;

            bookIssueIdTextField.setText(""+bean.getBookIssueId());
            fineTextField.setText(""+bean.getFine());
            dateOfIssueTextField.setText(bean.getDateOfIssued());
            dateOfReturnTextField.setText(bean.getDateOfReturn());

            getBook(bean.getBookId());
            getCustomer(bean.getCustomerId());
        }
            
        if(selected.equals("CUSTOMER")){// yeh customer ki list change krne ki liye hai

            CustomerBean beanCustomer=(CustomerBean)bookIssueList.getSelectedValue();
            if(beanCustomer==null)return;
            customerIdTextField.setText(""+beanCustomer.getCustomerId());
            customerNameTextField.setText(beanCustomer.getCustomerName());
            gmailTextField.setText(beanCustomer.getGmail());
            contactNumberTextField.setText(beanCustomer.getContact());

        }
            
        if(selected.equals("BOOK")){//yeh list change krne ki luye book banya hai
            BookBean beanBook=(BookBean)bookIssueList.getSelectedValue();
             if(beanBook==null)return;
              
            bookIdTextField.setText(""+beanBook.getBookId());
            bookNameTextField.setText(beanBook.getBookName());
            authorEditorTextField.setText(beanBook.getAuthorEditor());
            volumeEditionTextField.setText(beanBook.getVolumeEdition());
            quantityTextField.setText(""+beanBook.getQuantity());
            priceTextField.setText(""+beanBook.getPrice());
            purchaseFromTextField.setText(beanBook.getPurchaseFrom());
            dateOfPurchaseTextField.setText(beanBook.getDateOfPurchase());
            isbNoTextField.setText(beanBook.getIsbNo());
            accessNoTextField.setText(beanBook.getAcceessNo());
            yearOfPublishTextField.setText(beanBook.getYearOfPublish());
            numberOfPageTextField.setText(""+beanBook.getNumberOfPage());
            publisherNameTextField.setText(beanBook.getPublisherName());

        }  
    }//GEN-LAST:event_bookIssueListValueChanged

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
        // TODO add your handling code here:
        
        UpdateRecord();
    }//GEN-LAST:event_updateButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        // TODO add your handling code here:
        getClear();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        // TODO add your handling code here:
        hide();
    }//GEN-LAST:event_backButtonActionPerformed

    private void dateOfIssueComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateOfIssueComboBoxActionPerformed
        // TODO add your handling code here:
        
        String selected = (String) dateOfIssueComboBox.getSelectedItem();
        if(selected.equals("BOOK")){
           bookListChange();
        }else{
            if(selected.equals("CUSTOMER")){
                cutomerListChange();
            }else{
                if(selected.equals("BOOK+CUSTOMER")){
                    getBookIsseList();
                    
                }
            }
        }
    }//GEN-LAST:event_dateOfIssueComboBoxActionPerformed

    private void customerNameTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerNameTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_customerNameTextFieldActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BookIssueFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookIssueFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookIssueFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookIssueFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookIssueFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField accessNoTextField;
    private javax.swing.JButton addButton;
    private javax.swing.JTextField authorEditorTextField;
    private javax.swing.JButton backButton;
    private javax.swing.JTextField bookIdTextField;
    private javax.swing.JTextField bookIssueIdTextField;
    private javax.swing.JList bookIssueList;
    private javax.swing.JTextField bookNameTextField;
    private javax.swing.JButton clearButton;
    private javax.swing.JTextField contactNumberTextField;
    private javax.swing.JComboBox customerIdComboBox;
    private javax.swing.JTextField customerIdTextField;
    private javax.swing.JTextField customerNameTextField;
    private javax.swing.JComboBox dateOfIssueComboBox;
    private javax.swing.JTextField dateOfIssueTextField;
    private javax.swing.JTextField dateOfPurchaseTextField;
    private javax.swing.JTextField dateOfReturnTextField;
    private javax.swing.JButton deleteButton;
    private javax.swing.JTextField fineTextField;
    private javax.swing.JTextField gmailTextField;
    private javax.swing.JTextField isbNoTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField numberOfPageTextField;
    private javax.swing.JTextField priceTextField;
    private javax.swing.JTextField publisherNameTextField;
    private javax.swing.JTextField purchaseFromTextField;
    private javax.swing.JTextField quantityTextField;
    private javax.swing.JButton updateButton;
    private javax.swing.JTextField volumeEditionTextField;
    private javax.swing.JTextField yearOfPublishTextField;
    // End of variables declaration//GEN-END:variables
}
