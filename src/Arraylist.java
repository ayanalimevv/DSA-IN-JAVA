import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> ages = new ArrayList<>();

        ages.add(1);
        ages.set(0,2);

        System.out.println(ages.get(0));

    }
}