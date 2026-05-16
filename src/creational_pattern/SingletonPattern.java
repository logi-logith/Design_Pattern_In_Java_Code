package creational_pattern;

public class SingletonPattern {
	
	private static volatile SingletonPattern instance;
	
	private SingletonPattern() {}
	
	public static SingletonPattern getInstance() {
		if(instance == null) {
			synchronized(SingletonPattern.class) {
				if(instance == null) {
					return instance = new SingletonPattern();
				}
			}
			
		}
		return instance;
	}
}

class SingletonDemo{
	public static void main(String[] args) {
		SingletonPattern obj = SingletonPattern.getInstance();
		System.out.println(obj.toString());
	}
}
