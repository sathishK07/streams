package StreamPrac1;

import java.util.stream.Stream;

public class StreamConcat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stream <String> stream1=Stream.of("sathish","kumar");
		Stream <String> stream2=Stream.of("karne");
		Stream.concat(stream1, stream2).forEach(System.out::println);

	}

}
