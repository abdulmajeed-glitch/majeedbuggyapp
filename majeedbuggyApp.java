import java.io.FileInputStream;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Random;

public class BuggyApp {

    public String password = "P@ssw0rd123";           // hard-coded credential + public field
    private static final String DB_URL = "jdbc:mysql://localhost:3306/test";

    // Vulnerability: SQL injection
    public ResultSet findUser(String username) throws Exception {
        Connection conn = DriverManager.getConnection(DB_URL, "root", "root123");
        Statement stmt = conn.createStatement();
        return stmt.executeQuery("SELECT * FROM users WHERE name = '" + username + "'");
        // Bug: connection and statement are never closed
    }

    // Vulnerability: weak hash algorithm
    public byte[] hash(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        return md.digest(input.getBytes());
    }

    // Vulnerability: predictable random
    public int generateToken() {
        return new Random().nextInt();
    }

    // Bug: string comparison with ==
    public boolean isAdmin(String role) {
        return role == "admin";
    }

    // Bug: possible null pointer dereference
    public int length(String text) {
        String value = null;
        if (text != null) {
            value = text;
        }
        return value.length();
    }

    // Bug: resource leak
    public int readFirstByte(String path) throws Exception {
        FileInputStream in = new FileInputStream(path);
        return in.read();
    }

    // Bug: return value ignored
    public void trim(String s) {
        s.trim();
        s.toUpperCase();
    }

    // Bug: infinite loop
    public void loopForever() {
        int i = 0;
        while (i < 10) {
            System.out.println("running");
        }
    }

    // Code smell: too many nested conditions and duplicated literals
    public String describe(int n) {
        if (n > 0) {
            if (n > 10) {
                if (n > 100) {
                    if (n > 1000) {
                        return "very big number";
                    } else {
                        return "big number";
                    }
                } else {
                    return "medium number";
                }
            } else {
                return "small number";
            }
        } else {
            return "very big number";
        }
    }

    // Code smell: empty catch, unused variable, commented-out code
    public void process() {
        int unused = 42;
        try {
            Thread.sleep(100);
        } catch (Exception e) {
        }
        // System.out.println("old debug line");
        // int x = 10;
    }
}
