import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private int maxWeight;
    private int currentWeight = 0;
    private List<T> parcels = new ArrayList<>();

    public ParcelBox(int maxWeigth) {
        this.maxWeight = maxWeigth;
    }

    public void addParcel(T parcel) {
        int newWeight = currentWeight + parcel.getWeight();
        if (newWeight > maxWeight) {
            System.out.println("Превышен максимальный вес коробки. Посылка не добавлена.");
        } else {
            parcels.add(parcel);
            currentWeight = newWeight;
        }
    }

    public List<T> getAllParcels() {
        return parcels;
    }
}
