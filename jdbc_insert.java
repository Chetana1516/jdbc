import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc_insert {
    static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/project";
        String username = "root";
        String password = "chetu";
        String sql = "insert into student (id,name,age) values(?,?,?)";
        Connection con = DriverManager.getConnection(url, username, password);
        PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1, 4);
            st.setString(2, "sudeep");
            st.setInt(3, 24);
            int n = st.executeUpdate();
        System.out.println(n+" inserted successfully");
        st.close();
    }
}




