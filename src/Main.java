import static Universitat.Noten.*;

void main() {
    int[] note = {29, 37, 38, 41, 84, 67};

    System.out.println("Nicht ausreichender Note: " + Arrays.toString(nichtAusreichenderNote(note)));

    System.out.println("Durchschnitt der Noten: " + durchschnitt(note));

    System.out.println("Abgerundeten Note: " + Arrays.toString(abgerundetenNote(note)));

    System.out.println("Maximale abgerundete Note: " + maximalAbgerundeteNote(note));
}