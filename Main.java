public class Main {
    public static void main(String[] args) {
        //test times using each constructor
        Time blankTime = new Time();
        //Set to time I wrote this code in UTC
        Time millisTime = new Time(1770353299051L);
        Time specificTime = new Time(4L,35L,0L);
        System.out.println(blankTime.getHour() + ":" + blankTime.getMinute() + ":" + blankTime.getSecond());
        System.out.println(millisTime.getHour() + ":" + millisTime.getMinute() + ":" + millisTime.getSecond());
        System.out.println(specificTime.getHour() + ":" + specificTime.getMinute() + ":" + specificTime.getSecond());
    }
}
