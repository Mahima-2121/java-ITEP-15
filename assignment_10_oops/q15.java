class MathOperation {

    // multiply two integers
    int multiply(int a, int b) {
        return a * b;
    }

    // multiply three floats
    float multiply(float a, float b, float c) {
        return a * b * c;
    }

    // multiply all elements of array
    int multiply(int arr[]) {
        int result = 1;
        for (int num : arr) {
            result *= num;
        }
        return result;
    }

    // multiply one double and one integer
    double multiply(double a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        MathOperation obj = new MathOperation();

        System.out.println("Multiply 2 integers: " + obj.multiply(5, 6));
        System.out.println("Multiply 3 floats: " + obj.multiply(1.2f, 2.5f, 3.0f));

        int arr[] = {2, 3, 4};
        System.out.println("Multiply array elements: " + obj.multiply(arr));

        System.out.println("Multiply double and int: " + obj.multiply(5.5, 3));
    }
}
