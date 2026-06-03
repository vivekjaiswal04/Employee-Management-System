package com.app.util;

import java.util.function.Consumer;
import java.util.function.Function;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import hibernateUtil.HibernateUtil;

/**
 * Centralises Hibernate session and transaction lifecycle so that
 * every caller gets consistent open / commit / rollback / close
 * behaviour without duplicating boilerplate code.
 */
public class SessionManager {

    private static final SessionFactory SESSION_FACTORY = HibernateUtil.getSessionFactory();

    /**
     * Opens a session, begins a transaction, executes the given action,
     * commits and closes.  Rolls back on any exception.
     */
    public static void executeInTransaction(Consumer<Session> action) {
        Transaction tx = null;
        try (Session session = SESSION_FACTORY.openSession()) {
            tx = session.beginTransaction();
            action.accept(session);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }

    /**
     * Opens a read-only session, executes the given function and returns
     * its result.  No transaction is started.
     */
    public static <T> T executeWithResult(Function<Session, T> action) {
        try (Session session = SESSION_FACTORY.openSession()) {
            return action.apply(session);
        }
    }

    /**
     * Shuts down the underlying SessionFactory.
     * Call once at application exit.
     */
    public static void shutdown() {
        if (SESSION_FACTORY != null && SESSION_FACTORY.isOpen()) {
            SESSION_FACTORY.close();
        }
    }
}
