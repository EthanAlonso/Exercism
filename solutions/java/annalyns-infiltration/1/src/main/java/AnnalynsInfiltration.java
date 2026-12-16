class AnnalynsInfiltration {
    public static boolean canFastAttack(boolean knightIsAwake) {
        if (knightIsAwake == true) {
            return false;
        } 
        return true;
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
        if (knightIsAwake == true || archerIsAwake == true || prisonerIsAwake == true) {
            return true; 
        }
        return false;
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
        if (prisonerIsAwake == true && archerIsAwake == false) {
            return true;
        }
        return false;
    }

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean petDogIsPresent) {
        if (petDogIsPresent == true && knightIsAwake == false) {
            if (archerIsAwake == true) {
                return false;
            }
            return true;
        }
        if (petDogIsPresent == true && knightIsAwake == true) {
            if (archerIsAwake == true) {
                return false;
            }
            return true;
        }
        if (prisonerIsAwake == true && knightIsAwake == false) {
            if (archerIsAwake == true) {
                return false;
            }
            return true; 
        }
        return false;
    }
}