package dao;

import model.Train;
import java.sql.*;
import java.util.*;

public class TrainDAO {
    public List<Train> getTrains(String source, String destination) {
        List<Train> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM trains WHERE source=? AND destination=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, source);
            ps.setString(2, destination);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Train t = new Train(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getInt("available_seats")
                );
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
