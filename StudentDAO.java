
    
import java.sql.*;
import java.util.*;

public class StudentDAO {
    private static final String URL = "jdbc:sqlite:students.db";

    public StudentDAO() throws SQLException {
        try (Connection c = DriverManager.getConnection(URL);
             Statement s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, " +
                "email TEXT, major TEXT, gpa REAL)");
        }
    }

    public void add(Student st) throws SQLException {
        String sql = "INSERT INTO students(name,email,major,gpa) VALUES(?,?,?,?)";
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, st.getName()); p.setString(2, st.getEmail());
            p.setString(3, st.getMajor()); p.setDouble(4, st.getGpa());
            p.executeUpdate();
        }
    }

    public boolean delete(int id) throws SQLException {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement p = c.prepareStatement("DELETE FROM students WHERE id=?")) {
            p.setInt(1, id);
            return p.executeUpdate() > 0;
        }
    }

    public List<Student> search(String name) throws SQLException {
        return query("SELECT * FROM students WHERE name LIKE ?", "%" + name + "%");
    }

    public List<Student> getAll() throws SQLException {
        return query("SELECT * FROM students", null);
    }

    private List<Student> query(String sql, String param) throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement p = c.prepareStatement(sql)) {
            if (param != null) p.setString(1, param);
            ResultSet r = p.executeQuery();
            while (r.next())
                list.add(new Student(r.getInt("id"), r.getString("name"),
                    r.getString("email"), r.getString("major"), r.getDouble("gpa")));
        }
        return list;
    }
}