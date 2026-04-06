package service;

import dao.BookingDAO;

public class BookingService {
    BookingDAO bookingDAO = new BookingDAO();

    public void book(int trainId, String name) {
        bookingDAO.bookTicket(trainId, name);
    }
}
