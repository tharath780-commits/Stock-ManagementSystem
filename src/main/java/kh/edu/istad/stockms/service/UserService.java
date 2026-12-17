package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.model.User;
import org.springframework.data.domain.Page;


import java.util.List;
import java.util.UUID;

public interface UserService {

    // logic

    Page<UserResponse> getAllUserWithPaging(int pageNumber, int pageSize);

    List <UserResponse> getAllUser();
    UserResponse getByID(UUID id);
    User createUser(User user);
    void deleteUser(UUID id);
}
