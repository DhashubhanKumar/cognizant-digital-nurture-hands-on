package com.algorithms.friend.task;

/**
 * Singly Linked List with head and tail pointers.
 * Having a tail pointer optimizes list insertions to O(1).
 */
public class TaskSinglyLinkedList {
    private Node head;
    private Node tail;

    private static class Node {
        Task task;
        Node next;

        Node(Task task) {
            this.task = task;
        }
    }

    /**
     * O(1) tail-append insertion.
     */
    public void append(Task task) {
        Node newNode = new Node(task);
        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public Task search(String id) {
        Node current = head;
        while (current != null) {
            if (current.task.getId().equals(id)) {
                return current.task;
            }
            current = current.next;
        }
        return null;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.println(current.task);
            current = current.next;
        }
    }

    public boolean delete(String id) {
        if (head == null) return false;

        if (head.task.getId().equals(id)) {
            if (head == tail) {
                tail = null;
            }
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.task.getId().equals(id)) {
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
