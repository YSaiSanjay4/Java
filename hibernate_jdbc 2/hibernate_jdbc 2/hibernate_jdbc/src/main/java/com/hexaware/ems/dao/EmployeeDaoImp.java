package com.hexaware.ems.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.hexaware.ems.entity.Employee;
import com.wipro.hibernate_jdbc.HibernateUtil;

@Repository
public class EmployeeDaoImp implements IEmployeeDao {

	SessionFactory sessionFactory;

	public EmployeeDaoImp() {
		sessionFactory = HibernateUtil.getSessionFactory();
	}

	@Override
	public int addEmp(Employee emp) {

	    int count = 0;

	    Session session = sessionFactory.openSession();
	    Transaction tx = session.beginTransaction();

	    session.save(emp);

	    tx.commit();
	    session.close();

	    count = 1;

	    return count;
	}

	@Override
	public int updateEmployee(Employee emp) {

	    int result = 0;

	    Session session = sessionFactory.openSession();
	    Transaction tx = session.beginTransaction();
	    session.update(emp);
	    tx.commit();
	    result = 1;
	    return result;
	}
	@Override
	public int deleteByEid(int eid) {

	    int result = 0;

	    Session session = sessionFactory.openSession();
	    Transaction tx = session.beginTransaction();

	    Employee emp = session.get(Employee.class, eid);

	        if (emp != null) {
	            session.delete(emp);
	            tx.commit();
	            result = 1;
	        }
	    return result;
	    
	}
	@Override
	public Employee getByEid(int eid) {

	    Session session = sessionFactory.openSession();
	    Employee emp = session.get(Employee.class, eid);
	    return emp;
	}

	@Override
	public List<Employee> getAllEmployees() {

	    Session session = sessionFactory.openSession();
	    List<Employee> list = session.createQuery("from Employee", Employee.class).list();
	    return list;
	}


}
