/*
 * package polymorphism;
 * 
 * public class Mobile {
 * 
 * void ring() { System.out.println("ringing with default ringtone");
 * 
 * }
 * 
 * 
 * 
 * public static void main(String[] args) { Mobile mb =new Mobile(); mb.ring();
 * 
 * mb=new SamsungMobile(); mb.ring();
 * 
 * mb = new Apple(); mb.ring(); }
 * 
 * } class SamsungMobile extends Mobile{
 * 
 * void ring() { System.out.println("ringing with Samsung ringtone");
 * 
 * }
 * 
 * }
 * 
 * class Apple extends Mobile{
 * 
 * void ring() { System.out.println("ringing with Apple ringtone");
 * 
 * } }
 */

package polymorphism;

public class Mobile {

	void ring() {
		System.out.println("mobile is ringing with default ringtone");
	}

	public static void main(String[] args) {

		Mobile mb = new Mobile();
		mb.ring();

		mb = new SamsungMobile();
		mb.ring();

		mb = new Apple();
		mb.ring();
	}

}

class SamsungMobile extends Mobile {
	void ring() {
		System.out.println("mobile is ringing with samsung ringtone");
	}
}

class Apple extends Mobile {
	void ring() {
		System.out.println("mobile is ringing with apple ringtone");
	}
}
