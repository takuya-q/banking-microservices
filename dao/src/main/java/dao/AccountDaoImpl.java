package dao;

import utils.HibernateSessionFactoryUtil;
import models.Account;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Optional;

public class AccountDaoImpl implements AccountDao {
    @Override
    public void save(Account account) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(account);
            transaction.commit();
        }
    }

    @Override
    public void update(Account account) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.merge(session);
            transaction.commit();
        }
    }

    @Override
    public Optional<Account> findById(Long id) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Account account = session.get(Account.class, id);
            return Optional.ofNullable(account);
        }
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Query<Account> query = session.createQuery
                    ("FROM Account WHERE accountNumber =:accountNumber", Account.class);
            query.setParameter("accountNumber", accountNumber);
            return query.uniqueResultOptional();
        }
    }
}
