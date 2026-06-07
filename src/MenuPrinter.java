public abstract class MenuPrinter {

//Сделал отдельный класс для печати меню


    public static void showMainMenu() {
        System.out.println("—".repeat(40));
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Отследить посылку с трекером");
        System.out.println("5 — Показать содержимое коробок");
        System.out.println("0 — Завершить");
    }


    public static void showParcelTypeMenu() {
        System.out.println("—".repeat(40));
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная посылка");
        System.out.println("2 — Хрупкая посылка");
        System.out.println("3 — Скоропортящаяся посылка");
        System.out.println("0 — Назад");

    }

    public static void showBoxesTypeMenu() {
        System.out.println("—".repeat(40));
        System.out.println("Какую коробку хотите посмотреть?");
        System.out.println("1 — Коробка со стандартными посылками");
        System.out.println("2 — Коробка с хрупкими посылками");
        System.out.println("3 — Коробка со скоропортящимися посылками");
        System.out.println("0 — Назад");

    }

}
