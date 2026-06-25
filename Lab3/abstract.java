// abstraction means hiding personal data 
// ek parent class me function declaration , ek child class me function definition 

package Lab3;

abstract class Base {
	public int a;
	public abstract void show() ; // abstracted
	public void display() 	{
		System.out.println("from base , a = " +a);
		}
	}
abstract class child extends Base {
	public abstract void print();
	public int b;
	public  void show (){
		System.out.println("from child b =" +b);
	}
	}
class child2 extends child{
	public void print(){
		System.out.println("from child 2 , hi");
		}	
	}
class Abstract {
	public static void main(String[] args){
		child2 c = new child2();
		c.a = 5;
		c.b = 10;
		c.show();
		c.display();
		c.print();
	}
}