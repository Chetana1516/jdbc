import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc_multi {

        static void main(String[] args) throws Exception {
            String url = "jdbc:mysql://localhost:3306/project";
            String username = "root";
            String password = "chetu";
            String sql = "insert into student (id,name,age) values(?,?,?)";
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement st = con.prepareStatement(sql);
            int[] id={1,2,3};
            String[] name={"Chethana","chethu","chetu"};
            int[] age={15,16,17};
            for(int i=0;i< id.length;i++) {
                st.setInt(1, id[i]);
                st.setString(2, name[i]);
                st.setInt(3, age[i]);
                int n = st.executeUpdate();
            }
            System.out.println(" inserted successfully");
            st.close();
        }
    }

