public class FragileParcel extends Parcel implements Trackable {

    private static int deliveryBaseCost = 4;

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка " + description + " изменила местоположение на " + newLocation);
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка " + description + " обёрнута в защитную плёнку");
        super.packageItem();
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
