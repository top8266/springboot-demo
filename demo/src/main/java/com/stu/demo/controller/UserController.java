package com.stu.demo.controller;

import com.stu.demo.common.Result;
import com.stu.demo.entity.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // 查询用户（返回JSON）
    @GetMapping("/{id}")
    public Result<String> getUser(@PathVariable Long id) {
        String info = "查询成功，正在返回ID为" + id + "的用户信息";
        return Result.success(info);
    }

    // 新增用户（返回JSON）
    @PostMapping
    public Result<String> createUser(@RequestBody User user) {
        String info = "新增成功，接收到用户：" + user.getName() + "，年龄：" + user.getAge();
        return Result.success(info);
    }

    // 更新用户（返回JSON）
    @PutMapping("/{id}")
    public Result<String> updateUser(@PathVariable Long id, @RequestBody User user) {
        String info = "更新成功，ID" + id + "的用户已修改为：" + user.getName();
        return Result.success(info);
    }

    // 删除用户（返回JSON）
    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable Long id) {
        String info = "删除成功，已移除ID为" + id + "的用户";
        return Result.success(info);
    }
}