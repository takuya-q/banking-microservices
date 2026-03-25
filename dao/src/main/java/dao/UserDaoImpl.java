package dao;

import org.hibernate.query.Query;
import utils.HibernateSessionFactoryUtil;
import models.User;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class UserDaoImpl implements UserDao {
    @Override
    public void save(User user) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(user);
            transaction.commit();
        }
    }

    @Override
    public void update(User user) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.merge(user);
            transaction.commit();
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery
                    ("FROM User u LEFT JOIN FETCH u.friendsList WHERE u.id = :id", User.class);
            query.setParameter("id", id);
            return query.uniqueResultOptional();
        }
    }

    @Override
    public Set<User> findFriendsByUserId(Long userId) {
        try (Session session = HibernateSessionFactoryUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery("FROM User u LEFT JOIN FETCH u.friendsList WHERE u.id = :userId", User.class);
            query.setParameter("userId", userId);
            User user = query.uniqueResult();
            return user != null ? new HashSet<>(user.getFriendsList()) : Collections.emptySet();
        }
    }
}
