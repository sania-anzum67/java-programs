package stringManipulations;

public class StringManipulationDemo {
	
	    public static void main(String[] args) {
	        // 1. String Initialization
	        String str1 = "Hello";
	        String str2 = "World";
	        char[] cstr = {'J', 'a', 'v', 'a'};

	        System.out.println("str1: " + str1 + ", str2: " + str2 + ", cstr: " + new String(cstr));

	        // 2. Concatenation
	        String str3 = str1 + " " + str2;
	        System.out.println("Concatenation: " + str3);

	        // 3. Append using concat()
	        str1 = str1.concat(" Everyone");
	        System.out.println("Append using concat: " + str1);

	        // 4. Length
	        System.out.println("Length of str1: " + str1.length());

	        // 5. Access character
	        System.out.println("First character of str2: " + str2.charAt(0));

	        // 6. Substring
	        String sub = str3.substring(0, 5); // from index 0 to 4
	        System.out.println("Substring of str3: " + sub);

	        // 7. Index of
	        int pos = str3.indexOf("World");
	        System.out.println("Position of 'World' in str3: " + pos);

	        // 8. Replace
	        String replaced = str3.replace("World", "Java");
	        System.out.println("Replace in str3: " + replaced);

	        // 9. Compare
	        int cmp = str1.compareTo(str2); // 0 if equal, <0 if str1<str2, >0 if str1>str2
	        System.out.println("Comparison of str1 and str2: " + cmp);

	        // 10. Convert string to char array
	        char[] chars = str2.toCharArray();
	        System.out.println("Char array of str2: " + java.util.Arrays.toString(chars));

	        // 11. Convert char array to string
	        String strFromChars = new String(cstr);
	        System.out.println("String from char array: " + strFromChars);

	        // 12. Uppercase / Lowercase
	        System.out.println("Uppercase str2: " + str2.toUpperCase());
	        System.out.println("Lowercase str2: " + str2.toLowerCase());

	        // 13. Check if empty
	        System.out.println("Is str1 empty? " + str1.isEmpty());

	        // 14. Trim spaces
	        String strWithSpaces = "   Java Programming   ";
	        System.out.println("Trimmed string: '" + strWithSpaces.trim() + "'");

	        // 15. Split
	        String sentence = "Java is fun";
	        String[] words = sentence.split(" ");
	        System.out.println("Split words: " + java.util.Arrays.toString(words));

	        // 16. Contains
	        System.out.println("Does str3 contain 'Hello'? " + str3.contains("Hello"));

	        // 17. StartsWith / EndsWith
	        System.out.println("str3 starts with 'Hello'? " + str3.startsWith("Hello"));
	        System.out.println("str3 ends with 'World'? " + str3.endsWith("World"));

	        // 18. Convert string to integer
	        String numStr = "1234";
	        int num = Integer.parseInt(numStr);
	        System.out.println("String to integer: " + num);

	        // 19. Convert integer to string
	        int n = 5678;
	        String s = Integer.toString(n);
	        System.out.println("Integer to string: " + s);

	        // 20. Clear string (assign empty string)
	        str1 = "";
	        System.out.println("After clear, str1: '" + str1 + "'");
	    }
	}


