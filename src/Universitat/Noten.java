package Universitat;
import java.util.ArrayList;
import java.util.Arrays;

public class Noten {

    public static ArrayList<Integer> nichtAusreichenderNote(int[] Note) {
        ArrayList<Integer> liste = new ArrayList<>();
        for (int note : Note) {
            if ( note < 40 ) {
                liste.add(note);
            }
        }
        return liste;
    }

    public static int durchschnitt(int[] Note) {
        ArrayList<Integer> liste = new ArrayList<>();
        int summe = 0;
        int cnt = 0;
        for (int note : Note) {
            summe += note;
            cnt++;
        }
        return summe / cnt;
    }


}
