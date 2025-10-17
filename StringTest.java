public class StringTest
{
	public static void main(String[] args){
	
		String text="SIDDHARTHA UNIVERSITY";
		//lenght()
		int len = text.length();
		System.out.println(len);
		char ch = text.charAt(index:3);
		System.out.println(ch);

		//indexOf(String substring)
		int pos1 = text.indexOf(str:"UNI");
		System.out.println(pos1);

		//indexOf(char c)
		int pos2 = text.indexOf(ch:'A');
		System.out.prinln(pos2);

		int pos3 = text.indexOf(str: "SI",fromIndex:10);
		System.out.println(pos3);

		int pos4 = text.indexOf(ch:'A',fromInd)
		System.out.println(pos4);

		int pos5 = text.lastIndexOf(str:"SI");
		System.out.println(pos5);

		int pos6 = text.contains(s:"UNI");
		System.out.println(result);

		boolean result = text.contains(s:"UNI");
		System.out.println(sub1);

		String sub1  = text.substring(beginIndex:0;endIndex:10);
		System.out.println(sub1);

		

	}
}