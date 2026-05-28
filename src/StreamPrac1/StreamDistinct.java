package StreamPrac1;

import java.util.*;

public class StreamDistinct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list=Arrays.asList(1,1,2,2,3,3,4,5,5);
		list.stream().distinct().forEach(System.out::println);
		
		List<String> names=Arrays.asList("sathish","sathish","radhi","radhi");
		names.stream().distinct().forEach(System.out::println);
		
		HashMap<Integer,String> data=new HashMap<>();
		data.put(1, "sathish");
		data.put(2, "sathish");
		data.put(3, "radhi");
		data.put(4, "radhi");
//		for(Map.Entry<Integer,String> m: data.entrySet()) {
//			System.out.println(m.getKey()+"-"+ m.getValue());
//		}
		data.forEach((a,b)->System.out.println(a+"-"+b));
		
		data.entrySet().stream().distinct().forEach(a->System.out.println(a.getValue()));
		
		List<Integer> list1=Arrays.asList(1,1,2,2,3,3,4,5,5);
		list1.stream().distinct().filter(a->a%2!=0).forEach(System.out::println);

	}

}
