record Person(String name, int age) {
}

public class RecordExample {
    public static void main(String[] args) {

        Person p1 = new Person("John", 20);
        Person p2 = new Person("Alice", 18);

        System.out.println(p1);
        System.out.println(p2);
    }
}
