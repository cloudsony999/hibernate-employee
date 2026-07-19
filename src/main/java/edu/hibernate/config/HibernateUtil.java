package edu.hibernate.config;

import edu.hibernate.entity.Emp;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    public static  SessionFactory getSessionFactory() {

        if (sessionFactory == null) {
            Configuration c=new Configuration();
            Properties settings = new Properties();
            settings.put(Environment.JAKARTA_JDBC_DRIVER, "oracle.jdbc.OracleDriver");
            settings.put(Environment.JAKARTA_JDBC_URL, "jdbc:oracle:thin:@localhost:1521:FREE");
            settings.put(Environment.JAKARTA_JDBC_USER, "c##scott");
            settings.put(Environment.JAKARTA_JDBC_PASSWORD, "tiger");
            settings.put(Environment.SHOW_SQL, "true");
            settings.put(Environment.HBM2DDL_AUTO, "update");
            c.setProperties(settings);
            c.addAnnotatedClass(Emp.class);
            IO.println("---------------config is over-----------------"+c);
            sessionFactory=c.buildSessionFactory();
            return  sessionFactory;
        }
        else {
            return sessionFactory;
        }
    }
}

