package com.telusko.JpaDemo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Alien a=new Alien();
    	a.setAid(9);
    	a.setAname("Maria");
    	a.setTech("Hardware");
    	EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-example");
    	
    	EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
    	em.persist(a);
    	em.getTransaction().commit();
    	System.out.println(a);
          
    }
}

