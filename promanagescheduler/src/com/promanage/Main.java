package com.promanage;
import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        List<Project> list = new ArrayList<>();

        Connection con = DBconnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM projects");

        while (rs.next()) {
            list.add(new Project(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getInt("deadline"),
                    rs.getInt("revenue")
            ));
        }

        con.close();

        Scheduler.schedule(list);
    }
}
