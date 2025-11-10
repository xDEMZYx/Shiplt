import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class TestBox {
    private ParcelBox<StandardParcel> box;

    @BeforeEach
    void setUp() {
        box = new ParcelBox<>(50);
    }

    @Test
    void testAddParcel() {
        StandardParcel parcel = new StandardParcel(
                "Описание",
                10,
                "Адрес",
                1);
        box.addParcel(parcel);
        Assertions.assertEquals(1, box.getAllParcels().size());
        Assertions.assertTrue(box.getAllParcels().contains(parcel));
    }

    @Test
    void testAddParcelEmpty() {
        StandardParcel parcel = new StandardParcel(
                "Описание",
                60,
                "Адрес",
                1);
        box.addParcel(parcel);
        Assertions.assertEquals(0, box.getAllParcels().size());
    }

    @Test
    void testAdd2Parcels() {
        StandardParcel parcel1 = new StandardParcel(
                "Описание 1",
                15,
                "Адрес",
                1);
        StandardParcel parcel2 = new StandardParcel(
                "Описание 2",
                20,
                "Адрес",
                1);
        box.addParcel(parcel1);
        box.addParcel(parcel2);
        Assertions.assertEquals(2, box.getAllParcels().size());
    }

    @Test
    void testMaxWeight() {
        StandardParcel parcel = new StandardParcel(
                "Описание",
                50,
                "Адрес",
                1);
        box.addParcel(parcel);
        Assertions.assertEquals(1, box.getAllParcels().size());
    }

    @Test
    void testOverMaxWeight() {
        StandardParcel parcel1 = new StandardParcel(
                "Описание 1",
                40,
                "Адрес",
                1);
        StandardParcel parcel2 = new StandardParcel(
                "Описание 2",
                15,
                "Адрес",
                1);
        box.addParcel(parcel1);
        box.addParcel(parcel2);
        Assertions.assertEquals(1, box.getAllParcels().size());
    }
}
