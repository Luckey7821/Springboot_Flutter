package com.spring.dao;

import java.util.List;

import javax.persistence.*;
import javax.transaction.Transactional;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.spring.model.Login;



@Repository("userDAO")
@Transactional
public class LoginDao {
	
	   @Autowired
	   private EntityManager entityManager;
	   
	   
	   	private Session getSession() {
	   		return entityManager.unwrap(Session.class);	   		
	   	}
	    
	
	public Login getByUsername(Login user) {
		System.out.println(user.getUsername());
//		String hql = "FROM User E WHERE E.username = :uname";
//		Query q =  getSession().createQuery(hql);
//		q.setParameter("uname", user.getUsername());
//		List<User> users = q.getResultList();
		
		String sql = "from User where username = '" + user.getUsername() + "'";
	    List<Login> users = getSession().createQuery(sql).list();
		return users.get(0);
	}
}
