import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamSorted {
	public static void main(String[] args) {
		List names=Arrays.asList("Reflection","Collection","Stream","System","string");
		List sortedNames=(List) names.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedNames);
	}

}
