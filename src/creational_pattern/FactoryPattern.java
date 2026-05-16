package creational_pattern;

interface Notification{
	void sendNotification();
}
class SmsNotification implements Notification{
	public void sendNotification() {
		System.out.println("Sending notification via SMS");
	}
}
class EmailNotification implements Notification{
	public void sendNotification() {
		System.out.println("Sending notification via Email");
	}
}

class NotificationFactoryHelper {
	public static Notification createNotification(String type) {
		if(type.equals("EMAIL")) {
			return new EmailNotification();
		}
		else if(type.equals("SMS")) {
			return new SmsNotification();
			}
	return null;
	}
}

public class FactoryPattern {
	
	public static void main(String[] args) {
		
		Notification notify = NotificationFactoryHelper.createNotification("EMAIL");
		notify.sendNotification();
	}

}
