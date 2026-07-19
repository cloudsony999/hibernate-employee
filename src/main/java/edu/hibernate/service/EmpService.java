package edu.hibernate.service;

import edu.hibernate.entity.Emp;

import java.util.List;

public interface EmpService {
    Emp addEmp(Emp emp);
       List<Emp> getAll();
       Emp getAnEmp(int id);
       Emp updateEmp(int id,Emp empnew);
       String deleteEmp(int id);
}
