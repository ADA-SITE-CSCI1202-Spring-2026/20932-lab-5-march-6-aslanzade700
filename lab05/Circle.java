package lab05;

public class Circle implements Movable {
    Point center;
    int radius;

    public Circle(Point p, int r){
        this.center=new Point(p);
        this.radius=r;
    }

    public Point getCenter(){
        return new Point(this.center);
    }
    public int getRadius(){
        return this.radius;
    }
    public void setCenter(Point p){
        this.center=new Point(p);
    }
    public void setRadius(int r){
        this.radius=r;
    }

    public void moveUp(int step){
        center.moveUp(step);
    }
    public void moveDown(int step){
        center.moveDown(step);
    }
    public void moveLeft(int step){
        center.moveLeft(step);
    }
    public void moveRight(int step){
        center.moveRight(step);
    }
}

