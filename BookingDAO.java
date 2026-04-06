package dao;

import java.sql.*;

public class BookingDAO {
    public boolean bookTicket(int trainId, String name) {
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            String checkQuery = "SELECT available_seats FROM trains WHERE id=?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setInt(1, trainId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {

                String updateQuery = "UPDATE trains SET available_seats = available_seats - 1 WHERE id=?";
                PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
                updateStmt.setInt(1, trainId);
                updateStmt.executeUpdate();

                String pnr = "PNR" + System.currentTimeMillis();
                String insertQuery = "INSERT INTO bookings(train_id, passenger_name, pnr) VALUES (?, ?, ?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
                insertStmt.setInt(1, trainId);
                insertStmt.setString(2, name);
                insertStmt.setString(3, pnr);
                insertStmt.executeUpdate();

                conn.commit();
                System.out.println("Booking successful! PNR: " + pnr);
                return true;

            } else {
                System.out.println("No seats available!");
                conn.rollback();
            }

        } catch (Exception e) {
            try { conn.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        }
        return false;
    }
