import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Comparator;

//https://www.geeksforgeeks.org/java-stream-findany-with-examples/
public class StreamMax {
	public static void main(String[] args) {
		//max
		List<Integer> numbers=Arrays.asList(-23,-43,33,4,5,9);
		Integer maxVal=numbers.stream().max(Integer::compare).get();
		System.out.println(maxVal);
		
		//find any
		Optional<Integer> answer= numbers.stream().findAny();
		
		if(answer.isPresent()) {
			System.out.println(answer.get());
		}
		else {
			System.out.println("no value");
		}
		
		Integer minVal=numbers.stream().min(Integer::compare).get();
		System.out.println(minVal);
		
	}

}
