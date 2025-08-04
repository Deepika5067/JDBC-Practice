import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Jdb{
      private static final String DB_URL = "jdbc:mysql://localhost:3306/dtb";
      private static final String USER = "root";
      private static final String PASS = "Dp@21";
      public static void main(String[] args){
            String insertSql = "INSERT INTO Employee(name,salary)VALUES (?,?)";
            String selectSql = "SELECT id,name,salary FROM Employee";
            try(
                  Connection conn = DriverManager.getConnection(DB_URL,USER,PASS);
            PreparedStatement insertstmt = conn.prepareStatement(insertSql);
            ){
                  System.out.println("------Executing INSERT operation-----");
                  insertstmt.setString(1,"John Doe");
                  insertstmt.setDouble(2,50000.00);
                  int rowsAffected = insertstmt.executeUpdate();
                  System.out.println(rowsAffected+"row(s) inserted successfully.");
                  insertstmt.setString(1,"Jane Smith");
                  insertstmt.setDouble(2,65000.00);
                  rowsAffected = insertstmt.executeUpdate();
                  System.out.println(rowsAffected+"row(s) inserted successfully.");

                  System.out.println("\n---------Executing SELECT operation----------");
                  try( 
                  PreparedStatement selectstmt = conn.prepareStatement(selectSql);
                   ResultSet rs = selectstmt.executeQuery();
                   )
                   {
                        System.out.println("Employee Data");
                        System.out.println("------------------------");
                        while(rs.next()){
                              int id = rs.getInt("id");
                              String name = rs.getString("name");
                              double salary = rs.getDouble("salary");
                              System.out.printf("ID : %d , Name : %s , Salary : $%.2f%n",id,name,salary);
                        }
                   }
                  }
                   catch(SQLException e){
                        System.err.println("SQL Exception occured"+e.getMessage());
                        e.printStackTrace();
                   }
            }
      }

