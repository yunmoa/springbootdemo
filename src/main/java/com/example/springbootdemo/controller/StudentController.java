package com.example.springbootdemo.controller;

import com.example.springbootdemo.entity.Student;
import com.example.springbootdemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController // 👈 核心：等于 @Controller + @ResponseBody，表示这个类所有接口直接返回JSON数据
@RequestMapping("/student") // 👈 统一根路由
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 接口 1：实现至少一个GET接口（查询所有学生）
    // 请求路径：GET http://localhost:8080/student/list
    @GetMapping("/list")
    public Object list() {
        return studentService.getAll();
    }

    // 接口 2：实现至少一个POST接口（新增学生）
    // 请求路径：POST http://localhost:8080/student/add
    @PostMapping("/add")
    public String add(@RequestBody Student student) {
        // @RequestBody 表示接收前端传过来的 JSON 字符串并转为 Student 对象
        return studentService.add(student) ? "添加成功" : "添加失败";
    }

    // 接口 3：修改接口 (PUT)
    // 请求路径：PUT http://localhost:8080/student/update
    @PutMapping("/update")
    public String update(@RequestBody Student student) {
        return studentService.update(student) ? "修改成功" : "修改失败";
    }

    // 接口 4：删除接口 (DELETE)
    // 请求路径：DELETE http://localhost:8080/student/delete/1
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        // @PathVariable 用于获取 URL 路径中的参数
        return studentService.delete(id) ? "删除成功" : "删除失败";
    }

    // 接口 5：核心任务——从MySQL读取并写入Redis
    // 请求路径：POST http://localhost:8080/student/sync-to-redis/1
    @PostMapping("/sync-to-redis/{id}")
    public String syncToRedis(@PathVariable Integer id) {
        studentService.mysqlToRedis(id);
        return "成功将 MySQL 中 id 为 " + id + " 的数据同步到了 Redis";
    }

    // 接口 6：核心任务——从Redis读取数据
    // 请求路径：GET http://localhost:8080/student/redis/1
    @GetMapping("/redis/{id}")
    public Object getFromRedis(@PathVariable Integer id) {
        Object data = studentService.getFromRedis(id);
        if (data == null) {
            return "Redis 缓存中没有找到该数据！";
        }
        return data;
    }
}
