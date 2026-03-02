
public class ConStr {

    public static void main(String[] args) {
        String name1 = "Roberto";
        String name2 = "Eva i Roberto";

        int n1 = 10;
        int n2 = 4;
        int res = n1 + n2;
        for(int k = 0; k < name2.length(); k++){
            System.out.println("k value in the for loop is: " +k);
            System.out.println(name2.charAt(k));
        }

        int charCounter = 0;
        while(charCounter < name2.length()){
            System.out.println("Char counteer: " + charCounter);
            System.out.println(name2.charAt(charCounter));
            charCounter++;
        }

        String allNames = name1 + name2;
        System.out.println(allNames);
        System.out.println("Length of string is " + name2.length());

    }
}
