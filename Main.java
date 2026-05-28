package Gioi1;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Message> messages = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            String sender = scanner.nextLine();

            if ("exit".equalsIgnoreCase(sender)) {
                break;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            String content = scanner.nextLine();

            messages.add(new Message(sender, content));

            System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày:");
            String action = scanner.nextLine();

            switch (action.toLowerCase()) {
                case "history":
                    System.out.println("Lịch sử chat:");
                    messages.forEach(System.out::println);
                    break;
                case "filter":
                    System.out.println("Nhập tên người gửi để lọc:");
                    String filterSender = scanner.nextLine();
                    System.out.println("Tin nhắn từ " + filterSender + ":");
                    messages.stream()
                            .filter(m -> m.getSender().equalsIgnoreCase(filterSender))
                            .forEach(System.out::println);
                    break;
                case "date":
                    System.out.println("Nhập ngày (dd-MM-yyyy):");
                    String dateStr = scanner.nextLine();
                    try {
                        LocalDate filterDate = LocalDate.parse(dateStr, dateFormatter);
                        System.out.println("Tin nhắn trong ngày " + filterDate + ":");
                        messages.stream()
                                .filter(m -> m.getTimestamp().toLocalDate().equals(filterDate))
                                .forEach(System.out::println);
                    } catch (DateTimeParseException e) {
                        System.out.println("Lỗi: Sai định dạng ngày.");
                    }
                    break;
                default:
                    break;
            }
        }

        scanner.close();
    }
}
