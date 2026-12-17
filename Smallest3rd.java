package DAY1;
class Smallest3rd {
    public static void main(String[] args) {

        int arr[] = {50, 10, 30, 80, 20, 40};

        int count = 0;
        int third = 0;

        for (int i = 0; i < arr.length; i++) {

            count = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[j] < arr[i]) {
                    count++;
                }
            }

            if (count == 2) {
                third = arr[i];
                break;
            }
        }

        System.out.println("3rd smallest = " + third);
    }
}