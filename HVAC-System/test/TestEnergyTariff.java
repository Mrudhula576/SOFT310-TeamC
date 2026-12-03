package test;
import src.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class TestEnergyTariff
{
    private EnergyTariff tariff;

    @BeforeEach
    public void init()
    {
        tariff = new EnergyTariff();
    }

    /**
     * E1, S1, branch B1, P01, D1, BVA B02
     * Input: -1.0 kWh
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testCalculateBillBelowMinimum()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> tariff.calculateBill(-1.0));
    }

    /**
     * E2, S2, branch B3, P03, D3
     * Input: 50.0 kWh
     * Expected output: 5.00
     */
    @Test
    public void testCalculateBillTierOne()
    {
        double bill = tariff.calculateBill(50.0);
        Assertions.assertEquals(5.00, bill, 0.000001);
    }

    /**
     * E3, S3, branch B4, P04, D4, BVA B01
     * Input: 250.0 kWh
     * Expected output: 32.50
     */
    @Test
    public void testCalculateBillTierTwo()
    {
        double bill = tariff.calculateBill(250.0);
        Assertions.assertEquals(32.50, bill, 0.000001);
    }

    /**
     * E4, S4, branch B5, P05, D5
     * Input: 600.0 kWh
     * Expected output: 95.00
     */
    @Test
    public void testCalculateBillTierThree()
    {
        double bill = tariff.calculateBill(600.0);
        Assertions.assertEquals(95.00, bill, 0.000001);
    }

    /**
     * E5, branch B2, P02, D2, BVA B07
     * Input: 10001.0 kWh
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testCalculateBillAboveMaximum()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> tariff.calculateBill(10001.0));
    }

    /**
     * B03
     * Input: 0.0 kWh
     * Expected output: 0.00
     */
    @Test
    public void testCalculateBillMinimum()
    {
        double bill = tariff.calculateBill(0.0);
        Assertions.assertEquals(0.00, bill, 0.000001);
    }

    /**
     * B04
     * Input: 1.0 kWh
     * Expected output: 0.10
     */
    @Test
    public void testCalculateBillJustAboveMinimum()
    {
        double bill = tariff.calculateBill(1.0);
        Assertions.assertEquals(0.10, bill, 0.000001);
    }

    /**
     * B05
     * Input: 9999.0 kWh
     * Expected output: 2444.75
     */
    @Test
    public void testCalculateBillJustBelowMaximum()
    {
        double bill = tariff.calculateBill(9999.0);
        Assertions.assertEquals(2444.75, bill, 0.000001);
    }

    /**
     * B06
     * Input: 10000.0 kWh
     * Expected output: 2445.00
     */
    @Test
    public void testCalculateBillMaximum()
    {
        double bill = tariff.calculateBill(10000.0);
        Assertions.assertEquals(2445.00, bill, 0.000001);
    }

    /**
     * Tier boundary T01
     * Input: 99.0 kWh
     * Expected output: 9.90
     */
    @Test
    public void testCalculateBillAt99KWh()
    {
        double bill = tariff.calculateBill(99.0);
        Assertions.assertEquals(9.90, bill, 0.000001);
    }

    /**
     * Tier boundary T02
     * Input: 100.0 kWh
     * Expected output: 10.00
     */
    @Test
    public void testCalculateBillAt100KWh()
    {
        double bill = tariff.calculateBill(100.0);
        Assertions.assertEquals(10.00, bill, 0.000001);
    }

    /**
     * Tier boundary T03
     * Input: 101.0 kWh
     * Expected output: 10.15
     */
    @Test
    public void testCalculateBillAt101KWh()
    {
        double bill = tariff.calculateBill(101.0);
        Assertions.assertEquals(10.15, bill, 0.000001);
    }

    /**
     * Tier boundary T04
     * Input: 499.0 kWh
     * Expected output: 69.85
     */
    @Test
    public void testCalculateBillAt499KWh()
    {
        double bill = tariff.calculateBill(499.0);
        Assertions.assertEquals(69.85, bill, 0.000001);
    }

    /**
     * Tier boundary T05
     * Input: 500.0 kWh
     * Expected output: 70.00
     */
    @Test
    public void testCalculateBillAt500KWh()
    {
        double bill = tariff.calculateBill(500.0);
        Assertions.assertEquals(70.00, bill, 0.000001);
    }

    /**
     * Tier boundary T06
     * Input: 501.0 kWh
     * Expected output: 70.25
     */
    @Test
    public void testCalculateBillAt501KWh()
    {
        double bill = tariff.calculateBill(501.0);
        Assertions.assertEquals(70.25, bill, 0.000001);
    }

    /**
     * Partial mocking with a spy
     * Input: 100.0 kWh and 350.0 kWh
     * Expected output: stubbed bill of 0.00 and calculated bill of 47.50
     */
    @Test
    public void testCalculateBillWithPartialMocking()
    {
        EnergyTariff tariffSpy = Mockito.spy(tariff);
        Mockito.doReturn(0.0).when(tariffSpy).calculateBill(100.0);

        Assertions.assertEquals(0.0, tariffSpy.calculateBill(100.0), 0.001);
        Assertions.assertEquals(47.50, tariffSpy.calculateBill(350.0), 0.001);
    }
}
