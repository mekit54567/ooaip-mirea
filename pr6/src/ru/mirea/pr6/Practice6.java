package ru.mirea.pr6;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Scanner;

public class Practice6 {
    private static final File FILE = new File("notes.txt");

    public static void main(String[] args) {
        testList(new ArrayList<>());

        LinkedList<String> queue = new LinkedList<>();
        testList(queue);
        testEnds(queue);

        testList(new MyArrayList<>());
        fileMenu();
    }

    static void testList(List<String> cities) {
        System.out.println("\n" + cities.getClass().getSimpleName());
        cities.add("Москва");
        cities.add("Хабаровск");
        cities.add(1, "Тула");
        System.out.println("После вставки: " + cities);
        System.out.println("По индексу 1: " + cities.get(1));
        cities.set(1, "Казань");
        System.out.println("Размер: " + cities.size());
        for (String city : cities) {
            System.out.println(city);
        }
        System.out.println("Есть Москва: " + cities.contains("Москва"));
        cities.remove("Москва");
        cities.remove(0);
        System.out.println("Осталось: " + Arrays.toString(cities.toArray()));
    }

    static void testEnds(LinkedList<String> queue) {
        queue.addFirst("Омск");
        queue.addLast("Пермь");
        System.out.println("Очередь: " + queue);
        System.out.println("Первый: " + queue.getFirst() + ", последний: " + queue.getLast());
        queue.removeFirst();
        queue.removeLast();
        System.out.println("После удаления с концов: " + queue);
    }

    static void fileMenu() {
        Scanner input = new Scanner(System.in);
        System.out.println("\nФайл: " + FILE.getAbsolutePath());
        while (true) {
            System.out.println("1 — создать и записать, 2 — прочитать, 3 — заменить, 4 — дописать, 0 — выход");
            if (!input.hasNextLine()) {
                return;
            }
            String command = input.nextLine().trim();
            try {
                switch (command) {
                    case "0" -> { return; }
                    case "1", "3", "4" -> {
                        if (command.equals("1") && FILE.exists()) {
                            System.out.println("Файл уже есть. Для замены выберите 3.");
                            continue;
                        }
                        if (!command.equals("1") && !FILE.exists()) {
                            System.out.println("Сначала создайте файл командой 1.");
                            continue;
                        }
                        System.out.println("Введите строку:");
                        if (!input.hasNextLine()) {
                            return;
                        }
                        writeLine(input.nextLine(), command.equals("4"));
                        System.out.println("Готово.");
                    }
                    case "2" -> printFile();
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (IOException e) {
                System.out.println("Ошибка работы с файлом: " + e.getMessage());
            }
        }
    }

    static void writeLine(String text, boolean append) throws IOException {
        try (FileWriter writer = new FileWriter(FILE, StandardCharsets.UTF_8, append)) {
            writer.write(text);
            writer.write(System.lineSeparator());
        }
    }

    static void printFile() throws IOException {
        try (FileReader reader = new FileReader(FILE, StandardCharsets.UTF_8)) {
            int symbol;
            while ((symbol = reader.read()) != -1) {
                System.out.print((char) symbol);
            }
        }
    }
}

class MyArrayList<E> extends AbstractList<E> implements RandomAccess {
    private Object[] data = new Object[2];
    private int size;

    @Override
    public int size() {
        return size;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E get(int index) {
        Objects.checkIndex(index, size);
        return (E) data[index];
    }

    @Override
    public E set(int index, E element) {
        E old = get(index);
        data[index] = element;
        return old;
    }

    @Override
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(index);
        }
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = element;
        size++;
        modCount++;
    }

    @Override
    public E remove(int index) {
        E old = get(index);
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        size--;
        data[size] = null;
        modCount++;
        return old;
    }
}
