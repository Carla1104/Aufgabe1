package Universitat;
import java.util.ArrayList;

public class Noten {

    public static int[] nichtAusreichenderNote(int[] Note) {
        int count = 0;
        for (int note : Note ){
            if (note < 40) {
                count++;
            }
        }
        int[] ergebnis = new int[count];
        int index = 0;
        for (int note : Note) {
            if (note < 40) {
                ergebnis[index] = note;
                index++;
            }
        }
        return ergebnis;
    }

    public static int durchschnitt(int[] Note) {
        int summe = 0;
        int cnt = 0;
        for (int note : Note) {
            summe += note;
            cnt++;
        }
        return summe / cnt;
    }

    public static int[] abgerundetenNote (int [] Note) {
        int [] abgerundeten = new int[Note.length];
        for (int i = 0; i < Note.length; i++) {
            int note = Note[i];
            if (note >= 38) {
                int nachstenMultipel = ((note / 5) + 1) * 5;
                if ( nachstenMultipel - note < 3 ) {
                    note = nachstenMultipel;
                }
            }
            abgerundeten[i] = note;
        }
        return abgerundeten;
    }

    public static int maximalAbgerundeteNote(int[] Note) {
        int[] abgerundetenNote = abgerundetenNote(Note);
        int max = 0;
        for (int note : abgerundetenNote) {
            if (note > max) {
                max = note;
            }
        }
        return max;
    }

}
