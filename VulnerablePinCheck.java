public class VulnerablePinCheck {
    public static boolean checkPin(String userPin, String correctPin) {
        if (userPin.length() != correctPin.length()) {
            return false;
        }

        for (int i = 0; i < correctPin.length(); i++) {
            if (userPin.charAt(i) != correctPin.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
