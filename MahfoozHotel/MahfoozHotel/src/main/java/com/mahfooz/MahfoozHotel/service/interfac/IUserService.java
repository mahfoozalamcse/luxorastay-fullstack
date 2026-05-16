package com.mahfooz.MahfoozHotel.service.interfac;

import com.mahfooz.MahfoozHotel.dto.LoginRequest;
import com.mahfooz.MahfoozHotel.dto.Response;
import com.mahfooz.MahfoozHotel.entity.User;

public interface IUserService {
    Response register(User user);

    Response login(LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById(String userId);

    Response getMyInfo(String email);

}