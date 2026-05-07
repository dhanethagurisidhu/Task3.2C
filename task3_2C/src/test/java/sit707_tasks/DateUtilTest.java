package sit707_tasks;

import org.junit.Assert;
import org.junit.Test;

public class DateUtilTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "225138489";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Gursharanpreet Singh Sidhu";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testMaxJanuary31ShouldIncrementToFebruary1() {
        DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("31 January increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testMaxJanuary31ShouldDecrementToJanuary30() {
        DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("31 January decrement > " + date);
        date.decrement();
        System.out.println(date);

        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testMinJanuary1ShouldIncrementToJanuary2() {
        DateUtil date = new DateUtil(1, 1, 2024);
        System.out.println("1 January increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(2, date.getDay());
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testMinJanuary1ShouldDecrementToDecember31PreviousYear() {
        DateUtil date = new DateUtil(1, 1, 2024);
        System.out.println("1 January decrement > " + date);
        date.decrement();
        System.out.println(date);

        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(12, date.getMonth());
        Assert.assertEquals(2023, date.getYear());
    }

    @Test
    public void testNormalDayShouldIncrementByOneDay() {
        DateUtil date = new DateUtil(15, 6, 1994);
        System.out.println("Normal day increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(1994, date.getYear());
    }

    @Test
    public void testNormalDayShouldDecrementByOneDay() {
        DateUtil date = new DateUtil(15, 6, 1994);
        System.out.println("Normal day decrement > " + date);
        date.decrement();
        System.out.println(date);

        Assert.assertEquals(14, date.getDay());
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(1994, date.getYear());
    }

    @Test
    public void testThirtyDayMonthShouldIncrementToNextMonth() {
        DateUtil date = new DateUtil(30, 6, 1994);
        System.out.println("30 June increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(7, date.getMonth());
        Assert.assertEquals(1994, date.getYear());
    }

    @Test
    public void testThirtyDayMonthShouldDecrementToPreviousDay() {
        DateUtil date = new DateUtil(30, 6, 1994);
        System.out.println("30 June decrement > " + date);
        date.decrement();
        System.out.println(date);

        Assert.assertEquals(29, date.getDay());
        Assert.assertEquals(6, date.getMonth());
        Assert.assertEquals(1994, date.getYear());
    }

    @Test
    public void testThirtyOneDayMonthShouldIncrementToNextMonth() {
        DateUtil date = new DateUtil(31, 3, 2024);
        System.out.println("31 March increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(4, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testFebruaryLeapYearShouldIncrementToFeb29() {
        DateUtil date = new DateUtil(28, 2, 2024);
        System.out.println("28 February leap year increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(29, date.getDay());
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testFebruaryLeapYearFeb29ShouldIncrementToMarch1() {
        DateUtil date = new DateUtil(29, 2, 2024);
        System.out.println("29 February leap year increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(3, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test
    public void testFebruaryNonLeapYearShouldIncrementToMarch1() {
        DateUtil date = new DateUtil(28, 2, 2023);
        System.out.println("28 February non-leap year increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(3, date.getMonth());
        Assert.assertEquals(2023, date.getYear());
    }

    @Test
    public void testDecember31ShouldIncrementToNextYear() {
        DateUtil date = new DateUtil(31, 12, 2023);
        System.out.println("31 December increment > " + date);
        date.increment();
        System.out.println(date);

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(2024, date.getYear());
    }

    @Test(expected = RuntimeException.class)
    public void testInvalidDateJune31ShouldThrowException() {
        new DateUtil(31, 6, 1994);
    }

    @Test(expected = RuntimeException.class)
    public void testInvalidDateFebruary30ShouldThrowException() {
        new DateUtil(30, 2, 2024);
    }

    @Test(expected = RuntimeException.class)
    public void testInvalidYearShouldThrowException() {
        new DateUtil(15, 6, 2025);
    }
}