public class Cylinder extends Circle {
	private double height;
	

	Cylinder(double r, double h){
		super(r);
		this.height = h;
	}
	public double area(){
		return (double)(2*getRadius()*getRadius()* getPi() + 2*getRadius()*height*3.14);
	}
	public double circumference(){
		return (double)(2*getRadius()* 3.14);
	}
}