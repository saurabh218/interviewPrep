public class Test {
    public static void main(String[] args){
        System.out.println("this is testing ");
        printBinaryNumber("",0);
        printBinaryNumber("",1);
    }

    public static void printBinaryNumber(String numberString, int number) {
        if(numberString.length() == 32){
            System.out.println(numberString);
        }
        numberString = numberString + number;
        printBinaryNumber(numberString,number);
    }
}
