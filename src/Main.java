class Student {
    String lastName;
    String firstName;
    int groupNumber;
    String faculty;

    public Student(String lastName, String firstName, int groupNumber, String faculty) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.groupNumber = groupNumber;
        this.faculty = faculty;
    }

    @Override
    public String toString() {
        return String.format("Студент: %-15s %-10s | Група: %-5d | Факультет: %s",
                lastName, firstName, groupNumber, faculty);
    }
}

public class Main {
    public static void insertionSort(Student[] array) {
        for (int i = 1; i < array.length; i++) {
            Student key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j].groupNumber > key.groupNumber) {
                array[j + 1] = array[j];
                j = j - 1;
            }
            array[j + 1] = key;
        }
    }

    public static void printArray(Student[] array) {
        for (Student student : array) {
            System.out.println(student);
        }
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student("Шевченко", "Тарас", 302, "ФІОТ"),
                new Student("Франко", "Іван", 105, "ФПМ"),
                new Student("Українка", "Леся", 201, "ФІОТ"),
                new Student("Коцюбинський", "Михайло", 101, "ІТС"),
                new Student("Симоненко", "Василь", 302, "ФПМ"),
                new Student("Стус", "Василь", 205, "ФЕА")
        };

        System.out.println("--- Масив до сортування ---");
        printArray(students);

        insertionSort(students);

        System.out.println("\n--- Масив після сортування (Вставкою, за зростанням номера групи) ---");
        printArray(students);
    }
}