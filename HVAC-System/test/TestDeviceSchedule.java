package test;
import src.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class TestDeviceSchedule
{
    private DeviceSchedule daytime;
    private DeviceSchedule overnight;

    @BeforeEach
    public void init()
    {
        daytime = new DeviceSchedule(8, 18, 20);
        overnight = new DeviceSchedule(22, 6, 20);
    }

    /**
     * BVA C01
     * Input: schedule (8, 18, 23), current hours 8 and 18
     * Expected output: 23 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart8End18Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 18, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C02
     * Input: schedule (-1, 18, 23)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStartMinus1End18Temp23()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(-1, 18, 23));
    }

    /**
     * BVA C03
     * Input: schedule (0, 18, 23), current hours 0 and 18
     * Expected output: 23 target temperature, schedule.isWithinSchedule(0) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart0End18Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(0, 18, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(0));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C04
     * Input: schedule (1, 18, 23), current hours 1 and 18
     * Expected output: 23 target temperature, schedule.isWithinSchedule(1) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart1End18Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(1, 18, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(1));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C05
     * Input: schedule (22, 18, 23), current hours 22 and 18
     * Expected output: 23 target temperature, schedule.isWithinSchedule(22) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart22End18Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(22, 18, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(22));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C06
     * Input: schedule (23, 18, 23), current hours 23 and 18
     * Expected output: 23 target temperature, schedule.isWithinSchedule(23) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart23End18Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(23, 18, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(23));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C07
     * Input: schedule (24, 18, 23)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStart24End18Temp23()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(24, 18, 23));
    }

    /**
     * BVA C08
     * Input: schedule (8, -1, 23)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStart8EndMinus1Temp23()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(8, -1, 23));
    }

    /**
     * BVA C09
     * Input: schedule (8, 0, 23), current hours 8 and 0
     * Expected output: 23 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(0) returns true
     */
    @Test
    public void testConstructorStart8End0Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 0, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(0));
    }

    /**
     * BVA C10
     * Input: schedule (8, 1, 23), current hours 8 and 1
     * Expected output: 23 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(1) returns true
     */
    @Test
    public void testConstructorStart8End1Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 1, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(1));
    }

    /**
     * BVA C11
     * Input: schedule (8, 22, 23), current hours 8 and 22
     * Expected output: 23 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(22) returns true
     */
    @Test
    public void testConstructorStart8End22Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 22, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(22));
    }

    /**
     * BVA C12
     * Input: schedule (8, 23, 23), current hours 8 and 23
     * Expected output: 23 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(23) returns true
     */
    @Test
    public void testConstructorStart8End23Temp23()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 23, 23);
        Assertions.assertEquals(23, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(23));
    }

    /**
     * BVA C13
     * Input: schedule (8, 24, 23)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStart8End24Temp23()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(8, 24, 23));
    }

    /**
     * BVA C14, ECP C6, statement/branch/path C2
     * Input: schedule (8, 18, 15)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStart8End18Temp15()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(8, 18, 15));
    }

    /**
     * BVA C15
     * Input: schedule (8, 18, 16), current hours 8 and 18
     * Expected output: 16 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart8End18Temp16()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 18, 16);
        Assertions.assertEquals(16, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C16
     * Input: schedule (8, 18, 17), current hours 8 and 18
     * Expected output: 17 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart8End18Temp17()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 18, 17);
        Assertions.assertEquals(17, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C17
     * Input: schedule (8, 18, 29), current hours 8 and 18
     * Expected output: 29 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart8End18Temp29()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 18, 29);
        Assertions.assertEquals(29, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C18
     * Input: schedule (8, 18, 30), current hours 8 and 18
     * Expected output: 30 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart8End18Temp30()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 18, 30);
        Assertions.assertEquals(30, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * BVA C19, ECP C7
     * Input: schedule (8, 18, 31)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStart8End18Temp31()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(8, 18, 31));
    }

    /**
     * ECP C1, statement/branch/path C3, data flow D1
     * Input: schedule (8, 18, 20), current hours 8 and 18
     * Expected output: 20 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(18) returns true
     */
    @Test
    public void testConstructorStart8End18Temp20()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 18, 20);
        Assertions.assertEquals(20, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(18));
    }

    /**
     * ECP C2, statement/branch/path C1
     * Input: schedule (-1, 18, 20)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStartMinus1End18Temp20()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(-1, 18, 20));
    }

    /**
     * ECP C3
     * Input: schedule (24, 18, 20)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStart24End18Temp20()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(24, 18, 20));
    }

    /**
     * ECP C4
     * Input: schedule (8, -1, 20)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStart8EndMinus1Temp20()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(8, -1, 20));
    }

    /**
     * ECP C5
     * Input: schedule (8, 24, 20)
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testConstructorStart8End24Temp20()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new DeviceSchedule(8, 24, 20));
    }

    /**
     * ECP C8
     * Input: schedule (22, 6, 20), current hours 22 and 6
     * Expected output: 20 target temperature, schedule.isWithinSchedule(22) returns true, schedule.isWithinSchedule(6) returns true
     */
    @Test
    public void testConstructorStart22End6Temp20()
    {
        DeviceSchedule schedule = new DeviceSchedule(22, 6, 20);
        Assertions.assertEquals(20, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(22));
        Assertions.assertTrue(schedule.isWithinSchedule(6));
    }

    /**
     * ECP C9
     * Input: schedule (8, 8, 20), current hour 8 (checked twice)
     * Expected output: 20 target temperature, schedule.isWithinSchedule(8) returns true, schedule.isWithinSchedule(8) returns true
     */
    @Test
    public void testConstructorStart8End8Temp20()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 8, 20);
        Assertions.assertEquals(20, schedule.getTargetTemperature());
        Assertions.assertTrue(schedule.isWithinSchedule(8));
        Assertions.assertTrue(schedule.isWithinSchedule(8));
    }

    /**
     * BVA H01, ECP S6
     * Input: schedule (8, 18, 20), current hour -1
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testSchedule8To18AtMinus1()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> daytime.isWithinSchedule(-1));
    }

    /**
     * BVA H02
     * Input: schedule (8, 18, 20), current hour 0
     * Expected output: daytime.isWithinSchedule(0) returns false
     */
    @Test
    public void testSchedule8To18At0()
    {
        Assertions.assertFalse(daytime.isWithinSchedule(0));
    }

    /**
     * BVA H03
     * Input: schedule (8, 18, 20), current hour 1
     * Expected output: daytime.isWithinSchedule(1) returns false
     */
    @Test
    public void testSchedule8To18At1()
    {
        Assertions.assertFalse(daytime.isWithinSchedule(1));
    }

    /**
     * BVA H04
     * Input: schedule (8, 18, 20), current hour 12
     * Expected output: daytime.isWithinSchedule(12) returns true
     */
    @Test
    public void testSchedule8To18At12()
    {
        Assertions.assertTrue(daytime.isWithinSchedule(12));
    }

    /**
     * BVA H05
     * Input: schedule (8, 18, 20), current hour 22
     * Expected output: daytime.isWithinSchedule(22) returns false
     */
    @Test
    public void testSchedule8To18At22()
    {
        Assertions.assertFalse(daytime.isWithinSchedule(22));
    }

    /**
     * BVA H06
     * Input: schedule (8, 18, 20), current hour 23
     * Expected output: daytime.isWithinSchedule(23) returns false
     */
    @Test
    public void testSchedule8To18At23()
    {
        Assertions.assertFalse(daytime.isWithinSchedule(23));
    }

    /**
     * BVA H07, ECP S7, statement S1, branch S1, path S1, data flow D6
     * Input: schedule (8, 18, 20), current hour 24
     * Expected output: IllegalArgumentException
     */
    @Test
    public void testSchedule8To18At24()
    {
        Assertions.assertThrows(IllegalArgumentException.class, () -> daytime.isWithinSchedule(24));
    }

    /**
     * BVA T01
     * Input: schedule (8, 18, 20), current hour 7
     * Expected output: daytime.isWithinSchedule(7) returns false
     */
    @Test
    public void testSchedule8To18At7()
    {
        Assertions.assertFalse(daytime.isWithinSchedule(7));
    }

    /**
     * BVA T02
     * Input: schedule (8, 18, 20), current hour 8
     * Expected output: daytime.isWithinSchedule(8) returns true
     */
    @Test
    public void testSchedule8To18At8()
    {
        Assertions.assertTrue(daytime.isWithinSchedule(8));
    }

    /**
     * BVA T03
     * Input: schedule (8, 18, 20), current hour 9
     * Expected output: daytime.isWithinSchedule(9) returns true
     */
    @Test
    public void testSchedule8To18At9()
    {
        Assertions.assertTrue(daytime.isWithinSchedule(9));
    }

    /**
     * BVA T04
     * Input: schedule (8, 18, 20), current hour 17
     * Expected output: daytime.isWithinSchedule(17) returns true
     */
    @Test
    public void testSchedule8To18At17()
    {
        Assertions.assertTrue(daytime.isWithinSchedule(17));
    }

    /**
     * BVA T05
     * Input: schedule (8, 18, 20), current hour 18
     * Expected output: daytime.isWithinSchedule(18) returns true
     */
    @Test
    public void testSchedule8To18At18()
    {
        Assertions.assertTrue(daytime.isWithinSchedule(18));
    }

    /**
     * BVA T06, branch S3
     * Input: schedule (8, 18, 20), current hour 19
     * Expected output: daytime.isWithinSchedule(19) returns false
     */
    @Test
    public void testSchedule8To18At19()
    {
        Assertions.assertFalse(daytime.isWithinSchedule(19));
    }

    /**
     * BVA T07
     * Input: schedule (22, 6, 20), current hour 21
     * Expected output: overnight.isWithinSchedule(21) returns false
     */
    @Test
    public void testSchedule22To6At21()
    {
        Assertions.assertFalse(overnight.isWithinSchedule(21));
    }

    /**
     * BVA T08
     * Input: schedule (22, 6, 20), current hour 22
     * Expected output: overnight.isWithinSchedule(22) returns true
     */
    @Test
    public void testSchedule22To6At22()
    {
        Assertions.assertTrue(overnight.isWithinSchedule(22));
    }

    /**
     * BVA T09, ECP S3, statement S3, branch S4, path S4, data flow D3
     * Input: schedule (22, 6, 20), current hour 23
     * Expected output: overnight.isWithinSchedule(23) returns true
     */
    @Test
    public void testSchedule22To6At23()
    {
        Assertions.assertTrue(overnight.isWithinSchedule(23));
    }

    /**
     * BVA T10
     * Input: schedule (22, 6, 20), current hour 0
     * Expected output: overnight.isWithinSchedule(0) returns true
     */
    @Test
    public void testSchedule22To6At0()
    {
        Assertions.assertTrue(overnight.isWithinSchedule(0));
    }

    /**
     * BVA T11
     * Input: schedule (22, 6, 20), current hour 5
     * Expected output: overnight.isWithinSchedule(5) returns true
     */
    @Test
    public void testSchedule22To6At5()
    {
        Assertions.assertTrue(overnight.isWithinSchedule(5));
    }

    /**
     * BVA T12
     * Input: schedule (22, 6, 20), current hour 6
     * Expected output: overnight.isWithinSchedule(6) returns true
     */
    @Test
    public void testSchedule22To6At6()
    {
        Assertions.assertTrue(overnight.isWithinSchedule(6));
    }

    /**
     * BVA T13
     * Input: schedule (22, 6, 20), current hour 7
     * Expected output: overnight.isWithinSchedule(7) returns false
     */
    @Test
    public void testSchedule22To6At7()
    {
        Assertions.assertFalse(overnight.isWithinSchedule(7));
    }

    /**
     * BVA T14
     * Input: schedule (10, 10, 20), current hour 9
     * Expected output: schedule.isWithinSchedule(9) returns false
     */
    @Test
    public void testSchedule10To10At9()
    {
        DeviceSchedule schedule = new DeviceSchedule(10, 10, 20);
        Assertions.assertFalse(schedule.isWithinSchedule(9));
    }

    /**
     * BVA T15
     * Input: schedule (10, 10, 20), current hour 10
     * Expected output: schedule.isWithinSchedule(10) returns true
     */
    @Test
    public void testSchedule10To10At10()
    {
        DeviceSchedule schedule = new DeviceSchedule(10, 10, 20);
        Assertions.assertTrue(schedule.isWithinSchedule(10));
    }

    /**
     * BVA T16
     * Input: schedule (10, 10, 20), current hour 11
     * Expected output: schedule.isWithinSchedule(11) returns false
     */
    @Test
    public void testSchedule10To10At11()
    {
        DeviceSchedule schedule = new DeviceSchedule(10, 10, 20);
        Assertions.assertFalse(schedule.isWithinSchedule(11));
    }

    /**
     * ECP S1, statement S2, branch S2, path S2, data flow D2
     * Input: schedule (8, 18, 20), current hour 10
     * Expected output: daytime.isWithinSchedule(10) returns true
     */
    @Test
    public void testSchedule8To18At10()
    {
        Assertions.assertTrue(daytime.isWithinSchedule(10));
    }

    /**
     * ECP S2, path S3
     * Input: schedule (8, 18, 20), current hour 20
     * Expected output: daytime.isWithinSchedule(20) returns false
     */
    @Test
    public void testSchedule8To18At20()
    {
        Assertions.assertFalse(daytime.isWithinSchedule(20));
    }

    /**
     * ECP S4, data flow D5
     * Input: schedule (22, 6, 20), current hour 2
     * Expected output: overnight.isWithinSchedule(2) returns true
     */
    @Test
    public void testSchedule22To6At2()
    {
        Assertions.assertTrue(overnight.isWithinSchedule(2));
    }

    /**
     * ECP S5, branch S6, path S5
     * Input: schedule (22, 6, 20), current hour 12
     * Expected output: overnight.isWithinSchedule(12) returns false
     */
    @Test
    public void testSchedule22To6At12()
    {
        Assertions.assertFalse(overnight.isWithinSchedule(12));
    }

    /**
     * ECP S8
     * Input: schedule (8, 18, 20), current hour 6
     * Expected output: daytime.isWithinSchedule(6) returns false
     */
    @Test
    public void testSchedule8To18At6()
    {
        Assertions.assertFalse(daytime.isWithinSchedule(6));
    }

    /**
     * ECP S9, path S6
     * Input: schedule (8, 8, 20), current hour 8
     * Expected output: schedule.isWithinSchedule(8) returns true
     */
    @Test
    public void testSchedule8To8At8()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 8, 20);
        Assertions.assertTrue(schedule.isWithinSchedule(8));
    }

    /**
     * ECP S10, path S7
     * Input: schedule (8, 8, 20), current hour 9
     * Expected output: schedule.isWithinSchedule(9) returns false
     */
    @Test
    public void testSchedule8To8At9()
    {
        DeviceSchedule schedule = new DeviceSchedule(8, 8, 20);
        Assertions.assertFalse(schedule.isWithinSchedule(9));
    }

    /**
     * branch S5
     * Input: schedule (22, 6, 20), current hour 3
     * Expected output: overnight.isWithinSchedule(3) returns true
     */
    @Test
    public void testSchedule22To6At3()
    {
        Assertions.assertTrue(overnight.isWithinSchedule(3));
    }

    /**
     * Getter G1 in the statement, path and ECP plans. Data flow D4.
     * Input: schedule (8, 18, 20)
     * Expected output: 20 target temperature
     */
    @Test
    public void testGetTargetTemperature()
    {
        Assertions.assertEquals(20, daytime.getTargetTemperature());
    }

    /**
     * Partial mocking with a spy
     * Input: overnight schedule (22, 6, 20), current hours 12 and 23
     * Expected output: true for the stubbed hour 12 and true for the real hour 23
     */
    @Test
    public void testOvernightScheduleWithPartialMocking()
    {
        DeviceSchedule schedule = Mockito.spy(overnight);
        Mockito.doReturn(true).when(schedule).isWithinSchedule(12);

        Assertions.assertTrue(schedule.isWithinSchedule(12));
        Assertions.assertTrue(schedule.isWithinSchedule(23));
    }
}
