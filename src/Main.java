import Universitat.Noten;

import static Universitat.Noten.nichtAusreichenderNote;

public static void main( String[] args ) {
    int[] note = {29, 37, 38, 41, 84, 67};

    System.out.println("Nicht ausreichender Note: " + nichtAusreichenderNote(note));
}