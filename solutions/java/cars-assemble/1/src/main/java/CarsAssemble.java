public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        if (speed == 0) {
            return 0;
        } else if (speed > 4 && speed < 9) {
            return speed*221*0.9;
        } else if (speed == 9) {
            return speed*221*0.8;
        } else if (speed == 10) {
            return speed*221*0.77;
        } else {
            return speed*221;
        }
    }

    public int workingItemsPerMinute(int speed) {
        if (speed == 0) {
            return 0;
        } else {
            return (int) (productionRatePerHour(speed)/60);
        }
    }
}
