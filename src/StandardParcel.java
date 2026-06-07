public class StandardParcel extends Parcel {

    private static int deliveryBaseCost = 2;

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public int calculateDeliveryCost() {
        return deliveryBaseCost*weight;
    }

    @Override
    public String toString() {
        return "Посылка " + description + ", вес - " + weight + ", адрес назначения - " + deliveryAddress + ", день " +
                "отправки - " + sendDay;
    }

}
