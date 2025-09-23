package Project.First;

public class HomeWork2 {
    public static void main(String[] args) {
        System.out.println("1.");
        stringNumber(5, "Hello");
        System.out.println("2. ");
        int[] sum1 = {1, 5, 8, 4, 9, 10, 6, 7};
        massSum(sum1);
        System.out.println("3. ");
        int[] ar = new int[4];
        int d = 1;
        arrFill(ar, d);
        System.out.println("4. ");
        int[] firstArray = {1, 2, 3, 4, 5, 6};
        int x = 1;
        arrSum(firstArray, x);
        System.out.println("5. ");
        int[] ret = {0, 9, 7, 1, 3, 6};
        arrEquals(ret);
    }

    public static void stringNumber(int n, String word) {
        for (int i = 0; i <= n; i++) {
            System.out.println(word);
        }
    }

    public static void massSum(int[] sum1) {
        int result = 0;
        for (int i = 0; i < sum1.length; i++) {
            if (sum1[i] > 5) {
                result += sum1[i];
            }
        }
        System.out.println(result);
    }

    public static void arrFill(int[] ar, int d) {
        for (int i = 0; i < ar.length; i++) {
            ar[i] = d;
            System.out.print(ar[i] + " ");
        }
        System.out.println(" ");
    }

    public static void arrSum(int[] firstArray, int x) {
        int[] result = new int[firstArray.length];
        for (int i = 0; i < firstArray.length; i++) {
            result[i] = firstArray[i] + x;
            System.out.print(result[i] + " ");
        }
        System.out.println(" ");
    }

//    public static void arrEquals(int[] arr1, int[] arr2, int[] arr3) {
//        int result2 = 0;
//        int result3 = 0;
//        for (int i = 0; i < arr1.length; i++) {
//            arr1[i] = (int) (Math.random() * 10);
//            System.out.print(arr1[i] + " ");
//        }
//        System.out.println(" ");
//        for (int j = 0; j < arr2.length / 2; j++) {
//            arr2[j] = arr1[j];
//            result2 += arr2[j];
//        }
//        for (int k = 4; k < arr1.length; k++) {
//            arr3[k] = arr1[k];
//            result3 += arr3[k];
//        }
//        if (result2 > result3) {
//            System.out.println("Первая половина больше второй");
//        } else {
//            System.out.println("Вторая половина больше первой");
//        }
//    }

    public static void arrEquals(int[] ret) {
        int firstHalf = 0;
        int secondHalf = 0;
        for (int i = 0; i < ret.length / 2; i++) {
            firstHalf += ret[i];
        }
        for (int j = ret.length / 2; j < ret.length; j++) {
            secondHalf += ret[j];
        }
        if (firstHalf > secondHalf){
            System.out.println("Первая половина больше второй");
        }
        if (firstHalf < secondHalf) {
            System.out.println("Вторая половина больше первой");
        }
        if (firstHalf == secondHalf) {
            System.out.println("Первая половина равна второй");
        }
    }
}
