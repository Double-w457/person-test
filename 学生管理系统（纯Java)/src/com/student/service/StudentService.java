package com.student.service;

import com.student.model.Student;
import com.student.util.FileUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 学生信息管理服务类，处理所有业务逻辑
 */
public class StudentService {

    // 存储所有学生信息的列表
    private List<Student> studentList;

    // 数据文件路径
    private String filePath;

    /**
     * 构造方法，初始化数据
     * @param filePath 数据文件路径
     */
    public StudentService(String filePath) {
        this.filePath = filePath;
        this.studentList = new ArrayList<>();
        // 启动时加载已有数据
        loadData();
    }

    /**
     * 从文件加载学生数据
     */
    private void loadData() {
        // 读取文件中的所有行
        List<String> lines = FileUtil.readLines(filePath);
        // 遍历每一行，还原为学生对象
        for (String line : lines) {
            try {
                Student student = Student.fromFileString(line);
                studentList.add(student);
            } catch (Exception e) {
                // 如果某行数据格式错误，跳过
                System.out.println("数据格式错误，跳过此行：" + line);
            }
        }
    }

    /**
     * 将学生数据保存到文件
     */
    private void saveData() {
        // 把每个学生转成文件格式
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);
            lines.add(student.toFileString());
        }
        // 写入文件
        FileUtil.writeLines(filePath, lines);
    }

    /**
     * 添加学生信息
     * @param student 要添加的学生对象
     * @return true表示成功，false表示失败
     */
    public boolean addStudent(Student student) {
        // 先检查学号是否已经存在
        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            if (s.getId().equals(student.getId())) {
                // 学号重复了
                System.out.println("该学号已存在，请勿重复添加！");
                return false;
            }
        }
        // 添加到列表
        studentList.add(student);
        // 保存到文件
        saveData();
        System.out.println("添加成功！");
        return true;
    }

    /**
     * 根据学号删除学生
     * @param id 学号
     * @return true表示删除成功，false表示未找到
     */
    public boolean deleteStudent(String id) {
        // 遍历查找
        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);
            if (student.getId().equals(id)) {
                // 找到了，移除
                studentList.remove(i);
                // 保存
                saveData();
                System.out.println("删除成功！");
                return true;
            }
        }
        // 没找到
        System.out.println("未找到学号为 " + id + " 的学生！");
        return false;
    }

    /**
     * 修改学生信息
     * @param id 学号
     * @param newStudent 新的学生信息
     * @return true表示修改成功，false表示未找到
     */
    public boolean updateStudent(String id, Student newStudent) {
        // 遍历查找要修改的学生
        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);
            if (student.getId().equals(id)) {
                // 找到了，用新信息替换
                studentList.set(i, newStudent);
                // 保存到文件
                saveData();
                System.out.println("修改成功！");
                return true;
            }
        }
        // 没找到这个学生
        System.out.println("未找到学号为 " + id + " 的学生！");
        return false;
    }

    /**
     * 根据学号查询学生
     * @param id 学号
     * @return 学生信息，找不到返回null
     */
    public Student findById(String id) {
        // 遍历列表查找
        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);
            if (student.getId().equals(id)) {
                // 找到了，直接返回
                return student;
            }
        }
        // 找不到
        return null;
    }

    /**
     * 根据姓名模糊查询
     * @param name 姓名关键字
     * @return 匹配的学生列表
     */
    public List<Student> findByName(String name) {
        // 创建一个新列表存放结果
        List<Student> result = new ArrayList<>();
        // 遍历所有学生
        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);
            // 如果姓名包含关键字（不区分大小写）
            if (student.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(student);
            }
        }
        // 返回结果
        return result;
    }

    /**
     * 获取所有学生信息
     * @return 所有学生的列表
     */
    public List<Student> findAll() {
        return studentList;
    }

    /**
     * 获取学生总数
     * @return 学生数量
     */
    public int getStudentCount() {
        return studentList.size();
    }
}
