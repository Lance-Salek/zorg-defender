public interface Mover
  {

    /**
    * Sets the position of the object
    *
    * @param x the x position
    * @param y the y position
    */
    public void setPosition(int x, int y);

    /**
    * Sets the x position of the object
    *
    * @param x the new x
    */
    public void setX(int x);

    /**
    * Sets the y position of the object
    *
    * @param y the new y
    */
    public void setY(int y);

    /**
    * Sets the x position of the object
    *
    * @return x the x
    */
    public int getX();

    /**
    * Sets the y position of the object
    *
    * @return y the y
    */
    public int getY();

    /**
    * gets height of object
    *
    * @return the width
    */
    public int getWidth();

    /**
    * gets the height
    *
    * @return the height
    */
    public int getHeight();

    /**
    * Sets the width of the object
    *
    * @param w the w
    */
    public void setWidth(int w);

    /**
    * Sets the height of the object
    *
    * @param h the h
    */
    public void setHeight(int h);

    /**
    * Sets the speed of the object
    *
    * @param s the s
    */
    public void setSpeed(int s);

    /**
    * gets the speed
    *
    * @return the speed
    */
    public int getSpeed();
    
  }