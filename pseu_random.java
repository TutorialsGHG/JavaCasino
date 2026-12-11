
/**
 * Beschreiben Sie hier die Klasse pseu_random.
 * 
 * Diese Klasse hat 1 Methode für die Berechnung von Zufallszahlen, die auf einer Liste von Wahrscheinlichkeiten basiert.
 * Die Methode "pseu_random_" nimmt eine Liste von Integern als Eingabe, die die Wahrscheinlichkeiten für verschiedene Ereignisse darstellen.
 * Die Methode berechnet eine Zufallszahl basierend auf diesen Wahrscheinlichkeiten und gibt eine Liste von Zahlen zurück, die Informationen über das ausgewählte Ereignis und die Zufallszahl enthalten.
 * Die liste besteht aus <Numbers> und enthält die folgenden Elemente:
 *    (Integer)           Welche der Wahrscheinlichkeiten ist eingetreten (als 1/2/3/... angegeben)
 *    (Integer)           Wie groß jene Wahrscheinlichkeit ist (z.b 33 punkte von 100 (100 als maximum gesehen) sind diese Wahrscheinlichkeit)    (Es kann aber auch z.B 500 von 214100 sein)
 *    (Integer)           Die generierte Zufallszahl von 1 bis zum Maximum der Wahrscheinlichkeiten (z.b 1 bis 100) oder (z.b 1 bis 214100)
 *    (Float)             Wie groß die Wahrscheinlichkeit ist in Prozent (z.b 33% von 100% ) sind diese Wahrscheinlichkeit zu treffen)    
 *    (Float)             Wie groß die Wahrscheinlichkeit ist in Prozent (z.b 33% von 100% ) sind diese exakte Zahl zu treffen)
 *    (Integer)           Das Maximum der Wahrscheinlichkeiten (100 oder 214000)
 * 
 * 
 * 
 * 
 * 
 * 
 * Beispiel:
 * 
 * 
 *    ///Die danach in Liste verpackt abgegebenen Wahrscheinlichkeiten///
 * 
 *           final int wahrscheinlichkeiten_glocke = 98;
 *           final int wahrscheinlichkeiten_mango = 98;
 *           final int wahrscheinlichkeiten_kirsche = 98;
 *           final int wahrscheinlichkeiten_traube = 98;
 *           final int wahrscheinlichkeiten_eggplant = 98;
 *           final int wahrscheinlichkeiten_sieben = 10;
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 *    ///Das Ergebnis der Methode pseu_random_() ,welche eine Zufallszahl generiert hat///
 * 
 *                          [2, 98, 195, 19.6, 39.0, 500]
 * 
 * 
 * 
 * 
 * 
 * 
 *      /// Wie die Liste bzw die Zahlen zu interpretieren sind ///
 * 
 * | random_part: 2| random_part_size: 98| random_number: 195| percentige: 19.6| total_percentige: 39.0| max_random: 500 |
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * @author (Jeremy) 
 * @version (1.4 oder ein 11.12.2026)
 */







import java.util.List;
import java.util.Random;


public class pseu_random {
//    private static final Preferences prefs = Preferences.userNodeForPackage(psy_random.class);
//      static private int _new_random = prefs.getInt("last_random", 0);



    public static List<Number> pseu_random_(List<Integer> randoms) {
        
        int _new_random_size = 0;
        int _new_random_part = 0;
        int length = randoms.size();
        int max_random = 0;
        for (int i = 0; i < length; i++) {
            max_random += randoms.get(i);

        }
        int _random_number = new Random().nextInt(0, max_random);
        int _new_random2 = _random_number;
        int stand1 = 0;
        
        for (int i = 0; i < length; i++) {
            stand1 += randoms.get(i);
            
            if (_random_number <= stand1 ){
            _new_random_size = randoms.get(i);
            _new_random_part = i+1;
            break;
            }

        }



        
        float max_ran_f = max_random;


        float percentige = (float) (1000/max_ran_f)*_random_number;
        float _perc_ = percentige/10;


        float _percentige2 = (float) (1000/max_ran_f)*_new_random_size;
        float _perc_2 = _percentige2/10;


//        prefs.putInt("last_random", _new_random);
        
        
        
        
        
        return List.of(_new_random_part,_new_random_size, _new_random2, _perc_2, _perc_, max_random);

    }

}
