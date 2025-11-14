package red.pulse.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import red.pulse.model.Booking;
import red.pulse.repository.BookingRepository;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // ✅ Create a new booking
    public Booking createBooking(Booking booking) {
        booking.setStatus("Pending");
        return bookingRepository.save(booking);
    }

    // ✅ Get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // ✅ Get bookings by username
    public List<Booking> getBookingsByUser(String userName) {
        return bookingRepository.findByUserName(userName);
    }

    // ✅ Update booking status
    public Booking updateStatus(Long id, String status) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            booking.setStatus(status);
            return bookingRepository.save(booking);
        }
        return null;
    }
}
