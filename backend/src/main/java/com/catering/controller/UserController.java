package com.catering.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.catering.common.Result;
import com.catering.entity.User;
import com.catering.service.UserService;
import com.catering.util.JwtUtil;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    @GetMapping
    public Result<?> list(@RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int size,
                          @RequestParam(required = false) String username,
                          @RequestParam(required = false) Integer role) {
        IPage<User> userPage = userService.getUserPage(page, size, username, role);
        userPage.getRecords().forEach(user -> user.setPassword("******"));
        return Result.success(userPage);
    }

    @PostMapping
    public Result<?> add(@RequestBody User user) {
        try {
            userService.addUser(user);
            return Result.success("添加成功");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        try {
            userService.updateUser(user);
            return Result.success("更新成功");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        userService.removeById(id);
        return Result.success("删除成功");
    }

    @PutMapping("/password")
    public Result<?> changePassword(@RequestHeader("Authorization") String authorization,
                                    @RequestBody PasswordRequest request) {
        String token = authorization.replace("Bearer ", "");
        Long userId = jwtUtil.getUserIdFromToken(token);
        try {
            userService.changePassword(userId, request.getOldPassword(), request.getNewPassword());
            return Result.success("密码修改成功");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}/topup")
    public Result<?> topUp(@PathVariable Long id, @RequestBody TopUpRequest request) {
        try {
            userService.topUpBalance(id, request.getAmount());
            return Result.success("充值成功");
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @Data
    public static class PasswordRequest {
        private String oldPassword;
        private String newPassword;
    }

    @Data
    public static class TopUpRequest {
        private BigDecimal amount;
    }
}
