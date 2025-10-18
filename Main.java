class Node {
    int data;
    Node next;

    // constructor to initialize a new node with data
    Node(int new_data) {
        this.data = new_data;
        this.next = null;
    }
}

public class Main {
    public static void main(String[] args) {
        int n = 100000;
        Node head = null;
        Node tail = null;
        for ( int i = 2; i <= n; i++ ) {
            if (isPrime(i)) {
                Node newNode = new Node(i);
                if (head == null) {
                    head = newNode;
                    tail = newNode;
                } else {
                    tail.next = newNode;
                    tail = newNode;
                }
            }
        } 
        
        Node headPrime = null;
        Node tailPrime = null;
        Node current = head;
        
        while (current != null) {
            if (String.valueOf(current.data).contains("3")) {
                Node newNode = new Node(current.data);
                if (headPrime == null) {
                    headPrime = newNode;
                    tailPrime = newNode;
                } else {
                    tailPrime.next = newNode;
                    tailPrime = newNode;
                }
            }
            current = current.next;
        }

        int sum = 0;
        Node temp = headPrime;
        while (temp != null) {
            sum += temp.data;
            temp = temp.next;
        }

        System.out.println("Sum of all prime numbers containing digit '3' up to " + n + " is: " + sum);
    }

    static boolean isPrime(int num) {
        if (num < 2) return false;
        if (num == 2) return true;
            if (num % 2 == 0) return false;
            for (int i = 3; i * i <= num; i += 2) {
                if (num % i == 0) return false;
            }
            return true;
        }
}