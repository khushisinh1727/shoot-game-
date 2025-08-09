import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    HealthBar healthbar = new HealthBar();
    Counter counter = new Counter();
    boolean bosslevel = false;
    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 600, 1);
        setBackground("space1.jpg");
        prepare();
    }
    public Counter getCounter()
    {
        return counter;
    }
    public HealthBar getHealthBar()
    {
        return healthbar;
    }
    public void act()
    {
       
        
            addEnemy1();
            addEnemy2();
            Boss();
        
            
        
    }
    public void Boss()
    {
        if (counter.score ==25 || counter.score == 26 )
        {
            if (bosslevel==false)
            {
            addObject(new Boss (), 300,0 );
            bosslevel = true;
            }
        }
    }
    public void addEnemy1()
    {
        if(Greenfoot.getRandomNumber(120)<1)
        { 
           addObject(new enemy1 (), Greenfoot.getRandomNumber(600),0);
        }
    }  
    public void addEnemy2()
    {
        if(Greenfoot.getRandomNumber(200)<1)
        { 
           addObject(new enemy2 (), Greenfoot.getRandomNumber(600),0);
        }
    }  
    
    /**
     * Prepare the world for the start of the program. 
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        addObject(counter, 100, 50);
        addObject(healthbar, 250, 50);
        player player = new player(); 
        addObject(player,236,491);
        player.setLocation(270,491);

        projectile projectile = new projectile();
        addObject(projectile,241,411);
        Counter counter = new Counter();
        addObject(counter,101,62);
    }
}
