package utils;

import model.Contact;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVUtils {
    private static final String FILE_PATH = "data/contacts.csv";

    public static void writeToFile(List<Contact> contacts) {
        File file = new File(FILE_PATH);
        file.getParentFile().mkdirs();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("Số điện thoại,Nhóm,Họ tên,Giới tính,Địa chỉ,Ngày sinh,Email\n");
            for (Contact c : contacts) {
                bw.write(c.toCSVFormat() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }

    public static List<Contact> readFromFile() {
        List<Contact> contacts = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return contacts;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 7) {
                    contacts.add(new Contact(data[0], data[1], data[2], data[3], data[4], data[5], data[6]));
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi đọc file: " + e.getMessage());
        }
        return contacts;
    }
}