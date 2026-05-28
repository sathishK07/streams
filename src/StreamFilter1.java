import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamFilter1 {
	public static void main(String[] args) {
		List <String> names=Arrays.asList("sathish","ramesh","sankeerthana");
		List<String> filterNames=names.stream().filter(name->name.startsWith("s")).collect(Collectors.toList());
	for(String name:filterNames) {
		System.out.println(name);
	}
	}

}
