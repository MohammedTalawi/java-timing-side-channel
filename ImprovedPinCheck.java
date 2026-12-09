public class ImprovedPinCheck {
    public static boolean checkPin(String userPin, String correctPin) {
        // Längenunterschied fließt ins Ergebnis ein, statt sofort abzubrechen
        int result = userPin.length() ^ correctPin.length();

        // Schleife läuft immer über die Länge der richtigen PIN
        for (int i = 0; i < correctPin.length(); i++) {
            char c = (i < userPin.length()) ? userPin.charAt(i) : 0;
            result |= c ^ correctPin.charAt(i);
        }

        return result == 0;
    }
}
