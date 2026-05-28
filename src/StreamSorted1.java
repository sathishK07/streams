import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamSorted1 {
	public static void main(String[] args) {
		//String[] names={"sathish","rohit","bhanu"};
		List <String> names=Arrays.asList("sathish","rohit","bhanu","sankeerthana");
		List <String> sortNames=names.stream().sorted().collect(Collectors.toList());
		sortNames.forEach(System.out::println);
//		for (String name: sortNames ) {
//			System.out.println(name);
//		}
	}

}
