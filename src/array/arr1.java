package array;

public class arr1 {
    public static void main(String[] args) {
        int numbers[]={12,32,1,4314,223,4,566,76,44,};
        int max= Integer.MIN_VALUE;
        for (int number: numbers){
            if (number>max){
                max=number;
            }
        }
        System.out.println(max);
    }
}
