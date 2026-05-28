import java.util.*;
import java.util.stream.Stream;
public class StreamConcat {
	public static void main(String[] args) {
		Stream<String> stream1=Stream.of("geeks");
		Stream<String> stream2=Stream.of("for", "geeks");
		
		Stream.concat(stream1, stream2).forEach(element->System.out.println(element));
		//Stream.concat(stream1, stream2).forEach(System.out::println);
	}

}
