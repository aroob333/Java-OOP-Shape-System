public class Square implements Shape{
	private double side;
	
	Square(double s){
		this.side = s;
	}
	public double area(){
		return (double)(side*side);
	}
	public double circumference(){
		return (double)(4*side);
	}
}
