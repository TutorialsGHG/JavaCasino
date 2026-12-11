
/**
 * Beschreiben Sie hier die Klasse psy_random.
 * 
 * nutzt den Befehl var = pseu_random.pseu_random_(List<Integer> var)
 * 
 * 
 * 
 * 
 * @author (Jeremy) 
 * @version (1.0 oder ein 9.12.2026)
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
