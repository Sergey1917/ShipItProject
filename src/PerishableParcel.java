public class PerishableParcel extends Parcel {

    private static int deliveryBaseCost = 3;
    private int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    public int calculateDeliveryCost() {
        return deliveryBaseCost*weight;
    }

    public boolean isExpired(int currentDay) {
        return (sendDay + timeToLive) <= currentDay; //Посылка испортилась, если условие верно
    }

    @Override
    public String toString() {
        return "Посылка " + description + ", вес - " + weight + ", адрес назначения - " + deliveryAddress + ", день " +
                "отправки - " + sendDay + ", время годности ( дней ) - " + timeToLive;
    }

}
