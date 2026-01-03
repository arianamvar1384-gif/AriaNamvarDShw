class Queue {
    int MAX = 100;
    int[] queue = new int[MAX];
    int front = 0;
    int rear = -1;
    int size = 0;

    // بررسی خالی بودن
    boolean isEmpty() {
        return size == 0;
    }

    // بررسی پر بودن
    boolean isFull() {
        return size == MAX;
    }

    // اضافه کردن به صف
    void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue Overflow");
            return;
        }

        rear++;
        queue[rear] = value;
        size++;
    }

    // حذف از صف
    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return -1;
        }

        int removed = queue[front];
        front++;
        size--;
        return removed;
    }

    // دیدن عنصر جلویی
    int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[front];
    }

    // نمایش صف
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }

    // اندازه صف
    int size() {
        return size;
    }

    // پاک کردن صف
    void clear() {
        front = 0;
        rear = -1;
        size = 0;
    }
}
