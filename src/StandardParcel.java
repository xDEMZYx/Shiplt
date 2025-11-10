public class StandardParcel extends Parcel{

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description,weight,deliveryAddress,sendDay);
    }

    @Override
    public int calculateDeliveryCost() {
        return weight * STANDARD_PARCEL_PRICE;
    }
}
