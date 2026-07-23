//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        int x = 5;
//        int y = x++ + ++x;  // 5  + 7
//        System.out.println(y);

        String result = "";
        for (int i = 0; i < 10000; i++) {
            result = result + i + ",";
        }
        System.out.println(result);
    }
}