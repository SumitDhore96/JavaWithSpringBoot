package Day2;

class StringEx {
    public static void main(String[] args) {
        String firstName = "Riya";
        String course = new String("Java");
        
        System.out.println(firstName);
        System.out.println(course);
        System.out.println(firstName.length());
        System.out.println(firstName.charAt(0));
        System.out.println(firstName.toUpperCase());
        System.out.println(firstName.toLowerCase());
        System.out.println(firstName.substring(2));
        System.out.println(firstName.substring(0,2));
        System.out.println(firstName.equals(course));

        String a = new String("Hello");
        String b = new String("Hello");

        System.out.println(a==b);
        System.out.println(a.equals(b));

       }
    
}
