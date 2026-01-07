import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Im Wohnhaus leben Menschen, hier werden auch neu Menschen erschaffen.
 * 
 * @author Sven Farwig
 * @version 12.12.2017
 */
public class Residence extends Buildings
{
    private int maxHumans;
    private int humans;
    private int day;
    private int rent;
    private Clock clock;
    private Human newTenant;
    private Human[] tenants; // Funktioniert noch nicht, keine Ahnung warum, Erklärung unten.
    
    /**
     * Ein Konstruktor, noch ohne Besitzer.
     */
    public Residence(Clock clock)
    {
        this.clock = clock;
        maxWorkplaces = 1;
        maxHumans = Greenfoot.getRandomNumber(30);
        humans = 1;
        tenants = new Human[maxHumans];
        rent = Greenfoot.getRandomNumber(1500) + 1500;
        //Stadt stadt = (Stadt) getWorld();
        //clock = stadt.getClock();
    }
    
    /**
     * Falls das Haus noch nicht voll ist, ziehen neue Menschen in die Stadt.
     */
    public void act() 
    {
        rent();
    }    
    
    public void firstTenants() {
        for(int i = 1; i < maxHumans; i++) {
            tenants[i] = new Human(clock, this);
            getWorld().addObject(tenants[i], getX(), getY());
        }
    }
    
    /**
     * Ein Mensch zieht in dieses Haus ein.
     */
    public boolean moveHouse(Human mover)
    {
        for(int i = 0; i < maxHumans; i++) {
            if(tenants[i] == null) {
                tenants[i] = mover;
                return true;
            }
        }
        return false;
    }
    
    /**
     * Alle 30 Tage müssen die Bewohner Miete zahlen.
     */
    private void rent()
    {
        if(clock.getHours() == 0 && clock.getMinutes() == 0)
        {
            day++;
            if(day == 30)
            {
                day = 0;
                for(int i = 0; i < maxHumans; i++)
                {
                    if(tenants[i].pay(rent) == false)
                    {
                        // Falls ein Bewohner die Miete nicht bezahlen kann:
                        tenants[i].loseHome();
                        tenants[i] = null;
                        humans--;
                    }
                }
            }
        }
    }
}
