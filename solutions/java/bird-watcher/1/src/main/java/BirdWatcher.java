
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        int [] lastWeek = {0,2,5,3,7,8,4};
        return lastWeek;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length - 1] = birdsPerDay[birdsPerDay.length - 1] + 1;
    }

    public boolean hasDayWithoutBirds() {
        int i = 0;
        for (int zeroDays : birdsPerDay) {
            if (zeroDays == 0) {
                i++;
            }
        }
        return i > 0;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int sum = 0;
        for (int i = 0; i < numberOfDays; i++ ) {
            if (i <= (birdsPerDay.length-1)) {
                sum = sum + birdsPerDay[i];
            }
            
        }
        return sum;
    }

    public int getBusyDays() {
        int i = 0;
        for (int busyDays : birdsPerDay) {
            if (busyDays >= 5) {
                i++;
            }
        }
        return i;
    }
}
