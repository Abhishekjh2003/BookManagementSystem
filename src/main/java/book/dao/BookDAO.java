package book.dao;

import java.util.List;

import book.dto.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class BookDAO {


	
	public void add(Book book) {
		EntityManagerFactory EMF=Persistence.createEntityManagerFactory("dev");
		EntityManager EM=EMF.createEntityManager();
		EntityTransaction ET=EM.getTransaction();
		ET.begin();
		EM.persist(book);
		ET.commit();
	}
	
	public Book fetchById(int id) {
		EntityManagerFactory EMF=Persistence.createEntityManagerFactory("dev");
		EntityManager EM=EMF.createEntityManager();
		EntityTransaction ET=EM.getTransaction();
		ET.begin();
		Book book=EM.find(Book.class, id);
		ET.commit();
		return book;	
	}
	
	public void deleteById(int id) {
		EntityManagerFactory EMF=Persistence.createEntityManagerFactory("dev");
		EntityManager EM=EMF.createEntityManager();
		EntityTransaction ET=EM.getTransaction();
		ET.begin();
		Book book=EM.find(Book.class, id);
		if(book!=null) {
		EM.remove(book);
		ET.commit();
			
		}
	}
	
	public List<Book> fetchAll() {
		EntityManagerFactory EMF=Persistence.createEntityManagerFactory("dev");
		EntityManager EM=EMF.createEntityManager();
		EntityTransaction ET=EM.getTransaction();
		ET.begin();
		Query q=EM.createQuery("select data from Book data");
		List<Book> list=q.getResultList();
		ET.commit();
		return list;	
	}
	
	public String deleteAll() {
		EntityManagerFactory EMF=Persistence.createEntityManagerFactory("dev");
		EntityManager EM=EMF.createEntityManager();
		EntityTransaction ET=EM.getTransaction();
		ET.begin();
		Query q=EM.createQuery("select data from Book data");
		List<Book> list=q.getResultList();
		if(list.isEmpty())
		{return "No books present to delete";
		
		}
		else {
		for(Book  book : list) {
			EM.remove(book);
		}
		ET.commit();
		return "books deleted";
		}
	}
	
	public void updateById(Book book) {
		EntityManagerFactory EMF=Persistence.createEntityManagerFactory("dev");
		EntityManager EM=EMF.createEntityManager();
		EntityTransaction ET=EM.getTransaction();
		ET.begin();
		EM.merge(book);
		ET.commit();
	}
}
