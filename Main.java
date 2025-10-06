//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] myArray = {10,3,295,3,4,267,2445,10,5566,87,93,17,10,2,87,267,3176,3,82};

        for (int i = 0; i < myArray.length; i++) {
            int currentNumber = myArray[i];
            boolean alreadycounted = false;

            // above code goes through the numbers in the array and checks if they were counted

            for (int c = 0; c < i; c++) {
                if (myArray[c] == currentNumber) {
                    alreadycounted = true;
                    break;
                }
                //counts how many times duplicate appears
            }
            //the above code makes sure that the duplicate number is not printed or counted more than once

            if (!alreadycounted) {
                int count = 0;
                for (int o = 0; o < myArray.length; o++) {
                    if (myArray[o] == currentNumber) {
                        count++;


                    }

                }
                if (count > 1) {
                    System.out.println(currentNumber + " occurs " + count + " times. ");
                }
            }
        }

// What I learned: I learned how to make a program read an array and have it feed back duplications. I also learned that the ! is incredibly important to keep the program from listing multiple duplications.

    }
}