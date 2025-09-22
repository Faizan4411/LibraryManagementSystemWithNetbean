/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DatabaseControllers;

import ClassBeans.BookIssueBean;
import ClassBeans.CustomerBean;
import ClassBeans.BookBean;
import java.util.Vector;
import java.util.*;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Faizan Hussain S
 */
public class DatabaseManager {
    
    public static Vector getCustomerView()throws Exception{// getCustomerView Start
			
            String query="select * from customer";
            System.out.println(query);

            Statement st=null;
            ResultSet result=null;
            Connection con=DBConnection.getConnection();
            try{

                st=con.createStatement();
                result=st.executeQuery(query);
                Vector v=new Vector();

                while(result.next()){
                CustomerBean bean=new CustomerBean();

                        bean.setCustomerId(result.getInt("customer_id"));
                        bean.setCustomerName(result.getString("customer_name"));
                        bean.setGmail(result.getString("gmail"));
                        bean.setContact(result.getString("contact"));
                        v.addElement(bean);
                }
                return v;
            }finally{

               if(st!=null)st.close();
               if(result!=null)result.close();
            }
	}// getCustomerView End
    
    public static Vector getCustomerViewSecord(int customerId)throws Exception{// getCustomerViewSecord bookIssue ki liye banaya hai
			
            String query="select * from customer where customer_id="+customerId;
            System.out.println(query);

            Statement st=null;
            ResultSet result=null;
            Connection con=DBConnection.getConnection();
            try{

                st=con.createStatement();
                result=st.executeQuery(query);
                Vector v=new Vector();

                while(result.next()){
                CustomerBean bean=new CustomerBean();

                        bean.setCustomerId(result.getInt("customer_id"));
                        bean.setCustomerName(result.getString("customer_name"));
                        bean.setGmail(result.getString("gmail"));
                        bean.setContact(result.getString("contact"));
                        v.addElement(bean);
                }
                return v;
            }finally{

               if(st!=null)st.close();
               if(result!=null)result.close();
            }
	}// getCustomerViewSecord End
    
        public static Vector getBookView()throws Exception{// BookView Start
            
            String query="select * from book";
            System.out.println(query);
            
            Statement st=null;
            ResultSet result=null;
            Connection con=DBConnection.getConnection();
            
            try{
                st=con.createStatement();
                result=st.executeQuery(query);
                Vector v=new Vector();
                
                while(result.next()){
                    BookBean bean=new BookBean();
                    
                    bean.setBookId(result.getInt("book_id"));
                    bean.setBookName(result.getString("book_name"));
                    bean.setAuthorEditor(result.getString("author_editor"));
                    bean.setVolumeEdition(result.getString("volume_edition"));
                    bean.setQuantity(result.getInt("quantity"));
                    bean.setPrice(result.getInt("price"));
                    bean.setPurchaseFrom(result.getString("purchase_from"));
                    bean.setDateOfPurchase(result.getString("date_of_purchase"));
                    bean.setIsbNo(result.getString("isb_no"));
                    bean.setAcceessNo(result.getString("access_no"));
                    bean.setYearOfPublish(result.getString("year_of_publish"));
                    bean.setNumberOfPage(result.getInt("number_of_page"));
                    bean.setPublisherName(result.getString("publisher_name"));
                    v.addElement(bean);
                }
                return v;
            }finally{
                if(st!=null){st.close();}
                if(result!=null){result.close();}
            }
        }// BookView End
        
        
        
        
        public static Vector getBookIsseView(int customerId)throws Exception{// getBookIssue start
            
            String query="select * from book_issue where customer_id="+customerId;
            System.out.println(query);
            
            Statement st=null;
            ResultSet result=null;
            Connection con=DBConnection.getConnection();
            
            
            try{
                
                st=con.createStatement();
                result=st.executeQuery(query);
                Vector v=new Vector();
                
                while(result.next()){
                
                    BookIssueBean bean=new BookIssueBean();
                
                    bean.setBookIssueId(result.getInt("book_issue_id"));
                    bean.setBookId(result.getInt("book_id"));
                    bean.setCustomerId(result.getInt("customer_id"));
                    bean.setDateOfIssued(result.getString("date_of_issued"));
                    bean.setDateOfReturn(result.getString("date_of_return"));
                    bean.setFine(result.getInt("fine"));
                    v.addElement(bean);
                    
                }
                return v;
            }finally{
                if(st!=null){st.close();}
                if(result!=null){result.close();}
            }
        }// getBookIssue End
        
