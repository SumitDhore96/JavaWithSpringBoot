
class ArrayEx_1d{
    public static void main(String[] args) {
        int number[]= {15, 19, 29, 10, 28};
        int sum=0;
        int average=0;
        int maximum=0;
        int minimum=number[0];
        for(int i=0; i<number.length; i++){
            sum += number[i];
            average = sum/number.length;

        }
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        for(int i=0; i<number.length; i++){
            if(number[i]>maximum){
                maximum = number[i];
            }
        }
    for(int i=0; i<number.length; i++){
            if(number[i]<minimum){
                minimum = number[i];
            }
        }
        System.out.println("Maximum=" + maximum);
        System.out.println("Minimum= "+ minimum);
                
    }
}
