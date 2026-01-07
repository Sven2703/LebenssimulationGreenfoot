import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Der Mensch kann sich innerhalb der Stadt bewegen.
 * Er arbeitet, verdient Geld, bewohnt Häuser, etc.
 * Später sollte er noch Gebäude bauen oder kaufen können, 
 * die Grundzüge dafür sind schon in anderen Klassen implementiert.
 * 
 * @author Sven Farwig 
 * @version 12.12.2017
 */
public class Human extends Lebewesen
{
    private Clock clock;
    private Stadt stadt;
    private Buildings workplace;
    private int money; // In Cent
    private Residence home;
    private int dailySalary;
    private int timeToWork;
    private int timeInMinutes;
    private boolean atWork;
    private boolean goToWork;
    private boolean goHome;

    /**
     * Ein Konstruktor für einen Menschen.
     */
    public Human(Clock clock, Residence residence)
    {
        home = residence;
        this.clock = clock;
        timeToWork = Greenfoot.getRandomNumber(5) + 5;
        dailySalary = (Greenfoot.getRandomNumber(5000) + 850) * 8;
        money = 20000;
    }

    /**
     * Der Mensch folgt seinem Tagesablauf.
     */
    public void act() 
    {
        time();
        work();
        //shopping();
        goHome();
    }    

    /**
     * Die Methode überprüft, ob ein Arbeitsplatz vorhanden ist, wenn nicht sucht sie einen.
     * Sie überprüft, ob die Person bei der Arbeit ist und wenn ja wie lange schon und ob sie nach Hause gehen sollte.
     * Und sorgt dafür, dass der Mensch rechtzeitig zur Arbeit kommt.
     */
    public void work()
    {
        if(workplace == null)
        {
            // Falls kein Arbitsplatz vorhanden ist, sucht er einen:
            findWorkplace();
        }
        else if(atWork && clock.getHours() - timeToWork == 8)
        {
            // Nach 8 Stunden Arbeit geht der Mensch nach Hause und lässt sich ausszahlen.
            atWork = false;
            goHome = true;
            if(workplace.pay(dailySalary))
            {
                money += dailySalary;
            }
            else 
            {
                // Später soll gekündigt werden bzw. gefeuert werden und die Fabrik verkauft oder abgerissen, wenn der Arbeitgeber zu wenig Geld hat.
                money = money;
            }
        }
        else if(goToWork)
        {
            // Wenn der Mensch gerade zur Arbeit geht:
            if(atBuilding(workplace))
            {
                // Wenn er bei der Arbeit angekommen ist:
                atWork = true;
                goToWork = false;
            }
            else
            {
                // Ansonsten geht er weiter:
                walkTowards(workplace);
            }
        }
        else
        {
            // Ansonsten wird überprüft, ob die Person nun zur Arbeit aufbrechen muss.
            int timeToGo = timeToWork * 60 - timeToGoTo(workplace);
            if(timeToGo == timeInMinutes)
            {
                goToWork = true;
                walkTowards(workplace);
            } 
        }
    }
    
    /**
     * Ist noch nicht implementiert.
     */
    public void shopping()
    {
        
    }

    /**
     * Geht nach Hause, wenn goHome = true ist.
     */
    public void goHome()
    {
        if(home != null)
        {
            if(goHome)
            {
                if(atBuilding(home))
                {
                    goHome = false;
                }
                else
                {
                    walkTowards(home);
                }
            }
        }
        else
        {
            findNewHome();
        }
    }

    /**
     * Der Mensch zahlt Geld oder bekommt welches.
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

    /**
     * Es wird ein neuer Arbeitsplatz gesucht.
     */
    private void findWorkplace()
    {
        // Eine Liste aller theoretisch möglicher Arbeitsplätze:
        List<Buildings> workplaces = getWorld().getObjects(Buildings.class);
        for(Buildings building : workplaces) 
        {
            // Bei jedem Gebäude bewirbt er sich:
            if (building.apply(this))
            {
                // Wenn er angenommen wird ist es sein neuer Arbeitsplatz und die Methode bricht ab:
                workplace = building;
                break;
            }
        }
    }
    
    /**
     * Es wird eine neues Zuhause gesucht.
     */
    public void findNewHome()
    {
        // Eine Liste aller theoretisch möglicher Arbeitsplätze:
        List<Residence> possibleHomes = getWorld().getObjects(Residence.class);
        for(Residence possibleHome : possibleHomes) 
        {
            // Bei jedem Gebäude probiert er einzuziehen:
            if (possibleHome.moveHouse(this))
            {
                // Wenn er einziehen darf, wird ist es sein neues Zuhause und die Methode bricht ab:
                home = possibleHome;
                break;
            }
        }
    }
   
    /**
     * Der Mensch verliert sein Zuhause.
     */
    public void loseHome()
    {
        home = null;
    }
    
    /**
     * Führt eine Bewegung in Richtung eines Actors aus.
     * Die Methode gehört eigentlich in die Klasse Lebewesen, 
     * bei mir hat es so aber nicht funktioniert.
     */
    private void walkTowards(Actor target)
    {
        int deltaX = target.getX() - getX();
        int deltaY = target.getY() - getY();
        if(deltaX > 0)
        {
            move(1, deltaX);
        }
        else if(deltaX < 0)
        {
            move(3, -deltaX);
        }

        if(deltaY > 0)
        {
            move(2, deltaY);
        }
        else if(deltaY < 0)
        {
            move(0, -deltaY);
        }
    }
    
    
    /**
     * Die Methode errechnet, wie lange es dauert zu einem bestimmten Actor zu gehen.
     * Funktioniert nur bei SPEED = 1.
     */
    public int timeToGoTo(Actor goal)
    {
        int walkTimeX = goal.getX() - getX();
        int walkTimeY = goal.getY() - getY(); 
        int walkTime;
        if(walkTimeX >= 0)
        {
            if(walkTimeY >= 0)
            {
                if(walkTimeX > walkTimeY)
                {
                    walkTime = walkTimeX;
                }
                else
                {
                    walkTime = walkTimeY;
                }
            }
            else
            {
                if(walkTimeX > -walkTimeY)
                {
                    walkTime = walkTimeX;
                }
                else
                {
                    walkTime = walkTimeY;
                }
            }
        }
        else
        {
            if(walkTimeY >= 0)
            {
                if(-walkTimeX > walkTimeY)
                {
                    walkTime = walkTimeX;
                }
                else
                {
                    walkTime = walkTimeY;
                }
            }
            else
            {
                if(-walkTimeX > -walkTimeY)
                {
                    walkTime = walkTimeX;
                }
                else
                {
                    walkTime = walkTimeY;
                }
            }
        }
        if(walkTime < 0) {
            walkTime = -walkTime;
        }
        return walkTime;
    }
    
    /**
     * Überprüft ob der Mensch bei einem bestimmten Gebäude angekommen ist.
     */
    private boolean atBuilding(Buildings building)
    {
        if(getX() >= building.getX() - 3 && getY() >= building.getY() - 3 && getX() <= building.getX() + 3 && getY() <= building.getY() + 3)
            return true;
        else
            return false;
        }

    /**
     * Die Zeit in Minuten wird errechnet.
     */
    public void time()
    {
        timeInMinutes = clock.getHours() * 60 + clock.getMinutes();
    }
}
