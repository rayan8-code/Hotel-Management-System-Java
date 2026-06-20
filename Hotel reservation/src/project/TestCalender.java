package project;
public class TestCalender {
    public static void main(String[] args) {
        String today = Calender.getTodayDate();
        System.out.println("Today is: " + today);

        // Test getDaysBetween()
        String checkIn = "2025-06-01";
        String checkOut = "2025-06-05";
        long days = Calender.getDaysBetween(checkIn, checkOut);
        System.out.println("Days between " + checkIn + " and " + checkOut + " is: " + days);

        // Test when checkIn and checkOut are the same day
        long sameDay = Calender.getDaysBetween(checkIn, checkIn);
        System.out.println("Days between same day " + checkIn + " and " + checkIn + " is: " + sameDay);

        // Test with invalid date input
        long invalid = Calender.getDaysBetween("invalid", "date");
        System.out.println("Days with invalid dates: " + invalid);
    }
}
