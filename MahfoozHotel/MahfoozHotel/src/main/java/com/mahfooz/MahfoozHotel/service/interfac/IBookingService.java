package com.mahfooz.MahfoozHotel.service.interfac;

import com.mahfooz.MahfoozHotel.dto.Response;
import com.mahfooz.MahfoozHotel.entity.Booking;

public interface IBookingService {

    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);

    Response findBookingByConfirmationCode(String confirmationCode);

    Response getAllBookings();

    Response cancelBooking(Long bookingId);

}
