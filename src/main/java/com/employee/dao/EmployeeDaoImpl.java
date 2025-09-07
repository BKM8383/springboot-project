package com.employee.dao;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.employee.model.Employee;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

    private final SessionFactory sessionFactory;

    public EmployeeDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public Employee save(Employee employee) {
        getCurrentSession().persist(employee);
        return employee;
    }

    @Override
    public Optional<Employee> findById(Integer id) {
        return Optional.ofNullable(getCurrentSession().get(Employee.class, id));
    }

    @Override
    public Optional<Employee> findByClientIdAndEmpCode(Integer clientId, String empCode) {
        String hql = "FROM Employee e WHERE e.clientId = :clientId AND e.empIdCode = :code";
        Query<Employee> q = getCurrentSession().createQuery(hql, Employee.class);
        q.setParameter("clientId", clientId);
        q.setParameter("code", empCode);
        return q.uniqueResultOptional();
    }

    @Override
    public List<Employee> findByClientId(Integer clientId, int page, int size) {
        String hql = "FROM Employee e WHERE e.clientId = :clientId ORDER BY e.id";
        Query<Employee> q = getCurrentSession().createQuery(hql, Employee.class);
        q.setParameter("clientId", clientId);
        q.setFirstResult(page * size);
        q.setMaxResults(size);
        return q.list();
    }

    @Override
    public List<Employee> findByClientIdAndDesignation(Integer clientId, String designation, int page, int size) {
        String hql = "FROM Employee e WHERE e.clientId = :clientId AND e.designation = :designation ORDER BY e.id";
        Query<Employee> q = getCurrentSession().createQuery(hql, Employee.class);
        q.setParameter("clientId", clientId);
        q.setParameter("designation", designation);
        q.setFirstResult(page * size);
        q.setMaxResults(size);
        return q.list();
    }

    @Override
    public Optional<Employee> findByDesignation(String designation) {
        String hql = "FROM Employee e WHERE e.designation = :designation";
        Query<Employee> q = getCurrentSession().createQuery(hql, Employee.class);
        q.setParameter("designation", designation);
        return q.uniqueResultOptional();
    }

    @Override
    public long countByClientId(Integer clientId) {
        String hql = "SELECT count(e.id) FROM Employee e WHERE e.clientId = :clientId";
        return getCurrentSession().createQuery(hql, Long.class)
                .setParameter("clientId", clientId)
                .uniqueResult();
    }
}
