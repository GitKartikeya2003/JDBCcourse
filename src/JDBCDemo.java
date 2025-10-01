import java.sql.*;  //1
public class JDBCDemo {
    //Here how CRUD operations works
    public static void main(String[] args) throws Exception{

        /* Steps---->
        1->import package
        2->load and register
        3->create connection
        4->create statement
        5->execute statement
        6->process the result
        7->close
         */

        String url = "jdbc:postgresql://localhost:5432/demo";  //"jdbc:(which database using)://(server here localhost):(port no)/(DatabaseName)"
        String uname ="postgres";
        String pass = "Kartikeya1@";

       // CRUD operations (Create, Read , Update , Delete)

        //---------for getting particular student----------------(Read)
        String query = "select student.sname from student where sid =1";

        Class.forName("org.postgresql.Driver"); //2 this is optional
        Connection con =DriverManager.getConnection(url,uname,pass);      //3
        Statement st =con.createStatement();                             //4
        ResultSet rs = st.executeQuery(query);                           //5
        rs.next();
        String name = rs.getString("sname");
        System.out.println("Name of the student is "+name);
       con.close();                                                     //7
        System.out.println("Connection Closed");





        //---------to fetch all students and their details--------------- (Read)
        String query_fetchall="select * from student";

        Connection con1= DriverManager.getConnection(url,uname,pass);
        Statement st1=con1.createStatement();
        ResultSet rs1 = st1.executeQuery(query_fetchall);

        while(rs1.next()){
            System.out.println(rs1.getInt("sid")+" "+rs1.getString("sname")+" "+rs1.getInt("marks"));
        }
        con1.close();



        //-----------------Insert Student----------------(Create)
        //------------using PreparedStatement-------------

        int sid = 8;
        String sname = "Rani";
        int marks = 45;

        String query_insert = """
                INSERT INTO public.student(
                \tsid, sname, marks)
                \tVALUES (?, ?, ?)""";

        Connection con2= DriverManager.getConnection(url,uname,pass);
        PreparedStatement st2 = con2.prepareStatement(query_insert);
        st2.setInt(1,sid);
        st2.setString(2,sname);
        st2.setInt(3,marks);

        st2.execute();
        con2.close();



        //----------Update Statement------------(Update)
//        int sid=7;
//        String sname="Hero";
//        int marks = 80;

        String query_update = """
                UPDATE public.student
                \tSET sname=?, marks=?
                \tWHERE sid = ?;""";

        Connection con3= DriverManager.getConnection(url,uname,pass);
        PreparedStatement st3 = con3.prepareStatement(query_update);

        st3.setString(1,sname);
        st3.setInt(2,marks);
        st3.setInt(3,sid);

        st3.execute();
        con3.close();

        //------------------Delete------------
//        int sid=7;  //the sid to be deleted

        String query_delete ="DELETE FROM public.student\n" +
                "\tWHERE sid =?";

        Connection con4= DriverManager.getConnection(url,uname,pass);
        PreparedStatement st4 = con4.prepareStatement(query_delete);
        st4.setInt(1,sid);

        st4.execute();
        con4.close();






    }
}
