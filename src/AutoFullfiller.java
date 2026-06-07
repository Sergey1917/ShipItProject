import java.util.List;

//Раскомментирование строчки AutoFullfiller.fullfill(...) добавляет тестовые данные в списки и коробки

public class AutoFullfiller {

    public static void fullfill(List<Parcel> allParcels,
                                List<Trackable> trackableParcels,
                                ParcelBox<StandardParcel> standardParcelsBox,
                                ParcelBox<FragileParcel> fragileParcelBox,
                                ParcelBox<PerishableParcel> perishableParcelBox) {

        StandardParcel p1 = new StandardParcel("Книги и учебники", 15, "ул. Пушкина, д. 10", 3);
        StandardParcel p2 = new StandardParcel("Строительные смеси", 45, "пр. Ленина, д. 45", 5);
        StandardParcel p3 = new StandardParcel("Набор гантелей", 35, "ул. Чехова, д. 12", 12);

        FragileParcel p4 = new FragileParcel("Зеркало напольное", 50, "ул. Гагарина, д. 5", 1);
        FragileParcel p5 = new FragileParcel("Фарфоровый сервиз", 12, "ул. Новая, д. 8", 18);
        FragileParcel p6 = new FragileParcel("Аквариум стеклянный", 28, "ул. Строителей, д. 23", 22);

        PerishableParcel p7 = new PerishableParcel("Свежая клубника", 8, "ул. Садовая, д. 14", 7, 3);
        PerishableParcel p8 = new PerishableParcel("Охлажденное мясо", 82, "ул. Мира, д. 3", 29, 2);
        PerishableParcel p9 = new PerishableParcel("Молочные продукты", 10, "ул. Полевая, д. 1", 20, 5);

        allParcels.add(p1);
        allParcels.add(p2);
        allParcels.add(p3);
        allParcels.add(p4);
        allParcels.add(p5);
        allParcels.add(p6);
        allParcels.add(p7);
        allParcels.add(p8);
        allParcels.add(p9);

        trackableParcels.add(p4);
        trackableParcels.add(p5);
        trackableParcels.add(p6);

        standardParcelsBox.addParcel(p1);
        standardParcelsBox.addParcel(p2);
        standardParcelsBox.addParcel(p3);

        fragileParcelBox.addParcel(p4);
        fragileParcelBox.addParcel(p5);
        fragileParcelBox.addParcel(p6);

        perishableParcelBox.addParcel(p7);
        perishableParcelBox.addParcel(p8);
        perishableParcelBox.addParcel(p9);

    }

}
