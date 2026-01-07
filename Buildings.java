import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Buildings here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Buildings extends Actor
{
    public Human owner;
    public Company belongsTo;
    public String ownerIs;
    public Clock clock;
    public int maxWorkplaces;
    public int employee;
    
    /**
     * Das Gebäude muss etwas zahlen und gibt die Aufgabe an den Besitzer weiter.
     */
    public boolean pay(int amount)
    {
        if(ownerIs == "Human")
        {
            return owner.pay(amount);
        }
        else if(ownerIs == "Company")
        {
            return belongsTo.pay(amount);
        }
        else
        {
            return false;
        }
    }
    
    /**
     * Es wird überprüft, ob es noch freie Arbeitsplätze in diesem Gebäude gibt.
     */
    public boolean getFreeWorkplaces()
    {
        int freeWorkplaces = maxWorkplaces - employee;
        if(freeWorkplaces > 0)
            return true;
        else
            return false;
    }
    
    /**
     * Ein Bewerber wird angenommen oder abgelehnt.
     */
    public boolean apply(Human applier)
    {
        // Hier könnten noch mehr Bedingungen stehen, wie z.B. ein geringes Gehalt.
        if(getFreeWorkplaces())
        {
            employee++;
            return true;
        }
        else
        {
            return false;
        }
    }
}
