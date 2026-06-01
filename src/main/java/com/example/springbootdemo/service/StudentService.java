package com.example.springbootdemo.service;

import com.example.springbootdemo.entity.Student;
import com.example.springbootdemo.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // 👈 标记为业务层组件，交给 Spring 管理
public class StudentService {

    @Autowired
    private StudentMapper studentMapper; // 注入数据库操作接口

    @Autowired
    private RedisTemplate redisTemplate; // 注入 Redis 模板工具

    // ==================== 1. 传统 MySQL CRUD 业务 ====================

    public List<Student> getAll() {
        return studentMapper.findAll();
    }

    public boolean add(Student student) {
        return studentMapper.insert(student) > 0;
    }

    public boolean update(Student student) {
        return studentMapper.update(student) > 0; 
    }

    public boolean delete(Integer id) {
        return studentMapper.delete(id) > 0;
    }

    // ==================== 2. Redis 核心任务业务 ====================

    /**
     * 核心任务：从 MySQL 读取数据并写入 Redis
     */
    public void mysqlToRedis(Integer id) {
        // 先去 MySQL 查出这个学生
        Student student = studentMapper.findById(id);
        if (student != null) {
            // 使用 opsForValue().set(key, value) 存入 Redis
            // 存入的 Key 规则为 "student:1"，Value 就是这个学生对象
            redisTemplate.opsForValue().set("student:" + id, student);
        }
    }

    /**
     * 核心任务：从 Redis 中读取数据
     */
    public Object getFromRedis(Integer id) {
        // 使用 opsForValue().get(key) 从 Redis 抓取数据
        return redisTemplate.opsForValue().get("student:" + id);
    }
}
