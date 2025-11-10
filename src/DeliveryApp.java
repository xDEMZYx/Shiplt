import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(50);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(20);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(30);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 0:
                    running = false;
                    break;
                case 4:
                    status();
                    break;
                case 5:
                    showBoxContents();
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Изменить местоположение для хрупких посылок");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    private static void showBoxContents() {
        System.out.println("Выберите тип коробки для отображения содержимого:");
        System.out.println("1 - Стандартная");
        System.out.println("2 - Хрупкая");
        System.out.println("3 - Скоропортящаяся");
        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1:
                printParcels(standardBox.getAllParcels());
                break;
            case 2:
                printParcels(fragileBox.getAllParcels());
                break;
            case 3:
                printParcels(perishableBox.getAllParcels());
                break;
            default:
                System.out.println("Неверный выбор.");
        }
    }

    // реализуйте методы ниже

    private static void addParcel() {
        System.out.println("Введите тип посылки(Стандартная, Хрупкая или Скоропортящаяся): ");
        String parcelType = scanner.nextLine();
        System.out.println("Введите описание посылки: ");
        String description = scanner.nextLine();
        System.out.println("Введите вес посылки: ");
        int weight = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Введите адрес места назначения посылки: ");
        String deliveryAddress = scanner.nextLine();
        System.out.println("День месяца, в который посылка будет отправлена: ");
        int sendDay = scanner.nextInt();
        scanner.nextLine();
        if (parcelType.equals("Стандартная")) {
            StandardParcel  standardParcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
            allParcels.add(standardParcel);
            standardBox.addParcel(standardParcel);
        } else if (parcelType.equals("Хрупкая")) {
            FragileParcel  fragileParcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
            allParcels.add(fragileParcel);
            trackableParcels.add(fragileParcel);
            fragileBox.addParcel(fragileParcel);
        } else if (parcelType.equals("Скоропортящаяся")) {
            System.out.println("Введите количество дней, за которые посылка не испортится: ");
            int timeToLive = scanner.nextInt();
            scanner.nextLine();
            PerishableParcel  perishableParcel = new PerishableParcel(description,
                    weight,
                    deliveryAddress,
                    sendDay,
                    timeToLive);
            allParcels.add(perishableParcel);
            perishableBox.addParcel(perishableParcel);
        } else {
            System.out.println("Такого типа посылки нет!");
        }
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }// Пройти по allParcels, вызвать packageItem() и deliver()
    }

    private static void calculateCosts() {
        int parcelSumPrice = 0;
        for (Parcel parcel : allParcels) {
            parcelSumPrice += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая сумма всех доставок: " + parcelSumPrice);
        // Посчитать общую стоимость всех доставок и вывести на экран
    }

    public static void status() {
        System.out.println("Введите новое местоположение для хрупких посылок:");
        String newLocation = scanner.nextLine();
        for (Trackable trackable : trackableParcels) {
            trackable.reportStatus(newLocation);
        }
    }

    private static void printParcels(List<? extends Parcel> parcels) {
        if (parcels.isEmpty()) {
            System.out.println("Коробка пуста.");
            return;
        }
        for (Parcel parcel : parcels) {
            System.out.println(parcel.getDescription());
        }
    }

}

