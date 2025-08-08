package nested;
//멤버 클래스에서 사용제한 p.435
public class A1 {
	int field1;
	void method1() {}
	
	static class B{
		void method() {
		}
	}
	
	class C{}
	
	public static void main(String[] ar) {
		//B b1 = new B(); //위에 class B에 static이 붙으면 해결 
		A1.B b1 = new A1.B();
		A1.C c1 = new A1().new C();
	}
}
