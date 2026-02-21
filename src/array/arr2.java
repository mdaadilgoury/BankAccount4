package array;

public class arr2 {
    public static void main(String[] args) {
        int numbers[]={21,334,6778,6,97,3,78,445345,45,1,3,656,5};
        int min= Integer.MAX_VALUE;
        for (int number: numbers){
            if (number<min){
                min = number;
            }
        }
        System.out.println(min);
    }
}
