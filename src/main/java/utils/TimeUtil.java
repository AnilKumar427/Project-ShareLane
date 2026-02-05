package utils;

import java.text.SimpleDateFormat;
import java.util.Date;
 
public class TimeUtil {
    public static String getTimestamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }
}