import Universitat.Noten;

import static Universitat.Noten.*;

public static void main( String[] args ) {
    int[] note = {29, 37, 38, 41, 84, 67};

    System.out.println("Nicht ausreichender Note: " + nichtAusreichenderNote(note));

    System.out.println("Durchschnitt der Noten: " + durchschnitt(note));

    System.out.println("Abgerundeten Note: " + abgerundetenNote(note));

}