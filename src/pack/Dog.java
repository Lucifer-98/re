package pack;
class Animal
{
	void eat()
	{
		System.out.println("i am ");
	}
}
public class Dog extends Animal {
	public static void main(String[] args) {
		Dog d=new Dog();
		d.eat();
	}

}
