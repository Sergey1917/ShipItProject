import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ParcelBoxTest {

    @Test
    public void testMaxWeight() {

        ParcelBox<StandardParcel> standardParcelsBox = new ParcelBox<>(100);
        standardParcelsBox.addParcel(new StandardParcel("Шкаф", 50, "пр. Ленина, д. 45", 5));

        StandardParcel chair = new StandardParcel("Стул", 49, "пр. Ленина, д. 45", 5);
        Assertions.assertTrue(standardParcelsBox.addParcel(chair), "Посылки 50+49 кг должны поместиться");

        StandardParcel book = new StandardParcel("Стул", 1, "пр. Ленина, д. 45", 5);
        Assertions.assertTrue(standardParcelsBox.addParcel(book), "Посылки 50+49+1 кг должны поместиться");

        StandardParcel plasticine = new StandardParcel("Набор для лепки", 1, "пр. Ленина, д. 45", 5);
        Assertions.assertFalse(standardParcelsBox.addParcel(plasticine), "Посылки 50+49+1+1 кг не должны поместиться");

    }

    //У коробок другого типа идентичная логика для лимита веса, не проверяем их

}
