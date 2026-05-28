import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMap {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(1,3,5,9);
		List<Integer> square=numbers.stream().map(x->x*x).collect(Collectors.toList());
		System.out.println(square);
	}

}
