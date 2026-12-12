package ru.mirea.pr5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student> {
    private final int iDNumber;
    private final String name;
    private final int score;

    Student(int iDNumber, String name, int score) {
        this.iDNumber = iDNumber;
        this.name = name;
        this.score = score;
    }

    int getScore() {
        return score;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(iDNumber, other.iDNumber);
    }

    @Override
    public String toString() {
        return name + " (ID " + iDNumber + ", балл " + score + ")";
    }
}

class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return Integer.compare(b.getScore(), a.getScore());
    }
}

public class StudentSortDemo {
    public static void main(String[] args) {
        Student[] students = {
            new Student(34, "Антон", 76),
            new Student(12, "Лена", 85),
            new Student(27, "Игорь", 93),
            new Student(18, "Даша", 85)
        };
        System.out.println("Исходный массив: " + Arrays.toString(students));

        Student[] byId = students.clone();
        insertionSort(byId);
        System.out.println("Вставки по ID: " + Arrays.toString(byId));

        Student[] byScore = students.clone();
        quickSort(byScore, 0, byScore.length - 1, new SortingStudentsByGPA());
        System.out.println("Быстрая по баллам: " + Arrays.toString(byScore));

        List<Student> first = List.of(students[0], students[1]);
        List<Student> second = List.of(students[2], students[3]);
        System.out.println("Список 1: " + first);
        System.out.println("Список 2: " + second);
        System.out.println("Слияние по ID: " + mergeSort(first, second));
    }

    static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;
            while (j >= 0 && students[j].compareTo(current) > 0) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = current;
        }
    }

    static void quickSort(Student[] students, int left, int right, Comparator<Student> order) {
        if (left >= right) {
            return;
        }
        Student pivot = students[left + (right - left) / 2];
        int i = left;
        int j = right;
        while (i <= j) {
            while (order.compare(students[i], pivot) < 0) {
                i++;
            }
            while (order.compare(students[j], pivot) > 0) {
                j--;
            }
            if (i <= j) {
                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;
                i++;
                j--;
            }
        }
        quickSort(students, left, j, order);
        quickSort(students, i, right, order);
    }

    static List<Student> mergeSort(List<Student> first, List<Student> second) {
        return merge(mergeSort(first), mergeSort(second));
    }

    static List<Student> mergeSort(List<Student> students) {
        if (students.size() <= 1) {
            return new ArrayList<>(students);
        }
        int middle = students.size() / 2;
        List<Student> left = mergeSort(students.subList(0, middle));
        List<Student> right = mergeSort(students.subList(middle, students.size()));
        return merge(left, right);
    }

    static List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
        return result;
    }
}
