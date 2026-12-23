import module java.base;

void main() {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int[] a = new int[1000];
    int top = -1;

    for (int i = 0; i < n; i++) {
        String s = sc.next();

        if (s.equals("C")) {
            top--;
        }
        else if (s.equals("D")) {
            top++;
            a[top] = a[top - 1] * 2;
        }
        else if (s.equals("+")) {
            top++;
            a[top] = a[top - 1] + a[top - 2];
        }
        else {
            top++;
            a[top] = sc.nextInt();
        }
    }

    int sum = 0;

    for (int i = 0; i <= top; i++) {
        sum = sum + a[i];
    }

    IO.println(sum);
}
