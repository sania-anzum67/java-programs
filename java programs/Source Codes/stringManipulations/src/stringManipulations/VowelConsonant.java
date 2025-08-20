package stringManipulations;

public class VowelConsonant {
	public static void main(String[] args) {
        String str = "HelloWorld".toLowerCase();
        int vowels=0, consonants=0;
        for(char ch:str.toCharArray()){
            if("aeiou".indexOf(ch)>=0) vowels++;
            else if(ch>='a' && ch<='z') consonants++;
        }
        System.out.println("Vowels:"+vowels+" Consonants:"+consonants); // 3 7
    }
}
