import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {

    private int maxWeight;
    private List<T> parcelsInBox = new ArrayList<>();


    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public boolean addParcel(T parcel) {
        if ((getCurrentWeight() + parcel.getWeight()) > maxWeight) {
            return false; //Посылка не поместилась
        }

        parcelsInBox.add(parcel);
        return true;     //Посылка поместилась
    }

    public void getAllParcels() {
        parcelsInBox.clear(); //Освобождаем коробку от посылок ( в общих списках основного класса она остается )
    }

    public int getCurrentWeight() {
        int сurrentWeight = 0;
        for (T parcel : parcelsInBox) {
            сurrentWeight += parcel.getWeight();
        }
        return сurrentWeight;
    }

    public void printAllParcels() {
        if (parcelsInBox.isEmpty()) {
            System.out.println("В коробке нет посылок");
            return;
        }

        for (T parcel : parcelsInBox) {
            System.out.println(parcel);
        }
    }

}