        public static Vector getBookIssueViewSecond(int bookId)throws Exception{// yeha book Issue ki liye bana hai book ki data show ho bookIssue Frame me
            
            String query="select * from book where book_id="+bookId;
            System.out.println(query);
            
            Statement st=null;
            ResultSet result=null;
            Connection con=DBConnection.getConnection();
            
            try{
                st=con.createStatement();
                result=st.executeQuery(query);
                Vector v=new Vector();
                
                while(result.next()){
                    BookBean bean=new BookBean();
                    
                    bean.setBookId(result.getInt("book_id"));
                    bean.setBookName(result.getString("book_name"));
                    bean.setAuthorEditor(result.getString("author_editor"));
                    bean.setVolumeEdition(result.getString("volume_edition"));
                    bean.setQuantity(result.getInt("quantity"));
                    bean.setPrice(result.getInt("price"));
                    bean.setPurchaseFrom(result.getString("purchase_from"));
                    bean.setDateOfPurchase(result.getString("date_of_purchase"));
                    bean.setIsbNo(result.getString("isb_no"));
                    bean.setAcceessNo(result.getString("access_no"));
                    bean.setYearOfPublish(result.getString("year_of_publish"));
                    bean.setNumberOfPage(result.getInt("number_of_page"));
                    bean.setPublisherName(result.getString("publisher_name"));
                    v.addElement(bean);
                }
                return v;
            }finally{
                if(st!=null){st.close();}
                if(result!=null){result.close();}
            }
        }// BookView End
	
	
	public static int insertCustomer(String customerName,String gmail,String contact)throws Exception{// InsertCustomer  start
			
            String query="insert into customer(customer_name,gmail,contact)values('"+customerName+"', '"+gmail+"','"+contact+"')";
            System.out.println(query);

            Statement st=null;
            Connection con=DBConnection.getConnection();
            try{
               st=con.createStatement();
               int rows=st.executeUpdate(query);

               return rows;
            }
            finally{

               if(st!=null)st.close();
            }
	}// InsertCustomer End
        
        public static int insertBook(String bookName,String authorEditor,String volumeEdition,int quantity,int price,String purchaseFrom,String dateOfPurchase,String isbNo,String acceessNo,String yearOfPublish,int numberOfPage,String publisherName)throws Exception{
                
            String query="insert into book(book_name,author_editor,volume_edition,quantity,price,purchase_from,date_of_purchase,isb_no,access_no,year_of_publish,number_of_page,publisher_name)values('"+bookName+"','"+authorEditor+"','"+volumeEdition+"',"+quantity+","+price+",'"+purchaseFrom+"','"+dateOfPurchase+"','"+isbNo+"','"+acceessNo+"','"+yearOfPublish+"',"+numberOfPage+",'"+publisherName+"')";
            System.out.println(query);
            
            Statement st=null;
            Connection con=DBConnection.getConnection();
            
            try{
                st=con.createStatement();
                int rows=st.executeUpdate(query);
                return rows;
            }finally{
                if(st!=null)st.close();
            }
        }
        
   
        public static int insertBookIssue(int bookId,int customerId,String dateOfIssued,String dateOfReturn,int fine)throws Exception{
            
            String query="insert into book_issue(book_id,customer_id,date_of_issued,date_of_return,fine)values("+bookId+",'"+customerId+"','"+dateOfIssued+"','"+dateOfReturn+"',"+fine+")";
            System.out.println(query);
            
            Statement st=null;
            Connection con=DBConnection.getConnection();
            try{
                st=con.createStatement();
                int rows=st.executeUpdate(query);
                return rows;
            }finally{
                if(st!=null)st.close();
            }
        }


