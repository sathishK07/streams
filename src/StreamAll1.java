import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.*;
public class StreamAll1 {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("sathish","karan","sharukh");
		List<String> shorted=names.stream().filter(s->s.startsWith("s")).collect(Collectors.toList());
		System.out.println(shorted);
		shorted.stream().forEach(e->System.out.println(e));
		List<Integer> numbers=Arrays.asList(5,3,6,78,5);
		int result=numbers.stream().filter(e->e%2==0).reduce(0, (sum,i)->sum+i);
		System.out.println(result);
		
	}

}
