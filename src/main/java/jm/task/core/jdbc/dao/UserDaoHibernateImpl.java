package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class UserDaoHibernateImpl implements UserDao {
    private SessionFactory sessionFactory = Util.getSessionFactory();
    public UserDaoHibernateImpl() {

    }


    @Override
    public void createUsersTable() {
String sql ="CREATE TABLE IF NOT EXISTS users (" +
        "id BIGSERIAL PRIMARY KEY, " +
        "name VARCHAR(50), "+
        "lastName VARCHAR(50), "+
        "age SMALLINT)";
try (Session session = sessionFactory.openSession()) {
    Transaction transaction = session.beginTransaction();
    session.createNativeQuery(sql).executeUpdate();
    transaction.commit();
    System.out.println("Tablica users yspeshno sozdana(Hibernate)");
} catch (Exception e) {
    throw new RuntimeException("Oshibka sozdaniya table users", e);
}
    }

    @Override
    public void dropUsersTable() {
String sql ="DROP TABLE users";
try (Session session = sessionFactory.openSession()) {
    Transaction transaction = session.beginTransaction();
    session.createNativeQuery(sql).executeUpdate();
    transaction.commit();
    System.out.println("Tablica users yspeshno ydalena(Hibernate)");
} catch (Exception e) {
    throw new RuntimeException("Oshibka ydaleniya table users", e);
}
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
User user = new User(name, lastName, age);
try (Session session = sessionFactory.openSession()) {
    Transaction transaction = session.beginTransaction();
    session.save(user);
    transaction.commit();
    System.out.println("User: " + name + " dobavlen v bazy(Hibernate)");
} catch (Exception e) {
    throw new RuntimeException("Oshibka pri save User", e);
}
    }

    @Override
    public void removeUserById(long id) {
try (Session session = sessionFactory.openSession()) {
    Transaction transaction = session.beginTransaction();
    User user =session.get(User.class, id);
    if(user != null) {
        session.delete(user);
        System.out.println("User: " + id + "ydalen iz bazy(Hibernate)");
    } transaction.commit();
} catch (Exception e) {
    throw new RuntimeException("Oshibka pri delete User", e);
}
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            users = session.createQuery("FROM User", User.class).list();
            transaction.commit();
        }catch (Exception e) {
            throw new RuntimeException("Oshibka pri polychenii spiska users", e);
        }
        return users;
    }

    @Override
    public void cleanUsersTable() {
try (Session session = sessionFactory.openSession()) {
    Transaction transaction = session.beginTransaction();
    session.createNativeQuery("DELETE FROM users").executeUpdate();
    transaction.commit();
    System.out.println("Tablica users yspeshno ochishena(Hibernate)");
} catch (Exception e) {
    throw new RuntimeException("Oshibka pri ochistke table users", e);
}
    }
}
