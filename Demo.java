import java.sql.*;

public class Demo {
  public static void main(String[] args) {
    try {
   
      Class.forName("com.mysql.cj.jdbc.Driver");

 
      Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/company", "root", "password");

     
      Statement stmt = con.createStatement();


      ResultSet rs = stmt.executeQuery("SELECT * FROM employees");


      while (rs.next()) {
        System.out.println(rs.getString("name"));
      }
      
      con.close();
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}