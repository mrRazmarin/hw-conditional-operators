public class LeapYear {

    public static int checkLeapYear(int year) {
        int trueDaysInYear;
        
        if (year % 400 == 0){
            trueDaysInYear = 366;
        } else if (year % 100 == 0) {
            trueDaysInYear = 365;
        } else if (year % 4 == 0) {
            trueDaysInYear = 366;
        }else trueDaysInYear = 365;

        return trueDaysInYear;
    }
}
