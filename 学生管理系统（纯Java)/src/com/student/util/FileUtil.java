package com.student.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 文件工具类，负责数据的读取和保存
 */
public class FileUtil {

    /**
     * 从文件中读取所有行
     * @param filePath 文件路径
     * @return 每一行组成的列表
     */
    public static List<String> readLines(String filePath) {
        // 创建一个List来存储读取到的每一行
        List<String> lines = new ArrayList<>();
        // 声明BufferedReader
        BufferedReader reader = null;
        try {
            // 创建文件对象
            File file = new File(filePath);
            // 判断文件是否存在
            if (!file.exists()) {
                // 文件不存在就创建一个
                file.createNewFile();
                // 直接返回空列表
                return lines;
            }
            // 读取文件
            reader = new BufferedReader(new FileReader(file));
            // 逐行读取
            String line = null;
            while ((line = reader.readLine()) != null) {
                // 跳过空行
                if (line.trim().length() > 0) {
                    // 加入列表
                    lines.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("文件未找到：" + e.getMessage());
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("读取文件出错：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 关闭流
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return lines;
    }

    /**
     * 将数据写入文件（覆盖写入）
     * @param filePath 文件路径
     * @param lines 要写入的每一行数据
     */
    public static void writeLines(String filePath, List<String> lines) {
        BufferedWriter writer = null;
        try {
            File file = new File(filePath);
            writer = new BufferedWriter(new FileWriter(file));
            // 逐行写入
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                writer.write(line);
                // 不是最后一行就换行
                if (i != lines.size() - 1) {
                    writer.newLine();
                }
            }
            // 刷新缓冲区
            writer.flush();
        } catch (IOException e) {
            System.out.println("写入文件出错：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 关闭流
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
