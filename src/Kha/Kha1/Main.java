package Kha.Kha1;

import BTTH.factorry.Light;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Device> devices = new ArrayList<>();
    private static HardwareConnection connection;
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int choice = 0 ;


        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Kết nối phần cứng");
            System.out.println("2. Tạo thiết bị mới");
            System.out.println("3. Bật thiết bị");
            System.out.println("4. Tắt thiết bị");
            System.out.println("5. Kiểm tra Singleton");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            switch (choice){
                case 1 :
                    connection = HardwareConnection.getInstance();
                    break;
                case 2 :
                    createDevice(sc);
                    break;
                case 3 :
                    turnOnDevice(sc);
                    break;
                case 4 :
                    turnOffDevice(sc);
                    break;
                case 5 :
                    connection = HardwareConnection.getInstance();
                    break;
                case 0 :
                    break;
                default:
                    System.out.println(" nhập lựa chọn sai vui lòng chọn lại");

            }
        }while (choice != 0);
    }

    private static void createDevice(Scanner sc) {
        System.out.println("Chọn loại:");
        System.out.println("1. Đèn");
        System.out.println("2. Quạt");
        System.out.println("3. Điều hòa");
        System.out.print("Chọn: ");
        int type = sc.nextInt();

        DeviceFactory factory = null;

        switch (type) {
            case 1:
                factory = new LightFactory();
                break;
            case 2:
                factory = new FanFactory();
                break;
            case 3:
                factory = new AirConditionerFactory();
                break;
            default:
                System.out.println("Loại không hợp lệ!");
                return;
        }

        Device device = factory.createDevice();
        devices.add(device);
    }

    private static void turnOnDevice(Scanner sc) {
        if (devices.isEmpty()) {
            System.out.println("Chưa có thiết bị!");
            return;
        }

        System.out.println("Chọn thiết bị:");
        for (int i = 0; i < devices.size(); i++) {
            System.out.println((i + 1) + ". Thiết bị " + (i + 1));
        }

        int index = sc.nextInt() - 1;

        if (index >= 0 && index < devices.size()) {
            devices.get(index).turnOn();
        } else {
            System.out.println("Không hợp lệ!");
        }

    }

    private static void turnOffDevice(Scanner sc) {
        if (devices.isEmpty()) {
            System.out.println("Chưa có thiết bị!");
            return;
        }

        System.out.println("Chọn thiết bị:");
        for (int i = 0; i < devices.size(); i++) {
           if (devices.get(i) instanceof Light){
               System.out.println((i + 1) + ". Thiết bị " + (i + 1));
           }
        }

        int index = sc.nextInt() - 1;

        if (index >= 0 && index < devices.size()) {
            devices.get(index).turnOff();
        } else {
            System.out.println("Không hợp lệ!");
        }
    }

}
