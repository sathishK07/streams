import java.util.*;
import java.util.stream.Collectors;
public class MyClass {
	public static void main(String[] args) {
		Map<String,String> input=new HashMap<>();
		input.put("a", "1234");
		input.put("b", "2345");
		input.put("c", "3456");
		input.put("d", "4567");

		Map<String, Integer> output=input.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e->Integer.parseInt(e.getValue()
				))).entrySet().stream().filter(e->e.getValue()%2==0).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		System.out.println(output.toString());
//		Map<String,Integer> output1=input.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e->Integer.parseInt(e.getValue()
//				))).entrySet().stream().filter(e->e.getValue()%2==0).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	}

}
