class Stack {
    int MAX = 100;
    int[] arr = new int[MAX];
    int top = -1;

    // بررسی خالی بودن
    boolean isEmpty() {
        return top == -1;
    }

    // بررسی پر بودن
    boolean isFull() {
        return top == MAX - 1;
    }

    // اضافه کردن
    void push(int value) {
        if (isFull()) {
            System.out.println("Stack Overflow!");
            return;
        }

        arr[++top] = value;
    }

    // حذف
    int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop");
            return -1;
        }
        return arr[top--];
    }

    // دیدن عنصر بالا
    int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return arr[top];
    }

    // نمایش stack
    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.print("Stack elements: ");
        for (int i = 0; i <= top; i++)
            System.out.print(arr[i] + " ");
        System.out.println();
    }
}
