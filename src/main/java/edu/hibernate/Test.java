package edu.hibernate;

import edu.hibernate.config.HibernateUtil;
import edu.hibernate.entity.Emp;
import edu.hibernate.service.EmpService;
import edu.hibernate.service.impl.EmpServiceImpl;
import org.hibernate.SessionFactory;

public class Test {
    static void main() {
        Emp e1=new Emp("amitava","kolkata");
        EmpService em=new EmpServiceImpl();
        //Emp saved=em.addEmp(e1);
        //IO.println("the emp with id "+saved.getId()+" has been saved...............");
        em.getAll().forEach(w->IO.println(w.getId()+" "+w.getName()+" "+w.getAddress()));

        IO.println("-----------------------");

        Emp binit=em.getAnEmp(1);
        IO.println(binit.getId()+" "+binit.getName()+" "+binit.getAddress());


        IO.println("-----------------------");


        Emp updated=em.updateEmp(1,new Emp("Vinit","TAMILNADU"));
        IO.println(binit.getId()+" "+binit.getName()+" "+binit.getAddress());

        IO.println("-----------------------");



        IO.println(em.deleteEmp(2));











    }
}
