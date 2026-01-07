import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * In der Fabrik arbeiten die meisten Menschen und verdienen ihr Geld.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Factory extends Buildings
{
    /**
     * Ein Konstruktor, bei dem die Fabrik von einer Firma besessen wird.
     */
    public Factory(Clock clock, Company ownedByCompany)
    {
        belongsTo = ownedByCompany;
        ownerIs = "Company";
        maxWorkplaces = Greenfoot.getRandomNumber(20) + 20;
        this.clock = clock;
    }
    
    /**
     * Ein Konstruktor, bei dem die Fabrik von einem Menschen besessen wird.
     */
    public Factory(Clock clock, Human ownedByHuman)
    {
        owner = ownedByHuman;
        ownerIs = "Human";
        maxWorkplaces = Greenfoot.getRandomNumber(20) + 20; 
        this.clock = clock;
    }
    
    /**
     * Hier wird erstmal nichts passieren.
     */
    public void act() 
    {
        // Add your action code here.
    }    
}
