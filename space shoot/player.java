import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class player extends Actor
{
    boolean canFire = true;
    /**
     * Act - do whatever the player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public player()
    {
        setRotation(270);
    }
    public void act()
    {
        moveAround();
        fireprojectile();
    }
    public void moveAround()
    {
        if(Greenfoot.isKeyDown("right"))
        {
            setLocation(getX()+5,getY());
        }
        if(Greenfoot.isKeyDown("left"))
        {
            setLocation(getX()-5,getY());
        }
    }
    public void fireprojectile()
    {
        if(Greenfoot.isKeyDown("space") && canFire== true)
        {
            getWorld().addObject(new projectile(),getX(),getY()-30);
            canFire = false;
        }
        else if(!Greenfoot.isKeyDown("space"))
        {
           canFire = true;
        }
    }
}
