import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamFilter {
	public static void main(String[] args) {
		List<String> data=Arrays.asList("Reflection","Collection","Stream","System","string");
		List<String> search=data.stream().filter(x->x.startsWith("S")).collect(Collectors.toList());
		System.out.println(search);
	}

}
