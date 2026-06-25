/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ArrayCircularQueue;

/**
 *
 * @author udula
 */
public class ArrayCircularQueue {

    int[] queue;
    int front;
    int rear;
    int size;
    int capacity;

    public ArrayCircularQueue() {
        capacity = 5;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int value) {

        if (size == capacity) {
            System.out.println("Queue is full");
            return;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;
    }

    public int dequeue() {

        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }

        int value = queue[front];
        front = (front + 1) % capacity;
        size--;

        return value;
    }

    public int peek() {

        if (size == 0) return -1;

        return queue[front];
    }

    public static void main(String[] args) {

        ArrayCircularQueue q = new ArrayCircularQueue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        System.out.println(q.dequeue());
        System.out.println(q.dequeue());

        q.enqueue(60);
        q.enqueue(70);

        System.out.println(q.peek());
    }
}    

