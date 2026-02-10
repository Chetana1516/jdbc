import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class jdbc_company1 {
    public static void main(String[] args)throws Exception {
        String url="jdbc:mysql://localhost:3306/company1";
        String username= "root";
        String password ="chetu";
        String sql ="SELECT * FROM employee WHERE department = 'IT'";
        Connection con= DriverManager.getConnection(url,username,password);
        Statement st=con. createStatement();
        ResultSet rs=st.executeQuery(sql);
        rs.next();
        String name =rs.getString(1);
        System.out.println(name);
        st.close();

    }
}
