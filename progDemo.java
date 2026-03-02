public class progDemo{
	public static void main(String []args){
		Shape sh = new Circle(1);
		System.out.println("The circle's area: "+sh.area());
		System.out.println("The circle's circumference: "+
		sh.circumference());
	}
}