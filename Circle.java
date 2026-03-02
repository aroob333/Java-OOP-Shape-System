public class Circle implements Shape{
	private double radius;
	private double pi = 3.14;
	Circle(double r){
		this.radius = r;
	}
	public double area(){
		return (double)(radius*radius*pi);
	}
	public double circumference(){
		return (double)(2*radius*pi);
	}

	public double getRadius(){
		return radius;
	}

	public double getPi(){
		return pi;
	}

}