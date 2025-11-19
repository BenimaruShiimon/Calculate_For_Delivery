package OOP.Collections.Hash.Example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Address address = new Address("Россия", "Казань");
        Address address1 = new Address("США", "Нью-Джерси");
        Address address2 = new Address("Италия", "Флоренция");
        Address address3 = new Address("Франция", "Ош");
        Address address4 = new Address("Япония", "Нара");
        Map<Address, Integer> costPerAddress = new HashMap<>();
        costPerAddress.put(address, 50);
        costPerAddress.put(address1, 60);
        costPerAddress.put(address2, 30);
        costPerAddress.put(address3, 20);
        costPerAddress.put(address4, 40);
        int totalPrice = 0;
        Set<String> uniqueAdresses = new HashSet<>();
        while (true) {
            System.out.println("Заполнение нового заказа." + "\nВведите страну:");
            String country = sc.nextLine();
            System.out.println("Введите город доставки: ");
            String city = sc.nextLine();
            System.out.println("Введите вес товара (кг): ");
            int weight = Integer.parseInt(sc.nextLine());
            Address addressForDelivery = new Address(country, city);
            Integer costForDelivery = costPerAddress.get(addressForDelivery);
            if (costForDelivery == null) {
                System.out.println("Доставки по такому адрессу нет!");
            } else {
                int totalCost = costForDelivery * weight;
                totalPrice += totalCost;
                uniqueAdresses.add(country);
                System.out.println("Стоимость доставки составит: " + totalCost
                        + "\nОбщая стоимость всех доставок:" + totalPrice + " руб.");
                System.out.println("Общее количество уникальных стран: " + uniqueCountries.size());

            }
            System.out.println("Для заполнения нового заказ нажмите ENTER" + "\nЕсли хотите выйти нажмите END");
            String close = sc.nextLine();
            if (close.equalsIgnoreCase("end")) {
                break;
            }
        }
        sc.close();
    }
}
