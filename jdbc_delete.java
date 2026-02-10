import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc_delete {
    public static void main(String[] args)throws Exception {
        String url = "jdbc:mysql://localhost:3306/project";
        String username = "root";
        String password = "chetu";
        String sql = "delete from student where id=?";
        Connection con = DriverManager.getConnection(url, username, password);
        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1,2);
        int n= st.executeUpdate();
        System.out.println(n + " deleted successfully");

    }
}
