package stringManipulations;


	public class StringFunctionsDemo {
	    public static void main(String[] args) {
	        // Original string
	        String str1 = "Hello World";
	        String str2 = "hello world";
	        String str3 = "Java";

	        // 1. length()
	        System.out.println("Length of str1: " + str1.length());

	        // 2. toUpperCase()
	        System.out.println("Uppercase: " + str1.toUpperCase());

	        // 3. toLowerCase()
	        System.out.println("Lowercase: " + str1.toLowerCase());

	        // 4. substring(int beginIndex)
	        System.out.println("Substring from index 6: " + str1.substring(6));

	        // 5. substring(int beginIndex, int endIndex)
	        System.out.println("Substring from index 0 to 5: " + str1.substring(0, 5));

	        // 6. indexOf()
	        System.out.println("Index of 'World': " + str1.indexOf("World"));

	        // 7. charAt()
	        System.out.println("Character at index 4: " + str1.charAt(4));

	        // 8. equals()
	        System.out.println("str1 equals str2: " + str1.equals(str2));

	        // 9. equalsIgnoreCase()
	        System.out.println("str1 equalsIgnoreCase str2: " + str1.equalsIgnoreCase(str2));

	        // 10. compareTo()
	        System.out.println("str1 compareTo str3: " + str1.compareTo(str3));
	        System.out.println("str3 compareTo str1: " + str3.compareTo(str1));
	    }
	}


