package edu.hibernate.service.impl;

import edu.hibernate.config.HibernateUtil;
import edu.hibernate.entity.Emp;
import edu.hibernate.service.EmpService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class EmpServiceImpl implements EmpService {

    private static SessionFactory sessionFactory;
    static
    {
        sessionFactory= HibernateUtil.getSessionFactory();
    }

    @Override
    public Emp addEmp(Emp emp) {
        Session session=sessionFactory.openSession();
        Transaction tr=session.beginTransaction();
        session.persist(emp);
        tr.commit();
        session.close();
        return emp;
    }

    @Override
    public List<Emp> getAll() {
        Session session=sessionFactory.openSession();
       List<Emp> le= session.createQuery("from Emp ", Emp.class).list();
      return le;
    }

    @Override
    public Emp getAnEmp(int id) {
        Session session=sessionFactory.openSession();
        return session.find(Emp.class, id);
    }

    @Override
    public Emp updateEmp(int id, Emp empnew) {
        Session session=sessionFactory.openSession();
        Transaction tr=session.beginTransaction();
        Emp emp= session.find(Emp.class, id);
        if(emp!=null)
        {
            emp.setName(empnew.getName());
            emp.setAddress(empnew.getAddress());
            session.merge(emp);
            tr.commit();
        }
        session.close();
        return emp;
    }

    @Override
    public String deleteEmp(int id) {
        Session session=sessionFactory.openSession();
        Transaction tr=session.beginTransaction();
        Emp emp= session.find(Emp.class, id);
        if(emp!=null)
        {
            session.remove(emp);
            tr.commit();
        }
        session.close();
        return "Employee deleted successfully";
    }

}
