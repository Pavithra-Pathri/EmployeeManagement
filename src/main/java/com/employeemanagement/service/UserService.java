/*
 * Created by Pavithra
 */

package com.employeemanagement.service;

import com.employeemanagement.dto.response.UserResponse;
import java.util.List;

public interface UserService {

    List<UserResponse> getAllUsers();
}
