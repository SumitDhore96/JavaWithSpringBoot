package Day2;

public class ArrayEx_2d {
    public static void main(String[] args) {
        int arr[][]= {{10,20,30,40,50}, {60,70,80,90,100}};
        
        System.out.println(arr.length);
        // int sum=0;
        for(int row=0; row<arr.length; row++){
            for(int col=0; col<arr[row].length; col++){
               System.out.println(arr[row][col]);
                // sum=sum+number[i][j];
            }
        }
        // System.out.println("Sum of all elements in the array is: "+sum);
    }
    
}
