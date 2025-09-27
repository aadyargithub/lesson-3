import java.util.*;
class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello,what's your name?");
        String name=sc.nextLine();
        System.out.println("How old are you?");
        int age=sc.nextInt();
        System.out.println("Hello,"+ name+". You are "+age+" years old");
    }
}
