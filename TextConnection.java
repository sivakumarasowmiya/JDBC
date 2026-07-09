package connection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TextConnection {
    private static String query;

	public static void main (String[]args) {
    	String url="jdbc:mysql://localhost:3306/studentdb";
    	String user="root";
    	String password="2005";
    	try {
    		Connection con=(Connection) DriverManager.getConnection(url,user,password);
    	    String sql ="UPDATE student set age=? where ID=?";
    		PreparedStatement pst=con.prepareStatement(query);
    		pst.setInt(1, 5);
    		pst.setInt(2, 4);
    		int row =pst.executeUpdate();
    		System.out.println(row);
    		
    	    con.close();
    	    
       }
       catch(SQLException e){
    	   System.out.println("Connection failed"+ e.getMessage());
       }
    	   
       }

}
