import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ParcelTest {

    @Test
    public void testStandard() {
        StandardParcel standardParcel = new StandardParcel("Моторное масло", 6, "ул. Пушкина, д. 10", 4);
        Assertions.assertEquals( 2*6 , standardParcel.calculateDeliveryCost(), "Стоимость доставки должна быть 12");
    }

    @Test
    public void testFragile() {
        FragileParcel fragileParcel = new FragileParcel("Гитара", 4, "ул. Пушкина, д. 10", 4);
        Assertions.assertEquals( 4*4 , fragileParcel.calculateDeliveryCost(), "Стоимость доставки должна быть 16");
    }

    @Test
    public void testPerishable() {
        PerishableParcel perishableParcel = new PerishableParcel("Пирог", 1, "ул. Пушкина, д. 10", 4, 2);
        Assertions.assertEquals( 3*1 , perishableParcel.calculateDeliveryCost(), "Стоимость доставки должна быть 3");
        Assertions.assertTrue( perishableParcel.isExpired(6), "К этому дню посылка должна была испортиться ( " +
                "граничное значение )");
        Assertions.assertTrue( perishableParcel.isExpired(7), "К этому дню посылка должна была испортиться");
        Assertions.assertFalse( perishableParcel.isExpired(5), "К этому дню посылка должна быть еще пригодной");
    }


}
