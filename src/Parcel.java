public abstract class Parcel {

    protected static final int STANDARD_PARCEL_PRICE = 2;
    protected static final int PERISHABLE_PARCEL_PRICE = 3;
    protected static final int FRAGILE_PARCEL_PRICE = 4;

    protected String description;
    protected int weight;
    protected String deliveryAddress;
    protected int sendDay;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    protected void packageItem() {
        System.out.println("Посылка " + description + " упакована");
    }

    protected void deliver() {
        System.out.println("Посылка " + description + " доставлена по адресу " + deliveryAddress);
    }

    protected abstract int calculateDeliveryCost();

    public int getWeight() {
        return weight;
    }
    public String getDescription() {
        return description;
    }
}