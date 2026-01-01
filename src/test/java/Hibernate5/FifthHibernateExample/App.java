package Hibernate5.FifthHibernateExample;
import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	
    	
        //step 1:load the configuration file
       Configuration configure=new Configuration();
       configure.configure("hibernate.cfg.xml");
        //step 2:create a Session Factory
       SessionFactory sessionFactory=configure.buildSessionFactory();
       
        
        
        //step 3:Open a Session
       Session session=sessionFactory.openSession();
        //step 4:Begin Transaction
       Transaction transaction=session.beginTransaction();
       
        //step 5:Perform Operation
        System.out.println("enter id");
        int id=sc.nextInt();
        NewStudent ns=session.get(NewStudent.class, id);
        if(ns!=null) {
        	session.remove(ns);
        	System.out.println("deleted successfully");
        }else {
        	System.out.println("deleted unsuccessfully");
        }
        //step 6:Commit Transaction
       transaction.commit();
        //step 7:Close Session and SessionFactory
       session.close();
       sessionFactory.close();
    }
}
