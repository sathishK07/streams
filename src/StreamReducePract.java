import java.util.*;
public class StreamReducePract {
	public static void main(String args[]) {
		List<String> list=Arrays.asList("anything", "for","your");
		Optional<String> longestString=list.stream().reduce((word1,word2)->word1.length()>word2.length()?word1:word2);
		//System.out.println(longestString);
		longestString.ifPresent(System.out::println);
		Optional<String>  string_combine=list.stream().reduce((word1,word2)->word1+"-"+word2);
		string_combine.ifPresent(System.out::println);
		Optional<String> longestString1=list.stream().reduce((word1,word2)->word1.length()<word2.length()?word1:word2);
		longestString1.ifPresent(System.out::println);
	}

}
