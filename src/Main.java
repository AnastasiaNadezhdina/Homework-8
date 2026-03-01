import java.util.Arrays;

//TIP Для <b>запуска</b> кода нажмите <shortcut actionId="Run"/> или
// щелкните значок <icon src="AllIcons.Actions.Execute"/> в боковой области.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        int[] number = new int[3];
        number [0] = 1;
        number [1] = 2;
        number [2] = 3;
        double[] fractions = {1.57, 7.654, 9.986};
        int [] tickets = {5, 3, 8, 2, 10};

        System.out.println("Задача 2");
        System.out.print( Arrays.toString(number) + "\n");
        System.out.print(Arrays.toString(fractions) + "\n");
        System.out.println(Arrays.toString(tickets) + "\n");

        System.out.println("Задача 3");
        for (int i = 2; i >= 0 && i < number.length ; i--) {
            if (i==0){
                System.out.print(number[i] + "\n");
            } else {
                System.out.print(number[i] + ",");
            }

        }
        for (int i = 2; i >= 0 && i < fractions.length; i--) {
            if (i==0){
                System.out.print(fractions[i] + "\n");
            } else {
                System.out.print(fractions[i] + ",");
            }
        }
        for (int i = 4; i >= 0 && i < tickets.length; i--) {
            if (i==0){
                System.out.print(tickets[i] + "\n" + "\n");
            } else {
                System.out.print(tickets[i] + ",");
            }
        }
        System.out.println("Задача 4");
        for (int i = 0; i >= 0 && i < number.length ; i++) {
            if (number[i] % 2 == 1){
                number[i] +=1;
            }
        }
        System.out.print(Arrays.toString(number) + "\n");
    }
}