
    package util;

    import java.sql.Connection;
    import java.sql.DriverManager;
    import java.sql.SQLException;

    public class dbconnection {

        private static Connection con;
        
        public static Connection getconnection() throws ClassNotFoundException, SQLException
        {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/billingsystem","postgres","2024");
            return con;
        }
    }

