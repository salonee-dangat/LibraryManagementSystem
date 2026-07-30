package operations;

import connection.MySqlConnection;
import model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MemberOperation {

    public void addMember(Member member) {

        try {

            Connection con = MySqlConnection.getConnection();

            String sql = "INSERT INTO Members(member_name,email,phone) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, member.getMemberName());
            ps.setString(2, member.getEmail());
            ps.setString(3, member.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member Added Successfully.");
            } else {
                System.out.println("Member could not be added.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

    }

}