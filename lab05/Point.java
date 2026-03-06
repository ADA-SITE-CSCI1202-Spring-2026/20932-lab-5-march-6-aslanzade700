package lab05;

public class Point implements Movable {
    private float x;
    private float y;

    public Point(){
        x = 0f;
        y = 1f;
    }
    
    public Point(float x, float y){
        this.x = x;
        this.y = y;
    }

    public Point(Point p){
        this.x = p.x;
        this.y = p.y;
    }

    public float getX(){
        return this.x;
    }

    public float getY(){
        return this.y;
    }

    public void setX(float x){
        this.x = x;
    }
    public void setY(float y){
        this.y = y;
    }

    public void moveUp(int step){
        this.y+=step;
    }
    public void moveDown(int step){
        this.y-=step;
    }
    public void moveLeft(int step){
        this.x-=step;
    }
    public void moveRight(int step){
        this.x+=step;
    }
}
