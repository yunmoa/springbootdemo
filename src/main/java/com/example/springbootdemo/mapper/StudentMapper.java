package com.example.springbootdemo.mapper;

import com.example.springbootdemo.entity.Student;
import org.apache.ibatis.annotations.*;//这是MyBatis的注解，用于映射SQL语句
import java.util.List;

@Mapper // 👈 告诉 Spring Boot 这是一个 MyBatis 的 Mapper 接口
public interface StudentMapper {

    // 1. 查询所有学生
    @Select("SELECT * FROM student")
    List<Student> findAll();

    // 2. 根据 ID 查询单个学生
    @Select("SELECT * FROM student WHERE id = #{id}")
    Student findById(Integer id);

    // 3. 新增学生（options注解用于自动获取自增的主键id）
    @Insert("INSERT INTO student(name, age, gender) VALUES(#{name}, #{age}, #{gender})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Student student);

    // 4. 修改学生信息
    @Update("UPDATE student SET name=#{name}, age=#{age}, gender=#{gender} WHERE id=#{id}")
    int update(Student student);

    // 5. 根据 ID 删除学生
    @Delete("DELETE FROM student WHERE id = #{id}")
    int delete(Integer id);
}