package com.algorithms.friend.employee;

public class ArrayEmployeeDirectory {
    private final Employee[] directory;
    private int size = 0;

    public ArrayEmployeeDirectory(int capacity) {
        this.directory = new Employee[capacity];
    }

    public boolean add(Employee employee) {
        if (size >= directory.length) {
            return false;
        }
        directory[size++] = employee;
        return true;
    }

    public Employee find(String id) {
        for (int i = 0; i < size; i++) {
            if (directory[i].getId().equals(id)) {
                return directory[i];
            }
        }
        return null;
    }

    public void listAll() {
        for (int i = 0; i < size; i++) {
            System.out.println(directory[i]);
        }
    }

    public boolean remove(String id) {
        int targetIdx = -1;
        for (int i = 0; i < size; i++) {
            if (directory[i].getId().equals(id)) {
                targetIdx = i;
                break;
            }
        }

        if (targetIdx == -1) return false;

        for (int i = targetIdx; i < size - 1; i++) {
            directory[i] = directory[i + 1];
        }

        directory[--size] = null;
        return true;
    }

    public int size() {
        return size;
    }
}
