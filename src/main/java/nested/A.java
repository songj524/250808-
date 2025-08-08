package nested;
//바깥 필드와 메소드에서 사용제한 p.434
public class A {
	B field1 = new B();
	void method() {
		B v1 = new B();
	}
	class B {}

}
