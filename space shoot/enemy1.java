import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class enemy1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class enemy1 extends Enemy
{
    /**
     * Act - do whatever the enemy1 wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public enemy1()
    {
        setRotation(90);
    }
    public void act()
    {
        moveEnemy();
        removeEnemy();
        hitByProjectile();
    }
    public void hitByProjectile()
    {
         Actor projectile = getOneIntersectingObject(projectile.class);
        if(projectile != null)
        {
            getWorld().removeObject(projectile);  
            World world= getWorld();
            MyWorld myWorld = (MyWorld)world;
            Counter counter = myWorld.getCounter();
            counter.addScore();
            getWorld().removeObject(this);
        }
        else if (getY()==599)
        {
             World world= getWorld();
            MyWorld myWorld = (MyWorld)world;
            HealthBar healthbar = myWorld.getHealthBar();
            healthbar.loseHealth();
            getWorld().removeObject(this);
        }
    }
}
