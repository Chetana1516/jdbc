import java.sql.*;

public class jdbc_Update {
    static void main(String[] args) throws Exception{
    String url="jdbc:mysql://localhost:3306/project";
    String username ="root";
    String password="chetu";
    String sql="update student set name=?,age=? where id = 3";
    Connection con= DriverManager.getConnection(url,username,password);
    PreparedStatement st= con.prepareStatement(sql);
    st.setString(1,"krishna");
    st.setInt(2,25);
      int  n=st.executeUpdate();
        System.out.println(n+" update successfully");
        st.close();
}
}


