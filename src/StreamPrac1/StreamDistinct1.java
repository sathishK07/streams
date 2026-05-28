package StreamPrac1;

import java.util.*;

public class StreamDistinct1 {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(10,10,1,1,2,3,3,4,5,5);
		list.stream().map(x->x*x).distinct().forEach(System.out::println);
		Collections.sort(list,Collections.reverseOrder());
		list.stream().forEach(System.out::println);
		int a=list.stream().filter(x->x%2==0).reduce(0,(ans,i)->(ans+i));
		System.out.println(a);
	}

}
