package project;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Calender {
    
    // Get today's date as a String
    public static String getTodayDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(new Date());
    }

    public static long getDaysBetween(String checkIn, String checkOut) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date inDate = sdf.parse(checkIn);
            Date outDate = sdf.parse(checkOut);
            long diff = outDate.getTime() - inDate.getTime();
            long days = diff / (1000 * 60 * 60 * 24);
            return days == 0 ? 1 : days;
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }
    
    public static String formatDate(Date date) {
        if (date == null) return null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(date);
    }
}