package ramda;
//람다식 다 요약해 버림
public class Main {

	public static void main(String[] args) {
//		MyFunctionalInterface fi = () -> System.out.println("미야옹");
//		fi.method();
		
//		MyFunctionalInterface fi = (x/*정의하는 곳*/, y) -> {
//			System.out.println(x + y);
//		};
//		fi.method(100 , "가나디");
		
		MyFunctionalInterface fi = (x, y) -> {
			return x + y;
		};
		String str = fi.method(100, "강아지");
		System.out.println(str);
	}

}
