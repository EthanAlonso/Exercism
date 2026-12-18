public class Hamming {
    private final String leftStrand;
    private final String rightStrand;

    public Hamming(String leftStrand, String rightStrand) {
        this.leftStrand = leftStrand;
        this.rightStrand = rightStrand;

        if (leftStrand.length() != rightStrand.length()) {
            throw new IllegalArgumentException("strands must be of equal length");
        }
    }

    public int getHammingDistance() { 
        int differences = 0;
        int stringLength = leftStrand.length();
        for (int i = 0; i < stringLength; i++) {
            char leftCheck = leftStrand.charAt(i);
            char rightCheck = rightStrand.charAt(i);
            if (leftCheck != rightCheck) {
                differences++;
            }
        }
        return differences; 
    }
}
