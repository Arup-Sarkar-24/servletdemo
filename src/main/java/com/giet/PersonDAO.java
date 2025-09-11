package com.giet;

import java.sql.*;
import java.util.*;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

public class PersonDAO {
    private DataSource dataSource;

    public PersonDAO() {
        try {
            Context initContext = new InitialContext();
            Context envContext = (Context) initContext.lookup("java:comp/env");
            dataSource = (DataSource) envContext.lookup("jdbc/mydb");
        } catch (Exception e) {
            throw new RuntimeException("DB Pool init failed!", e);
        }
    }

    private Connection getConnection() throws Exception {
        return dataSource.getConnection();
    }

    // INSERT
    public void insertPerson(Person p) {
        try (Connection con = getConnection()) {
            Statement st = con.createStatement();
            String createSQL =
                    "CREATE TABLE IF NOT EXISTS person ("
                  + "    sl INT AUTO_INCREMENT PRIMARY KEY,"
                  + "    name VARCHAR(255),"
                  + "    address VARCHAR(255),"
                  + "    email VARCHAR(100),"
                  + "    age INT(3),"
                  + "    gender VARCHAR(10),"
                  + "    phone VARCHAR(15)"
                  + ")";
            st.executeUpdate(createSQL);

            String sql = "INSERT INTO person(name, age, address, gender, email, phone) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getAddress());
            ps.setString(4, p.getGender());
            ps.setString(5, p.getEmail());
            ps.setString(6, p.getPhone());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT ALL
    public List<Person> getAllPersons() {
        List<Person> list = new ArrayList<>();
        try (Connection con = getConnection()) {
            String sql = "SELECT * FROM person";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Person p = new Person(
                    rs.getInt("sl"),        // ✅ fixed: include primary key
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("address"),
                    rs.getString("gender"),
                    rs.getString("email"),
                    rs.getString("phone")
                );
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // SELECT ONE
    public Person getPersonById(int sl) {
        Person p = null;
        try (Connection con = getConnection()) {
            String sql = "SELECT * FROM person WHERE sl=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, sl);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Person(
                    rs.getInt("sl"),        // ✅ fixed
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("address"),
                    rs.getString("gender"),
                    rs.getString("email"),
                    rs.getString("phone")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    // UPDATE
    public void updatePerson(Person p, int sl) {
        try (Connection con = getConnection()) {
            String sql = "UPDATE person SET name=?, age=?, address=?, gender=?, email=?, phone=? WHERE sl=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getAddress());
            ps.setString(4, p.getGender());
            ps.setString(5, p.getEmail());
            ps.setString(6, p.getPhone());
            ps.setInt(7, sl);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deletePerson(int sl) {
        try (Connection con = getConnection()) {
            String sql = "DELETE FROM person WHERE sl=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, sl);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
