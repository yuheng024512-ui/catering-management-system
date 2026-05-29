package com.catering.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.catering.entity.User;

import java.math.BigDecimal;

public interface UserService extends IService<User> {
    IPage<User> getUserPage(int page, int size, String username, Integer role);
    User getByUsername(String username);
    boolean addUser(User user);
    boolean updateUser(User user);
    boolean changePassword(Long userId, String oldPassword, String newPassword);
    boolean topUpBalance(Long userId, BigDecimal amount);
    void addPointsAndRecalculateLevel(Long userId);
}
