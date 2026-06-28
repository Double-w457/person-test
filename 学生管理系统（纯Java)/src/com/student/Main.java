package com.student;

import com.student.model.Student;
import com.student.service.StudentService;

import java.util.List;
import java.util.Scanner;

/**
 * 学生信息管理系统 - 主程序入口
 */
public class Main {

    // 数据文件路径
    private static final String DATA_FILE = "data/students.txt";

    // 全局Scanner
    private static Scanner scanner = new Scanner(System.in);

    // 学生服务对象
    private static StudentService studentService = new StudentService(DATA_FILE);

    public static void main(String[] args) {
        // 启动程序
        System.out.println("========================================");
        System.out.println("      欢迎使用学生信息管理系统");
        System.out.println("========================================");

        // 主循环
        while (true) {
            // 打印菜单
            showMenu();
            // 获取用户选择
            System.out.print("请输入您的选择：");
            String choice = scanner.nextLine();

            // 根据选择执行不同功能
            switch (choice) {
                case "1":
                    // 添加学生
                    addStudent();
                    break;
                case "2":
                    // 删除学生
                    deleteStudent();
                    break;
                case "3":
                    // 修改学生信息
                    updateStudent();
                    break;
                case "4":
                    // 按学号查询
                    findById();
                    break;
                case "5":
                    // 按姓名查询
                    findByName();
                    break;
                case "6":
                    // 显示所有学生
                    showAllStudents();
                    break;
                case "7":
                    // 显示学生总数
                    showCount();
                    break;
                case "0":
                    // 退出系统
                    System.out.println("感谢使用，再见！");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    // 输入错误
                    System.out.println("输入错误，请输入0-7之间的数字！");
            }

            // 每次操作后暂停一下
            if (!choice.equals("0")) {
                System.out.println("\n按回车键继续...");
                scanner.nextLine();
            }
        }
    }

    /**
     * 显示功能菜单
     */
    private static void showMenu() {
        System.out.println();
        System.out.println("========== 功能菜单 ==========");
        System.out.println("1. 添加学生信息");
        System.out.println("2. 删除学生信息");
        System.out.println("3. 修改学生信息");
        System.out.println("4. 按学号查询学生");
        System.out.println("5. 按姓名查询学生");
        System.out.println("6. 显示所有学生信息");
        System.out.println("7. 显示学生总人数");
        System.out.println("0. 退出系统");
        System.out.println("==============================");
    }

    /**
     * 添加学生信息
     */
    private static void addStudent() {
        System.out.println("\n===== 添加学生信息 =====");

        // 获取用户输入
        System.out.print("请输入学号：");
        String id = scanner.nextLine();

        System.out.print("请输入姓名：");
        String name = scanner.nextLine();

        System.out.print("请输入年龄：");
        int age = 0;
        try {
            age = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("年龄格式不正确，请输入数字！");
            return;
        }

        System.out.print("请输入性别（男/女）：");
        String gender = scanner.nextLine();

        System.out.print("请输入专业：");
        String major = scanner.nextLine();

        // 创建一个新学生对象
        Student student = new Student(id, name, age, gender, major);

        // 调用服务层添加
        studentService.addStudent(student);
    }

    /**
     * 删除学生信息
     */
    private static void deleteStudent() {
        System.out.println("\n===== 删除学生信息 =====");

        System.out.print("请输入要删除的学生学号：");
        String id = scanner.nextLine();

        // 先查一下这个学生是否存在
        Student student = studentService.findById(id);
        if (student == null) {
            System.out.println("未找到该学生，请检查学号是否正确！");
            return;
        }

        // 显示学生信息确认
        System.out.println("您要删除的学生信息如下：");
        System.out.println(student);
        System.out.print("确认删除吗？(y/n)：");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            studentService.deleteStudent(id);
        } else {
            System.out.println("已取消删除操作。");
        }
    }

    /**
     * 修改学生信息
     */
    private static void updateStudent() {
        System.out.println("\n===== 修改学生信息 =====");

        System.out.print("请输入要修改的学生学号：");
        String id = scanner.nextLine();

        // 先查找这个学生
        Student oldStudent = studentService.findById(id);
        if (oldStudent == null) {
            System.out.println("未找到该学生，请检查学号是否正确！");
            return;
        }

        // 显示旧信息
        System.out.println("当前学生信息：");
        System.out.println(oldStudent);

        // 获取新信息
        System.out.println("\n请输入新的信息（不修改的项直接回车跳过）：");

        System.out.print("请输入新姓名（当前：" + oldStudent.getName() + "）：");
        String newName = scanner.nextLine();
        if (newName.trim().length() == 0) {
            newName = oldStudent.getName();
        }

        System.out.print("请输入新年龄（当前：" + oldStudent.getAge() + "）：");
        int newAge = oldStudent.getAge();
        String ageStr = scanner.nextLine();
        if (ageStr.trim().length() > 0) {
            try {
                newAge = Integer.parseInt(ageStr);
            } catch (NumberFormatException e) {
                System.out.println("年龄格式不正确，将使用原年龄！");
            }
        }

        System.out.print("请输入新性别（当前：" + oldStudent.getGender() + "）：");
        String newGender = scanner.nextLine();
        if (newGender.trim().length() == 0) {
            newGender = oldStudent.getGender();
        }

        System.out.print("请输入新专业（当前：" + oldStudent.getMajor() + "）：");
        String newMajor = scanner.nextLine();
        if (newMajor.trim().length() == 0) {
            newMajor = oldStudent.getMajor();
        }

        // 创建新学生对象（学号不变）
        Student newStudent = new Student(id, newName, newAge, newGender, newMajor);

        // 更新
        studentService.updateStudent(id, newStudent);
    }

    /**
     * 按学号查询学生
     */
    private static void findById() {
        System.out.println("\n===== 按学号查询 =====");

        System.out.print("请输入要查询的学号：");
        String id = scanner.nextLine();

        // 调用服务层查询
        Student student = studentService.findById(id);

        // 显示结果
        if (student == null) {
            System.out.println("抱歉，未找到该学号的学生！");
        } else {
            System.out.println("查询结果：");
            System.out.println(student);
        }
    }

    /**
     * 按姓名模糊查询
     */
    private static void findByName() {
        System.out.println("\n===== 按姓名查询 =====");

        System.out.print("请输入要查询的姓名关键字：");
        String name = scanner.nextLine();

        // 调用服务层查询
        List<Student> result = studentService.findByName(name);

        // 显示结果
        if (result.size() == 0) {
            System.out.println("抱歉，未找到包含 \"" + name + "\" 的学生！");
        } else {
            System.out.println("查询到 " + result.size() + " 条结果：");
            for (int i = 0; i < result.size(); i++) {
                System.out.println((i + 1) + ". " + result.get(i));
            }
        }
    }

    /**
     * 显示所有学生信息
     */
    private static void showAllStudents() {
        System.out.println("\n===== 所有学生信息 =====");

        // 获取所有学生
        List<Student> allStudents = studentService.findAll();

        if (allStudents.size() == 0) {
            System.out.println("系统中暂无学生信息！");
            return;
        }

        System.out.println("共 " + allStudents.size() + " 名学生：");
        // 遍历打印
        for (int i = 0; i < allStudents.size(); i++) {
            Student student = allStudents.get(i);
            System.out.println((i + 1) + ". " + student);
        }
    }

    /**
     * 显示学生总人数
     */
    private static void showCount() {
        int count = studentService.getStudentCount();
        System.out.println("\n学生总人数：" + count + " 人");
    }
}
