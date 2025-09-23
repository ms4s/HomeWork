package Project.First;

import java.util.Arrays;

public class HomeWork2 {
    public static void main(String[] args) {
        System.out.println("1.");
        stringNumber(args);
        System.out.println("1(Через массив).");
        stringNumberWithArray(args);
        System.out.println("2. ");
        massSum(args);
        System.out.println("3. ");
        arrFill(args);
        System.out.println("4. ");
        arrSum(args);
        System.out.println("5. ");
        arrEquals(args);
    }

    public static void stringNumber(String[] args) {
        int n = 5;
        String word = "Hello";
        for (int i = 0; i <= n; i++) {
            System.out.println(word);
        }
    }
    public static void stringNumberWithArray(String[] args){
        for (int i = 0; i < 5; i++) {
            String[] helloString = new String[5];
            helloString[i] = "Hello";
            System.out.println(helloString[i]);
        }
    }

    public static void massSum(String[] args) {
        int[] sum1 = {1, 5, 8, 4, 9, 10, 6, 7};
        int[] sum2 = new int[8];
        int result = 0;
        for (int i = 0; i < sum1.length; i++) {
            if (sum1[i] > 5) {
                sum2[i] = sum1[i];
                result += sum2[i];
            }
        }
        System.out.println(result);
    }

    public static void arrFill(String[] args) {
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void arrSum(String[] args) {
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
            arr[i] += arr[i];
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void arrEquals(String[] args) {
        int[] arr1 = new int[8];
        int[] arr2 = new int[8];
        int[] arr3 = new int[8];
        int result2 = 0;
        int result3 = 0;
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = (int) (Math.random()*10);
        }
        System.out.println(Arrays.toString(arr1));
        for (int j = 0; j < arr2.length/2; j++) {
            arr2[j] = arr1[j];
            result2 += arr2[j];
        }
        for (int k = 4; k < arr1.length; k++) {
            arr3[k] = arr1[k];
            result3 += arr3[k];
        }
        if (result2 > result3){
            System.out.println("Первая половина больше второй");
        }
        else{
            System.out.println("Вторая половина больше первой") ;
        }
    }
}
