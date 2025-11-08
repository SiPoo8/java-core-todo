import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/todo_app";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";


//    static {
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//        } catch (ClassNotFoundException e) {
//            System.out.println("Driver not found");
//            e.printStackTrace();
//        }
//    }


    public static Connection getConnection()  {
        Connection connection = null;
        try{
        connection = DriverManager.getConnection(URL,USER,PASSWORD);
        }catch (SQLException e){
            System.out.println("SQL Error");
            e.printStackTrace();
        }
        return connection;
    }





//    public static void main(String[] args) {
//        Connection conn = getConnection();
//        if (conn != null) {
//            System.out.println("✅ Connected to database successfully!");
//            try {
//                conn.close();
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        } else {
//            System.out.println("❌ Connection failed.");
//        }
//    }
//




}
