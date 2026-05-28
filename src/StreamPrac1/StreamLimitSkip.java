package StreamPrac1;

import java.util.stream.Stream;

public class StreamLimitSkip {
	public static Stream<String> fun1(Stream sr,int a){
		return sr.limit(a);
	}
	public static Stream<String> fun2(Stream sr,int a){
		return sr.skip(a);
	}
	public static void main(String[] args) {
		Stream<String> stream1=Stream.of("hi","hello","how","are","you");
		System.out.println("limit elements===");
		Stream<String> s1=fun1(stream1,2);
		s1.forEach(System.out::println);
		System.out.println("skipping elements===");
		Stream<String> stream2=Stream.of("hi","hello","how","are","you");
		Stream<String> s2=fun2(stream2,2);
		s2.forEach(System.out::println);
	}

}
