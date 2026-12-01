class NumValidateException extends Exception {
    public NumValidateException(String message) {
        super(message);
    }
}
class Validation{
    public void validate(int num) throws NumValidateException{
        if(num<0){
            throw new NumValidateException("Please enter positive Number");
        }else{
            System.out.println("Number is Positive");
        }
    }
}
public class PositiveNum {
    public static void main(String[] args) {
        Validation v = new Validation();
        try{
            v.validate(5);
        }catch(NumValidateException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
