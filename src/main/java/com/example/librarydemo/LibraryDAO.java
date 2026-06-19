package com.example.librarydemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class LibraryDAO {

    private SessionFactory sessionFactory;

    public LibraryDAO() {
        sessionFactory = Utility.getFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    public void save(Library b) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(b);

        tx.commit();
        session.close();
    }

    public Library findById(int id) {

        Session session = getSession();

        Library book = session.get(Library.class, id);

        session.close();

        return book;
    }

    public List<Library> findAll() {

        Session session = getSession();

        List<Library> books =
                session.createQuery("from Library", Library.class).list();

        session.close();

        return books;
    }

    public void update(Library b) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.merge(b);

        tx.commit();
        session.close();
    }

    public void delete(int id) {

        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Library book = session.get(Library.class, id);

        if (book != null) {
            session.remove(book);
        }

        tx.commit();
        session.close();
    }
}