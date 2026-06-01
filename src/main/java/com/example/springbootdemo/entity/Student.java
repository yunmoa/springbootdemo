package com.example.springbootdemo.entity;

import lombok.Data;
import java.io.Serializable;

@Data // 👈 Lombok注解：自动生成 getter/setter/toString
public class Student implements Serializable {
    // 实现 Serializable 接口是为了能让这个对象序列化，后续才能存进 Redis
    private static final long serialVersionUID = 1L;//序列化版本号

    private Integer id;
    private String name;
    private Integer age;
    private String gender;
}
