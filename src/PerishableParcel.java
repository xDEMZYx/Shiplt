public class PerishableParcel extends Parcel{

    protected int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description,weight,deliveryAddress,sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    public int calculateDeliveryCost() {
        return weight * PERISHABLE_PARCEL_PRICE;
    }

    public boolean isExpired(int currentDay) {
        if ((sendDay + timeToLive) >= currentDay) {
            return false;
        } else {
            return true;
        }
    }
}
