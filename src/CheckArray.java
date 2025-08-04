public class CheckArray {
    public static void CheckBiggestNumber(int [] numbers){
        int a=0;
        for (int i = 0; i<numbers.length; i++){
            a=i;
            if(i>a){
                i=a;
            }
        }
        System.out.println(a);
    }
    public static void main(String[] args){
            CheckBiggestNumber(new int[]{1,2,3});
        }
}
