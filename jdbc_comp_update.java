import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc_comp_update {
    public static void main(String[] args)throws Exception {
        String url="jdbc:mysql://localhost:3306/company1";
        String username= "root";
        String password ="chetu";
        String sql = "UPDATE employee SET emp_name=?, salary=? WHERE emp_id=?";

        Connection con= DriverManager.getConnection(url,username,password);
        PreparedStatement st= con.prepareStatement(sql);
        st.setString(1,"jhanu");
        st.setInt(2,10000);
        st.setInt(3,2);
        int n=st.executeUpdate();
        System.out.println(n+" update successfully");
        st.close();

    }
}
