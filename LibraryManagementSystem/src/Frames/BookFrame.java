/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Frames;

import ClassBeans.BookBean;
import DatabaseControllers.DatabaseManager;
import java.util.Vector;
import javax.swing.JOptionPane;

/**
 *
 * @author Faizan Hussain S
 */
public class BookFrame extends javax.swing.JFrame {

    /**
     * Creates new form BookFrame
     */
    public BookFrame() {
        initComponents();
        getBookList();
        setBounds(00, 00, 800, 650);
    }
    
    
    private void getBookList(){
        
        try{
            Vector v=DatabaseManager.getBookView();
            bookList.setListData(v);
            
        
        }catch(Exception e){
            e.printStackTrace();
           
        }
    }
    
    private void getClean(){
    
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
        
    }
    
    private void getBook(){// set all Text Field start
        BookBean bean=(BookBean)bookList.getSelectedValue();
        if(bean==null)return;
        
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
    }// set all Text Field start
    
    
    private void AddRecord(){
       
        String bookName=bookNameTextField.getText();
        String authorEditor=authorEditorTextField.getText();
        String volumeEdition=volumeEditionTextField.getText();
        String quantityStr=quantityTextField.getText();
         int quantity=Integer.parseInt(quantityStr);
        String priceStr=priceTextField.getText();
        int price=Integer.parseInt(priceStr);
        String purchaseFrom=purchaseFromTextField.getText();
        String dateOfPurchase=dateOfPurchaseTextField.getText();
        String isbNo=isbNoTextField.getText();
        String accessNo=accessNoTextField.getText();
        String yearOfPublish=yearOfPublishTextField.getText();
        String numberOfPageStr=numberOfPageTextField.getText();
        int numberOfPage=Integer.parseInt(numberOfPageStr);
        String publisherName=publisherNameTextField.getText();
        
        try{
            int rows=DatabaseManager.insertBook(bookName, authorEditor, volumeEdition, quantity, price, purchaseFrom, dateOfPurchase, isbNo, accessNo, yearOfPublish, numberOfPage, publisherName);
            if(rows==1){
                 JOptionPane.showMessageDialog(null, "addRecord : "+rows);
                 getBookList();
                 getClean();
            }
        
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "addRecord Exception : "+e.getMessage());
        }
        
    
    
    }// AddRecord End
    
    
    private void UpdateRecord(){
        BookBean bean=(BookBean)bookList.getSelectedValue();
        if(bean==null)return;
     
        String bookName=bookNameTextField.getText();
        String authorEditor=authorEditorTextField.getText();
        String volumeEdition=volumeEditionTextField.getText();
        String quantityStr=quantityTextField.getText();
         int quantity=Integer.parseInt(quantityStr);
        String priceStr=priceTextField.getText();
        int price=Integer.parseInt(priceStr);
        String purchaseFrom=purchaseFromTextField.getText();
        String dateOfPurchase=dateOfPurchaseTextField.getText();
        String isbNo=isbNoTextField.getText();
        String accessNo=accessNoTextField.getText();
        String yearOfPublish=yearOfPublishTextField.getText();
        String numberOfPageStr=numberOfPageTextField.getText();
        int numberOfPage=Integer.parseInt(numberOfPageStr);
        String publisherName=publisherNameTextField.getText();
      
        try{
            int rows=DatabaseManager.updateBook(bean.getBookId(), bookName, authorEditor, volumeEdition, quantity, price, purchaseFrom, dateOfPurchase, isbNo, accessNo, yearOfPublish, numberOfPage, publisherName);
            if(rows==1){
                JOptionPane.showMessageDialog(null, "UpdateRecord : "+rows);
                getBookList();
                getClean();
            }
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "UpdateRecord Exception : "+e.getMessage());
        }
    
    
    }
    
    private void deleteRecord(){
        BookBean bean=(BookBean)bookList.getSelectedValue();
        if(bean==null)return;
        
         try{
            int rows=DatabaseManager.deleteBook(bean.getBookId());
            if(rows==1){
                 JOptionPane.showMessageDialog(null, "deleteRecord : "+rows);
                 getBookList();
                 getClean();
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

        jTextField6 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        authorEditorTextField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        volumeEditionTextField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        quantityTextField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        priceTextField = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        purchaseFromTextField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        dateOfPurchaseTextField = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        isbNoTextField = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        accessNoTextField = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        publisherNameTextField = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        bookIdTextField = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        bookNameTextField = new javax.swing.JTextField();
        yearOfPublishTextField = new javax.swing.JTextField();
        numberOfPageTextField = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        bookList = new javax.swing.JList();
        updateButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        cleanButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        addButton = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();

        jTextField6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Book");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 0, 800, 60);

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("AUTHOR EDITOR");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(30, 190, 130, 30);

        authorEditorTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(authorEditorTextField);
        authorEditorTextField.setBounds(170, 190, 290, 30);

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("VOLUME EDITION");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(30, 230, 130, 30);

        volumeEditionTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(volumeEditionTextField);
        volumeEditionTextField.setBounds(170, 230, 290, 30);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("QUANTITY");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(30, 270, 130, 30);

        quantityTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(quantityTextField);
        quantityTextField.setBounds(170, 270, 110, 30);

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("PRICE");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(280, 270, 50, 30);

        priceTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(priceTextField);
        priceTextField.setBounds(340, 270, 120, 30);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel6.setText("PURCHASE FROM");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(30, 310, 130, 30);

        purchaseFromTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(purchaseFromTextField);
        purchaseFromTextField.setBounds(170, 310, 290, 30);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("DATE OF PURCHASE");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(0, 350, 160, 30);

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("ISB NO");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(280, 350, 50, 30);

        dateOfPurchaseTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(dateOfPurchaseTextField);
        dateOfPurchaseTextField.setBounds(170, 350, 110, 30);

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("PUBLISHER NAME");
        getContentPane().add(jLabel9);
        jLabel9.setBounds(30, 510, 130, 30);

        isbNoTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(isbNoTextField);
        isbNoTextField.setBounds(340, 350, 120, 30);

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("ACCESS NO");
        getContentPane().add(jLabel10);
        jLabel10.setBounds(40, 390, 130, 30);

        accessNoTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(accessNoTextField);
        accessNoTextField.setBounds(170, 390, 290, 30);

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel11.setText("YEAR OF PUBLISH");
        getContentPane().add(jLabel11);
        jLabel11.setBounds(10, 430, 150, 30);

        publisherNameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(publisherNameTextField);
        publisherNameTextField.setBounds(170, 510, 290, 30);

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel12.setText("BOOK ID");
        getContentPane().add(jLabel12);
        jLabel12.setBounds(30, 110, 130, 30);

        bookIdTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(bookIdTextField);
        bookIdTextField.setBounds(170, 110, 110, 30);

        jLabel13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel13.setText("BOOK NAME");
        getContentPane().add(jLabel13);
        jLabel13.setBounds(30, 150, 130, 30);

        bookNameTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(bookNameTextField);
        bookNameTextField.setBounds(170, 150, 290, 30);

        yearOfPublishTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(yearOfPublishTextField);
        yearOfPublishTextField.setBounds(170, 430, 290, 30);

        numberOfPageTextField.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        getContentPane().add(numberOfPageTextField);
        numberOfPageTextField.setBounds(170, 470, 290, 30);

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel14.setText("NUMBER OF PAGE");
        getContentPane().add(jLabel14);
        jLabel14.setBounds(10, 470, 150, 30);

        bookList.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        bookList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                bookListValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(bookList);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(470, 150, 290, 390);

        updateButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        updateButton.setText("UPDATE");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(updateButton);
        updateButton.setBounds(170, 550, 90, 30);

        deleteButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        deleteButton.setText("DELETE");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        getContentPane().add(deleteButton);
        deleteButton.setBounds(270, 550, 90, 30);

        cleanButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cleanButton.setText("CLEAN");
        cleanButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cleanButtonActionPerformed(evt);
            }
        });
        getContentPane().add(cleanButton);
        cleanButton.setBounds(370, 550, 90, 30);

        backButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        backButton.setText("BACK");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });
        getContentPane().add(backButton);
        backButton.setBounds(570, 550, 90, 30);

        addButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addButton.setText("ADD");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(70, 550, 90, 30);

        jLabel15.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("BOOK LIST");
        getContentPane().add(jLabel15);
        jLabel15.setBounds(470, 106, 230, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed
        // TODO add your handling code here:
        AddRecord();
    }//GEN-LAST:event_addButtonActionPerformed

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
        // TODO add your handling code here:
       UpdateRecord();
    }//GEN-LAST:event_updateButtonActionPerformed

    private void bookListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_bookListValueChanged
        // TODO add your handling code here:
        getBook();
    }//GEN-LAST:event_bookListValueChanged

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        // TODO add your handling code here:
        hide();
    }//GEN-LAST:event_backButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        // TODO add your handling code here:
        deleteRecord();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void cleanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cleanButtonActionPerformed
        // TODO add your handling code here:
        getClean();
    }//GEN-LAST:event_cleanButtonActionPerformed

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
            java.util.logging.Logger.getLogger(BookFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField accessNoTextField;
    private javax.swing.JButton addButton;
    private javax.swing.JTextField authorEditorTextField;
    private javax.swing.JButton backButton;
    private javax.swing.JTextField bookIdTextField;
    private javax.swing.JList bookList;
    private javax.swing.JTextField bookNameTextField;
    private javax.swing.JButton cleanButton;
    private javax.swing.JTextField dateOfPurchaseTextField;
    private javax.swing.JButton deleteButton;
    private javax.swing.JTextField isbNoTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField6;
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
