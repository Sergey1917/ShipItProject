import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>(); //Общий список посылок
    private static List<Trackable> trackableParcels = new ArrayList<>(); //Сюда также заносим отслеживаемые посылки

    //Создаем также коробки с лимитом веса для трех типов посылок. При создании посылки она также будет добавляться в
    //одну из этих коробок. Если будет превышение веса, то в коробку посылка добавляться не будет, но в общие
    // списки посылок - да (allParcels, trackableParcels)
    private static ParcelBox<StandardParcel> standardParcelsBox = new ParcelBox<>(100);
    private static ParcelBox<FragileParcel> fragileParcelBox = new ParcelBox<>(100);
    private static ParcelBox<PerishableParcel> perishableParcelBox = new ParcelBox<>(100);


    public static void main(String[] args) {

        //Автозаполнение тестовыми данными
        //AutoFullfiller.fullfill(allParcels,trackableParcels,standardParcelsBox,fragileParcelBox,perishableParcelBox);

        boolean running = true;
        while (running) {
            MenuPrinter.showMainMenu();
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
                case 4:
                    trackParcel();
                    break;
                case 5:
                    showBoxes();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }


    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels

        MenuPrinter.showParcelTypeMenu();
        int parcelChoice = Integer.parseInt(scanner.nextLine());
        while (parcelChoice < 0 || parcelChoice > 3) {
            System.out.println("Неверный выбор.");
            parcelChoice = Integer.parseInt(scanner.nextLine());
        }

        System.out.println("Опишите посылку:");
        String description = scanner.nextLine();

        System.out.println("Введите вес посылки:");
        int weight = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите адрес доставки:");
        String deliveryAddress = scanner.nextLine();

        System.out.println("Введите номер дня отправления в пределах текущего месяца:");
        int sendDay = Integer.parseInt(scanner.nextLine());
        while (sendDay < 0 || sendDay > 30) {
            System.out.println("Введите число месяца от 1 до 30");
            sendDay = Integer.parseInt(scanner.nextLine());
        }

        int timeToLive = 0;
        if (parcelChoice == 3) {  //Скоропортящаяся посылка
            System.out.println("Введите время годности посылки в днях:");
            timeToLive = Integer.parseInt(scanner.nextLine());
            while (timeToLive < 1) {
                System.out.println("Время годности посылки должно быть по меньшей мере один день");
                timeToLive = Integer.parseInt(scanner.nextLine());
            }
        }

        switch (parcelChoice) {
            case 1:
                StandardParcel standardParcel = new StandardParcel(description, weight, deliveryAddress,
                        sendDay);
                allParcels.add(standardParcel);
                if (!standardParcelsBox.addParcel(standardParcel)) {
                    System.out.println("Не удалось добавить посылку в коробку из-за превышения веса");
                }
                break;
            case 2:
                FragileParcel fragileParcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(fragileParcel);
                trackableParcels.add(fragileParcel); //Отслеживаемые посылки также добавляем в отдельный список
                if (!fragileParcelBox.addParcel(fragileParcel)) {
                    System.out.println("Не удалось добавить посылку в коробку из-за превышения веса");
                }
                break;
            case 3:
                PerishableParcel perishableParcel = new PerishableParcel(description, weight,
                        deliveryAddress, sendDay, timeToLive);
                allParcels.add(perishableParcel);
                if (!perishableParcelBox.addParcel(perishableParcel)) {
                    System.out.println("Не удалось добавить посылку в коробку из-за превышения веса");
                }
                break;
            case 0:
                return;
            default:
                System.out.println("Неверный выбор.");
        }

    }

    //Реализуем метод для отслеживания посылок. Выводим пронумерованный список всех отслеживаемых посылок,
    //затем предлагаем выбрать конкретную и выполняем для нее reportStatus()
    private static void trackParcel() {
        if (trackableParcels.isEmpty()) {
            System.out.println("Нет посылок с трекером.");
            return;
        }

        for (int i = 0; i < trackableParcels.size(); i++) {
            System.out.println((i + 1) + ") " + trackableParcels.get(i).toString());
        }

        System.out.println("Выберите номер посылки, которую хотите отследить.");
        int number = Integer.parseInt(scanner.nextLine());
        while (number < 1 || number > trackableParcels.size()) {
            System.out.println("Неверный выбор.");
            number = Integer.parseInt(scanner.nextLine());
        }

        System.out.println("Введите новое местоположение посылки");
        String newLocation = scanner.nextLine();
        trackableParcels.get(number - 1).reportStatus(newLocation);
    }

    private static void showBoxes() {
        MenuPrinter.showBoxesTypeMenu();
        int boxChoice = Integer.parseInt(scanner.nextLine());
        while (boxChoice < 0 || boxChoice > 3) {
            System.out.println("Неверный выбор.");
            boxChoice = Integer.parseInt(scanner.nextLine());
        }

        switch (boxChoice) {
            case 1:
                standardParcelsBox.printAllParcels();
                break;
            case 2:
                fragileParcelBox.printAllParcels();
                break;
            case 3:
                perishableParcelBox.printAllParcels();
                break;
            case 0:
                return;
            default:
                System.out.println("Неверный выбор.");
        }

    }


    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int allDeliveriesCost = 0;
        for (Parcel parcel : allParcels) {
            allDeliveriesCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость всех доставок - " + allDeliveriesCost);
    }

}
