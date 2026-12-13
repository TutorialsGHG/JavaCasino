
/**
 * Beschreiben Sie hier die Klasse bank.
 * 
 * @author Timo,Moritz 
 * @version 1.0
 */

public class bank
{

    private double geld;

    public bank(double startGeld)
    {
        if(startGeld >= 0)
        {
            this.geld = startGeld;
        } else {
            this.geld = 0.0;
        }
    }

    public double getGeld()
    {
        return geld;
    }

    public boolean setzGeld(double einsatz)
    {
        if(einsatz > 0 && einsatz <= geld)
        {
            geld -= einsatz;
            return true;
        }
        return false;
    }

    public void zahleGeld(double einsatz)
    {
        if(einsatz > 0)
        {
            geld += einsatz;
        }
    }
}
