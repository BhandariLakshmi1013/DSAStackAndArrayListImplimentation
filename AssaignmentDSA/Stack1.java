package AssaignmentDSA;

import java.util.Scanner;

public class Stack1 {
    int[] arr;
    int top;
    int n;

    // Constructor....
    Stack1(int n) {
        arr = new int[n];
        top = 0;
        this.n = n;
    }

    // push() method.....
    boolean push(int x) {
        if (top == n) {
            return false;
        }
        arr[top++] = x;
        return true;
    }

    // pop() method.....
    int pop() {
        if (top == 0) {
            return -1;
        }
        return arr[--top];
    }

    // top method....
    int top() {
        if (top == 0) return -1;
        return arr[top - 1];
    }

    // size method....
    int size() {
        return top;
    }

    // search.....
    int search(int x) {
        for (int i = top - 1; i >= 0; i--) {
            if (arr[i] == x) {
                return top - i;
            }
        }
        return -1;
    }
}