import java.math.BigInteger;

public class Time {
    private long hour;
    private long minute;
    private long second;

    public Time(){
        long currMillis = System.currentTimeMillis();
        //1000 ms per second
        second = (currMillis/1000)%60;
        //60000 ms per min
        minute = (currMillis/60000)%60;
        //3600000 ms per hour
        hour = (currMillis/3600000)%24;
    }
    public Time(long currMillis){
        //1000 ms per second
        second = (currMillis/1000)%60;
        //60000 ms per min
        minute = (currMillis/60000)%60;
        //3600000 ms per hour
        hour = (currMillis/3600000)%24;
    }
    public Time(long hour, long minute, long second){
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public long getHour() {
        return hour;
    }

    public long getMinute() {
        return minute;
    }

    public long getSecond() {
        return second;
    }

    public void setTime(long currMillis){
        //1000 ms per second
        second = (currMillis/1000)%60;
        //60000 ms per min
        minute = (currMillis/60000)%60;
        //3600000 ms per hour
        hour = (currMillis/3600000)%24;
    }
}
