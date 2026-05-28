import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamOf {
	public static void main(String[] args) {
		//List<String> stream=Arrays.asList("java","programming","language");
		Stream stream=Stream.of("java","programming","language");
		stream.forEach(System.out::println);
		
	}
	

}
