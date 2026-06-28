package com.student.model;

/**
 * 学生实体类
 */
public class Student {

    // 学号
    private String id;
    // 姓名
    private String name;
    // 年龄
    private int age;
    // 性别
    private String gender;
    // 专业
    private String major;

    public Student() {
    }

    public Student(String id, String name, int age, String gender, String major) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.major = major;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    @Override
    public String toString() {
        return "学号：" + id + "  姓名：" + name + "  年龄：" + age + "  性别：" + gender + "  专业：" + major;
    }

    /**
     * 将学生对象转换为文件存储格式
     * 格式：学号,姓名,年龄,性别,专业
     */
    public String toFileString() {
        return id + "," + name + "," + age + "," + gender + "," + major;
    }

    /**
     * 从文件行还原学生对象
     */
    public static Student fromFileString(String line) {
        // 按逗号分割
        String[] parts = line.split(",");
        // 创建学生对象
        Student student = new Student();
        student.setId(parts[0]);
        student.setName(parts[1]);
        student.setAge(Integer.parseInt(parts[2]));
        student.setGender(parts[3]);
        student.setMajor(parts[4]);
        return student;
    }
}
