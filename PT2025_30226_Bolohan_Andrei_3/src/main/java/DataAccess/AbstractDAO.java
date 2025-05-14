package DataAccess;

import java.lang.reflect.*;
import java.sql.*;
import java.util.*;
import Connection.ConnectionFactory;

/**
 * Abstract Data Access Object (DAO) class that provides generic CRUD operations for any model class.
 *
 * @param <T> the type of the model class
 */

public abstract class AbstractDAO<T> {
    private final Class<T> type;

    /**
     * Constructor that initializes the type of the model class.
     */

    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * Finds all instances of the model class in the database.
     *
     * @return a list of all instances of the model class
     */

    public List<T> findAll() {
        List<T> list = new ArrayList<>();
        String query = "SELECT * FROM " + type.getSimpleName();
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                T instance = type.getDeclaredConstructor().newInstance();
                for (Field field : type.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object value = resultSet.getObject(field.getName());
                    field.set(instance, value);
                }
                list.add(instance);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Finds an instance of the model class by its ID.
     *
     * @param id the ID of the instance to find
     * @return the instance of the model class with the specified ID, or null if not found
     */

    public T findById(int id) {
        T instance = null;
        String query = "SELECT * FROM " + type.getSimpleName() + " WHERE id = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                instance = type.getDeclaredConstructor().newInstance();
                for (Field field : type.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object value = resultSet.getObject(field.getName());
                    field.set(instance, value);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return instance;
    }

    /**
     * Inserts a new instance of the model class into the database.
     *
     * @param t the instance to insert
     */

    public void insert(T t) {
        StringBuilder query = new StringBuilder("INSERT INTO `");
        query.append(type.getSimpleName()).append("` (");
        Field[] fields = type.getDeclaredFields();
        for (int i = 1; i < fields.length; i++) {
            query.append(fields[i].getName());
            if (i < fields.length - 1) {
                query.append(", ");
            }
        }
        query.append(") VALUES (");
        for (int i = 1; i < fields.length; i++) {
            query.append("?");
            if (i < fields.length - 1) {
                query.append(", ");
            }
        }
        query.append(")");

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query.toString())) {
            for (int i = 1; i < fields.length; i++) {
                fields[i].setAccessible(true);
                statement.setObject(i, fields[i].get(t));
            }
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates an existing instance of the model class in the database.
     *
     * @param t the instance to update
     */

    public void update(T t) {
        StringBuilder query = new StringBuilder("UPDATE ");
        query.append(type.getSimpleName()).append(" SET ");
        Field[] fields = type.getDeclaredFields();
        for (int i = 1; i < fields.length; i++) {
            query.append(fields[i].getName()).append(" = ?");
            if (i < fields.length - 1) {
                query.append(", ");
            }
        }
        query.append(" WHERE id = ?");

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query.toString())) {
            for (int i = 1; i < fields.length; i++) {
                fields[i].setAccessible(true);
                statement.setObject(i, fields[i].get(t));
            }
            Field idField = fields[0];
            idField.setAccessible(true);
            statement.setObject(fields.length, idField.get(t));
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Deletes an instance of the model class from the database by its ID.
     *
     * @param id the ID of the instance to delete
     */

    public void delete(int id) {
        String query = "DELETE FROM " + type.getSimpleName() + " WHERE id = ?";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}