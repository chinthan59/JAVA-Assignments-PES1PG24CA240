public class java_strings {
    public static void main(){
        String str1="Hello World";
        String str2="hello world";

        System.out.println("Original: "+str1);

        System.out.println(str1.length());
        System.out.println(str1.trim());
        System.out.println(str1.toUpperCase());
        System.out.println(str1.toLowerCase());
        System.out.println(str1.equals(str2));
        System.out.println(str1.trim().equalsIgnoreCase(str2));
        System.out.println(str1.charAt(1));
        System.out.println(str1.indexOf('o'));
        System.out.println(str1.lastIndexOf('o'));
        System.out.println(str1.contains("World"));
        System.out.println(str1.startsWith("He"));
        System.out.println(str1.endsWith("d"));
        System.out.println(str1.substring(2,7));
        System.out.println(str1.isEmpty());
        System.out.println(str1.concat(str2));
        System.out.println(str1.trim().compareTo(str2));
    }
}
