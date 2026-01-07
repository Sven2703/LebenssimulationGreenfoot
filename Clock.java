import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Die Uhr, die den Tagesablauf der Menschen bestimmt.
 * 
 * @author Sven Farwig 
 * @version 12.12.2017
 */
public class Clock extends Actor
{
    private int minutes;
    private int hours;
 
    /**
     * Ein Konstruktor für die Uhr.
     */
    public Clock(Stadt stadt)
    {
        minutes = 0;
        hours = 0;
        // Die Uhr wird unsichtbar gemacht:
        GreenfootImage image = new GreenfootImage(1, 1);
        setImage(image);
        stadt.giveClock(this); // Damit die Uhr in allen Klassen vorhanden sein kann.
    }

    /** 
     * Die Zeit wird nach oben gezählt.
     */
    public void act() 
    {
        minutes++;
        updateTime();
        showTime();
        updateWorld();
    }
    
    /**
     * Die Zeit wird auf den neuesten Stand gebracht.
     */
    private void updateTime()
    {
        if(minutes >= 60)
        {
            minutes = minutes - 60;
            hours++;
        }
        if(hours >= 24)
        {
            hours = hours - 24;
        }
    }
    
    /**
     * Das Bild der Stadt wird der Zeit entsprechend verändert.
     */
    private void updateWorld()
    {
        boolean newColor;
        newColor = false;
        int timeInMinutes = hours * 60 + minutes;
        GreenfootImage image;
        image = new GreenfootImage(getWorld().getWidth(), getWorld().getHeight());
        if(timeInMinutes >= 360 && timeInMinutes <= 615)
        {
            timeInMinutes -= 360;
            image.setColor(new Color(timeInMinutes, timeInMinutes, timeInMinutes));
            newColor = true;
        }
        else if(timeInMinutes >= 1050 && timeInMinutes <= 1305)
        {
            timeInMinutes -= 1050;
            image.setColor(new Color(255-timeInMinutes, 255-timeInMinutes, 255-timeInMinutes));
            newColor = true;
        }
        if(newColor)
        {
            image.fill();
            getWorld().setBackground(image);
            getWorld().repaint();
        }
    }
    
    /**
     * Die Stundenzahl der Uhrzeit wird ausgegeben.
     */
    public int getHours()
    {
        return hours;
    }
    
    /**
     * Die Minutenzahl wird ausgegeben.
     */
    public int getMinutes()
    {
        return minutes;
    }
    
    /**
     * Die Zeit wird in der Welt angezeigt.
     */
    public void showTime()
    {
        String time;
        if(minutes < 10)
        {
            time = hours + ":0" + minutes;
        }
        else
        {
            time = hours + ":" + minutes;
        }
        getWorld().showText(time, 850, 550);
    }
}
