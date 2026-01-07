import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Die Klasse ist hauptsächlich der Betreiber von Fabriken, Supermärkten und Wohnhäusern.
 * Später sollte sie noch zu einem Gebäude mit eigenen Angestellten geändert werden.
 * 
 * @author Sven Farwig
 * @version 12.12.2017
 */
public class Company extends Actor
{
    public Clock clock;
    private int money; // In Cent
    
    public Company(Clock clock)
    {
        this.clock = clock;
        money = 200000;
    }
    
    /**
     * Hier wird erstmal nichts passieren.
     */
    public void act() 
    {
        // Add your action code here.
    }    
    
    /**
     * Es kann Geld gezahlt oder erhalten werden.
     */
    public boolean pay(int amount)
    {
        money -= amount;
        if(money >= 0)
        {
            return true;
        }
        else
        {
            money += amount;
            return false;
        }
    }
}
