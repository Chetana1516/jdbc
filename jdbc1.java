import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class jdbc1
{
    public static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/project";
        String username ="root";
        String password="chetu";
        String sql="select name from student where id=2";
        Connection con= DriverManager.getConnection(url,username,password); // connection it is a interface v cant create a obj so v took inbulid class drivermanager (it ia same package)in that inbuild class to get getconnection so tht v can fecth the data
        Statement st= con.createStatement();  // con it is an object
        ResultSet rs=st.executeQuery(sql); // resultset is a inbulid class to store the data
         rs.next();  // to go for next line
        String name =rs.getString(1); // storing a variable in string name
        System.out.println(name); // it ll give output has name
        st.close();

    }
}
