package com.example.demo.controller;

import ch.qos.logback.core.net.SMTPAppenderBase;
import com.example.demo.Result.Result;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {
    private  final UserService userService;
    public HelloController(UserService userService){
        this.userService = userService;
    }
    // 查询所有用户
    @GetMapping("/users")
    public Result<List<User>> getAllUsers() {
        List<User> users = userService.findAll();
        return Result.success("查询全部用户成功", users);
    }

    // 根据ID查询用户
    @GetMapping("/users/{id}")
    public Result<User> getUserById(@PathVariable String id) {
        User user = userService.findById(id);
        if (user == null) {
            return Result.fail("未找到 ID 为 " + id + " 的用户");
        }
        return Result.success("查询成功", user);
    }

    // 新增用户
    @PostMapping("/users")
    public Result<Integer> addUser(@RequestBody User user) {
        int rows = userService.addUser(user);
        if (rows > 0) {
            return Result.success("新增用户成功，生成ID：" + user.getId(), user.getId());
        } else {
            return Result.fail("新增用户失败");
        }
    }

    // 删除用户
    @DeleteMapping("/users/{id}")
    public Result<String> deleteUser(@PathVariable Integer id) {
        int rows = userService.deleteUser(id);
        if (rows > 0) {
            return Result.success("删除用户成功，影响行数：" + rows, null);
        } else {
            return Result.fail("删除用户失败：未找到 ID 为 " + id + " 的用户");
        }
    }

    // 更新用户
    @PutMapping("/users/{id}")
    public Result<String> updateUser(@PathVariable Integer id, @RequestBody User user) {
        user.setId(id);
        int rows = userService.updateUser(user);
        if (rows > 0) {
            return Result.success("更新用户成功，影响行数：" + rows, null);
        } else {
            return Result.fail("更新用户失败：未找到 ID 为 " + id + " 的用户");
        }
    }
}