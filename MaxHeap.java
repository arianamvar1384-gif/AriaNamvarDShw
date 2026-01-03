class MaxHeap {
    int MAX = 100;
    int[] heap = new int[MAX];
    int size = 0;


    // بررسی پر بودن
    boolean isFull() {
        return size == MAX;
    }

    //بررسی خالی بودن
    boolean isEmpty() {
        return size == 0;
    }

    // گرفتن اندیس پدر
    int parent(int i) {
        return (i - 1) / 2;
    }

    // گرفتن اندیس فرزند چپ
    int left(int i) {
        return 2 * i + 1;
    }

    // گرفتن اندیس فرزند راست
    int right(int i) {
        return 2 * i + 2;
    }

    // جابجایی دو عنصر
    void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    // بالا کشیدن (Heapify Up)
    void heapifyUp(int index) {
        while (index > 0 && heap[index] > heap[parent(index)]) {
            swap(index, parent(index));
            index = parent(index);
        }
    }

    // پایین بردن (Heapify Down)
    void heapifyDown(int index) {
        int largest = index;
        int left = left(index);
        int right = right(index);

        if (left < size && heap[left] > heap[largest])
            largest = left;

        if (right < size && heap[right] > heap[largest])
            largest = right;

        if (largest != index) {
            swap(index, largest);
            heapifyDown(largest);
        }
    }

    // درج عنصر
    void insert(int value) {
        if (isFull()) {
            System.out.println("Heap is full");
            return;
        }

        heap[size] = value;
        heapifyUp(size);
        size++;
    }

    //حذف ریشه یا همون بزرگترین عنصر
    int deleteMax() {
        if (isEmpty()) {
            System.out.println("Heap is empty");
            return -1;
        }

        int max = heap[0];
        heap[0] = heap[size - 1];
        size--;

        if (size > 0)
            heapifyDown(0);

        return max;
    }

    // دیدن بزرگترین عنصر
    int getMax() {
        if (isEmpty()) {
            System.out.println("Heap is empty");
            return -1;
        }

        return heap[0];
    }

    // نمایش هیپ
    void display() {
        if (isEmpty()) {
            System.out.println("Heap is empty");
            return;
        }

        System.out.print("Heap: ");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}
