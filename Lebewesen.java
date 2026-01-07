import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Eine abstrakte Klasse für alle bewegenden Klassen.
 * Die Klasse ist zu Teilen aus dem Ameisenprojekt übernommen.
 * 
 * @author Sven Farwig
 * @version 12.12.2017
 */
public abstract class Lebewesen extends Actor
{
    public static final int SPEED = 1;
    public int deltaX;
    public int deltaY;
    
    /**
     * Führt eine Bewegung in Richtung eines Actors aus.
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
     * Bewegung in eine der vier Richtungen mit Geschwindigkeitsbegrenzung.
     */
    public void move(int direction, int cells)
    {
        if(direction == 0 || direction == 4)
        {
            deltaY = capSpeed(-cells);
            walk();
        }
        else if(direction == 1)
        {
            deltaX = capSpeed(cells);
            walk();
        }
        else if(direction == 2)
        {
            deltaY = capSpeed(cells);
            walk();
        }
        else if(direction == 3)
        {
            deltaX = capSpeed(-cells);
            walk();
        }
    }
    
    /**
     * Bewegung wird ausgeführt.
     * Rotation wird in diesem Projekt nicht gebraucht.
     */
    public void walk()
    {
        setLocation(getX() + deltaX, getY() + deltaY);
        //setRotation((int) (180 * Math.atan2(deltaY, deltaX) / Math.PI));
    }
    
    /**
     * Begrenzt eine Geschwindigkeit ggf. auf das Intervall [-SPEED .. SPEED].
     * Aus dem Ameisenprojekt übernommen.
     */
    private int capSpeed(int speed)
    {
        if (speed < -SPEED)
            return -SPEED;
        else if (speed > SPEED)
            return SPEED;
        else
            return speed;
    }
}