	public static int updateCustomer(int customerId,String customerName,String gmail,String contact)throws Exception{
   
            String query="update customer set customer_name= '"+customerName+"', gmail= '"+gmail+"', contact= '"+contact+"'  where customer_id= "+customerId;
            System.out.println(query);

            Statement st=null;
	    Connection con=DBConnection.getConnection();
            try{

               st=con.createStatement();
               int rows=st.executeUpdate(query);
               return rows;
            }
            finally{

                    if(st!=null){

                       st.close();
                    }
            }
	}
        
        
        public static int updateBook(int bookId,String bookName,String authorEditor,String volumeEdition,int quantity,int price,String purchaseFrom,String dateOfPurchase,String isbNo,String acceessNo,String yearOfPublish,int numberOfPage,String publisherName)throws Exception{
            
            String query="update book set book_name='"+bookName+"', author_editor='"+authorEditor+"', volume_edition='"+volumeEdition+"', quantity="+quantity+" ,price="+price+" ,purchase_from='"+purchaseFrom+"' ,date_of_purchase='"+dateOfPurchase+"' ,isb_no='"+isbNo+"' ,access_no='"+acceessNo+"' ,year_of_publish='"+yearOfPublish+"' ,number_of_page="+numberOfPage+" ,publisher_name='"+publisherName+"' where book_id= "+bookId;
            System.out.println(query);
            
            Statement st=null;
            Connection con=DBConnection.getConnection();
            try{
                st=con.createStatement();
                int rows=st.executeUpdate(query);
                return rows;
            }finally{
                if(st!=null){st.close();}
            }
            
        }
        public static int updateBookIssue(int bookIssueId,int bookId,int customerId,String dateOfIssued,String dateOfReturn,int fine)throws Exception{
            String query="update book_issue set book_id="+bookId+" ,customer_id="+customerId+" ,date_of_issued='"+dateOfIssued+"' ,date_of_return='"+dateOfReturn+"' ,fine="+fine+" where book_issue_id="+bookIssueId;
            System.out.println(query);
            
            Statement st=null;
            Connection con=DBConnection.getConnection();
            try{
                st=con.createStatement();
                int rows=st.executeUpdate(query);
                return rows;
            }finally{
                if(st!=null){st.close();}
            }
        }

	public static int deleteCustomer(int customerId)throws Exception{// deleteCustomer start
    
            String query="delete from customer where customer_id="+customerId;
            System.out.println(query);

            Statement st=null;
            Connection con=DBConnection.getConnection();
            try{

                    st=con.createStatement();
                    int rows=st.executeUpdate(query);

                    return rows;
            }
            finally{// finally start

                    if(st!=null){

                            st.close();
                    }
            }
	}// deleteCustomer End
        
        public static int deleteBook(int bookId)throws Exception{
            String query="delete from book where book_id="+bookId;
            System.out.println(query);

            Statement st=null;
            Connection con=DBConnection.getConnection();
            try{
                    st=con.createStatement();
                    int rows=st.executeUpdate(query);
                    return rows;
            }
            finally{// finally start
                if(st!=null){
                    st.close();
                }
            }
        }
        
        public static int deleteBookIssue(int bookIssueId)throws Exception{
            String query="delete from book_issue where book_issue_id="+bookIssueId;
            System.out.println(query);

            Statement st=null;
            Connection con=DBConnection.getConnection();
            try{
                    st=con.createStatement();
                    int rows=st.executeUpdate(query);
                    return rows;
            }
            finally{// finally start
                if(st!=null){
                    st.close();
                }
            }
        }
        
}
