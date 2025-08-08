package sec01.exam01;
//p.448 익명개체

class Parent{
	void method1() {}
}
//class Child extends Parent{}

public class A {
//	Parent ff = new Parent() {};
	Parent field = new Parent() { //익명의 자식객체
		int childField;
		void childMethod() {}
		@Override
		void method1() {
			childField = 100;
			childMethod();
		}
		
	};
	Parent field2 = new Parent() {};
	
	void method() {
//		field.childMethod(); 이건 안됨.
		field.method1();
		
		Parent field3 = new Parent() {};
		
		method2(new Parent() {});
	}
	void method2(Parent parent) {}
}
