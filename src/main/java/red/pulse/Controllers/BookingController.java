package red.pulse.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import red.pulse.model.Booking;
import red.pulse.Services.BookingService;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // ✅ Create a new booking
    @PostMapping("/create")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    // ✅ Get all bookings
    @GetMapping("/all")
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    // ✅ Get bookings by username
    @GetMapping("/user/{userName}")
    public List<Booking> getBookingsByUser(@PathVariable String userName) {
        return bookingService.getBookingsByUser(userName);
    }

    // ✅ Update booking status (e.g., Pending → Delivered)
    @PutMapping("/update/{id}/{status}")
    public Booking updateStatus(@PathVariable Long id, @PathVariable String status) {
        return bookingService.updateStatus(id, status);
    }
}
