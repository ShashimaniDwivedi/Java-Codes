
class AddNum{
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }

        System.out.println("Sum = " + a);
    }
}
