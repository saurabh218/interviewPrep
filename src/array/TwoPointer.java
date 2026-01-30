package array;

public class TwoPointer {

    public void isSumExist(int[] arr , int desiredSum) {
        int startingPointer = 0;
        int endingPointer = arr.length-1;

        while(startingPointer < endingPointer) {
            int sum = arr[startingPointer] + arr[endingPointer];
            if(sum > desiredSum) {
                endingPointer --;
            } else if (sum < desiredSum){
                startingPointer ++;
            } else {
                endingPointer --;
                startingPointer ++;
                System.out.println("Pair exist as %s %s"+arr[startingPointer] + " " + arr[endingPointer]);
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {2,3,5,7,9,11};
        new TwoPointer().isSumExist(arr , 5);
    }
}
