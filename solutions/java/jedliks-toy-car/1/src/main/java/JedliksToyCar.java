public class JedliksToyCar {
    private int batteryPercentage = 100;
    private int distanceMeters; 
    
    public static JedliksToyCar buy() {
        return new JedliksToyCar (); 
    }

    public String distanceDisplay() { 
        return "Driven " + distanceMeters + " meters";
    }

    public String batteryDisplay() {
        if (batteryPercentage == 0) {
            return "Battery empty";
        }
        return "Battery at " + batteryPercentage + "%";
    }

    public void drive() {
        if (batteryPercentage > 0) {
            distanceMeters = distanceMeters + 20;
            batteryPercentage = batteryPercentage - 1;
        }
    }
}
