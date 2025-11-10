import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestParcel {
    @Test
    public void standardCalculateDeliveryCost() {
        StandardParcel standardParcel = new StandardParcel(
                "Описание",
                10,
                "Адрес",
                4);
        Assertions.assertEquals(20, standardParcel.calculateDeliveryCost());
    }

    @Test
    public void perishableCalculateDeliveryCost() {
        PerishableParcel perishableParcel = new PerishableParcel(
                "Описание",
                20,
                "Адрес",
                4,
                6);
        Assertions.assertEquals(60, perishableParcel.calculateDeliveryCost());
    }

    @Test
    public void fragileCalculateDeliveryCost() {
        FragileParcel fragileParcel = new FragileParcel(
                "Описание",
                5,
                "Адрес",
                4);
        Assertions.assertEquals(20, fragileParcel.calculateDeliveryCost());
    }

    @Test
    void testParcelCostWithZeroWeight() {
        StandardParcel standardParcel = new StandardParcel("Описание",
                0,
                "Адрес",
                1);
        Assertions.assertEquals(0, standardParcel.calculateDeliveryCost());
    }

    @Test
    public void testIsExpiredFalse() {
        PerishableParcel perishableParcel = new PerishableParcel("Описание",
                20,
                "Адрес",
                10,
                12);
        int currentDay = 20;
        Assertions.assertFalse(perishableParcel.isExpired(currentDay));
    }

    @Test
    public void testIsExpiredTrue() {
        PerishableParcel perishableParcel = new PerishableParcel("Описание",
                20,
                "Адрес",
                5,
                3);
        int currentDay = 10;
        Assertions.assertTrue(perishableParcel.isExpired(currentDay));
    }

    @Test
    public void testIsExpiredBorder() {
        PerishableParcel perishableParcel = new PerishableParcel("Описание",
                20,
                "Адрес",
                25,
                25);
        int currentDay = 50;
        Assertions.assertFalse(perishableParcel.isExpired(currentDay));
    }
}
