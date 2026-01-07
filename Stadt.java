import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Eine Stadt, in der viele Dinge passieren können.
 * 
 * @author Sven Farwig
 * @version 12.12.2017
 */
public class Stadt extends World
{
    private Clock clock;
    
    /**
     * Es werden einige Objekte erstellt.
     * Der Hintergrund wird angepasst.
     */
    public Stadt()
    {    
        super(900, 600, 1); 
        // Die Uhr:
        clock = new Clock(this);
        addObject(clock, 0, 0);
        // Der Anfangshintergrund:
        GreenfootImage background = new GreenfootImage(getWidth(), getHeight());
        background.fill();
        setBackground(background);
        // Einige erste Objekte:
        Company company1 = new Company(clock);
        addResidence();
        addResidence();
        addResidence();
        addResidence();
        addCompany(company1);
        addFactory(company1);
        addFactory(company1);
        addFactory(company1);
    }
    
    public void addResidence()
    {
        Residence residence = new Residence(clock);
        addObject(residence, Greenfoot.getRandomNumber(700) + 50, Greenfoot.getRandomNumber(400) + 50);
        residence.firstTenants();
    }
    
    public void addFactory(Company owner)
    {
        addObject(new Factory(clock, owner), Greenfoot.getRandomNumber(700) + 50, Greenfoot.getRandomNumber(400) + 50);
    }
    
    public void addCompany(Company company)
    {
        addObject(new Company(clock), Greenfoot.getRandomNumber(700) + 50, Greenfoot.getRandomNumber(400) + 50);
    }
    
    public void giveClock(Clock givenClock)
    {
        clock = givenClock;
    }
    
    public Clock getClock()
    {
        return clock;
    }
}
