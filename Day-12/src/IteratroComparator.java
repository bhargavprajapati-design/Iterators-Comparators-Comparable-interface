import java.time.LocalDate;
import java.util.*;


//04
//    class CountUpTo implements Iterator<Integer> {
//        private int current = 0;
//        private final int max;
//        public CountUpTo(int max) {
//            this.max = max;
//        }
//        @Override
//        public boolean hasNext() {
//            return current < max;
//        }
//        @Override
//        public Integer next() {
//            return ++current;
//        }
//    }


  //07
//class NamesStartingWithA implements Iterator<String> {
//    private final Iterator<String> base;
//    private String nextItem;
//    private boolean hasNextItem;
//
//    public NamesStartingWithA(Iterator<String> base) {
//        this.base = base;
//        advance();
//    }
//
//    private void advance() {
//        hasNextItem = false;
//        while (base.hasNext()) {
//            String val = base.next();
//            if (val.startsWith("A")) {
//                nextItem = val;
//                hasNextItem = true;
//                return;
//            }
//        }
//    }
//    @Override
//    public boolean hasNext() {
//        return hasNextItem;
//    }
//    @Override
//    public String next() {
//        if (!hasNextItem) throw new NoSuchElementException();
//        String result = nextItem;
//        advance();
//        return result;
//    }
//}


  //12
//class Employee{
//      String name;
//      double salary;
//      Employee(String name, double salary) {
//          this.name = name;
//          this.salary = salary;
//      }
//      @Override
//      public String toString() {
//          return name + " : " + salary;
//      }
//  }


  //13
//  class Person {
//      String name;
//      int age;
//      Person(String name, int age) {
//          this.name = name;
//          this.age = age;
//      }
//      @Override
//      public String toString() {
//          return name + " : " + age;
//      }
//  }


  //14
//  class Student {
//      String name;
//      int grade;
//      int rollNumber;
//
//      Student(String name, int grade, int rollNumber) {
//          this.name = name;
//          this.grade = grade;
//          this.rollNumber = rollNumber;
//      }
//
//      @Override
//      public String toString() {
//          return name + " (Grade: " + grade + ", Roll: " + rollNumber + ")";
//      }
//  }



    //21
//    class Student implements Comparable<Student> {
//        String name;
//        int marks;
//
//        Student(String name, int marks) {
//            this.name = name;
//            this.marks = marks;
//        }
//
//        @Override
//        public int compareTo(Student other) {
//            return this.marks - other.marks; // ascending order
//        }
//
//        @Override
//        public String toString() {
//            return name + " : " + marks;
//        }
//    }


 //22
// class Product implements Comparable<Product> {
//     String name;
//     double price;
//
//     public Product(String name, double price) {
//         this.name = name;
//         this.price = price;
//     }
//
//     @Override
//     public int compareTo(Product other) {
//         return Double.compare(this.price, other.price); // ascending price
//     }
//
//     @Override
//     public String toString() {
//         return name + " : $" + price;
//     }
// }



    //23
//    class Book implements Comparable<Book> {
//        String title;
//        double price;
//
//        public Book(String title, double price) {
//            this.title = title;
//            this.price = price;
//        }
//
//        @Override
//        public int compareTo(Book other) {
//            return this.title.compareTo(other.title);
//        }
//
//        @Override
//        public String toString() {
//            return title + " : $" + price;
//        }
//    }



    //24
//    class Employee implements Comparable<Employee> {
//        int employeeId;
//        String name;
//
//        public Employee(int employeeId, String name) {
//            this.employeeId = employeeId;
//            this.name = name;
//        }
//
//        // Natural ordering: ascending by employeeId
//        @Override
//        public int compareTo(Employee other) {
//            return this.employeeId - other.employeeId;
//        }
//
//        @Override
//        public String toString() {
//            return employeeId + " : " + name;
//        }
//    }


    //25
//    class Task implements Comparable<Task> {
//        String name;
//        int priority;
//        long timestamp;
//
//        public Task(String name, int priority, long timestamp) {
//            this.name = name;
//            this.priority = priority;
//            this.timestamp = timestamp;
//        }
//
//        @Override
//        public int compareTo(Task other) {
//            int priorityCompare = Integer.compare(other.priority, this.priority);
//            if (priorityCompare != 0) {
//                return priorityCompare;
//            }
//            return Long.compare(this.timestamp, other.timestamp);
//        }
//
//        @Override
//        public String toString() {
//            return name + " [Priority: " + priority + ", Timestamp: " + timestamp + "]";
//        }
//    }




public class IteratroComparator {
    public static void main(String[] args) throws ConcurrentModificationException {


        //01
//        ArrayList<Integer> a1 = new ArrayList<>();
//        a1.add(1);
//        a1.add(2);
//        a1.add(3);
//        a1.add(4);
//        a1.add(5);
//        System.out.println(a1);
//
//        Iterator<Integer> it = a1.iterator();
//
//        while (it.hasNext()){
//            int ite = it.next();
//            if (ite % 2 != 0){
//                it.remove();
//            }
//        }
//        System.out.println(a1);



        //02
//        ArrayList<Integer> a2 = new ArrayList<>();
//        a2.add(1);
//        a2.add(2);
//        a2.add(3);
//        a2.add(4);
//        a2.add(5);
//        System.out.println(a2);
//
//        ListIterator<Integer> l1 = a2.listIterator();
//        while (l1.hasNext()){
//            int lite = l1.next();
//            System.out.print(lite + " ");
//        }
//        System.out.println();
//
//        while (l1.hasPrevious()){
//            int lite1 = l1.previous();
//            System.out.print(lite1 + " ");
//        }
//        System.out.println();



        //03
//        ArrayList<String> a3 = new ArrayList<>();
//        a3.add("Bhargav");
//        a3.add("Rishabh");
//        a3.add("Paresh");
//        a3.add("Chirag");
//        System.out.println(a3);
//
//        ListIterator<String> l2 = a3.listIterator();
//        while (l2.hasNext()) {
//            String s2 = l2.next();
//            l2.set(s2.toUpperCase());
//        }
//        System.out.println("Modified list (uppercase): " + a3);




        //04
//        CountUpTo range = new CountUpTo(5);
//
//        for (CountUpTo it = range; it.hasNext(); ) {
//            int n = it.next();
//            System.out.println(n);
//        }




        //05
//        HashMap<String, Integer> ff = new HashMap<>();
//
//        ff.put("Bhargav", 20);
//        ff.put("Rishabh", 27);
//        ff.put("Paresh", 29);
//        System.out.println(ff);
//
//        Iterator<String> l3 = ff.keySet().iterator();
//        while (l3.hasNext()){
//            String key = l3.next();
//            System.out.println(key + " : " + ff.get(key));
//
//        }
//        ff.put("Chirag", 29);
//        System.out.println(ff);



        //06
//        Vector<Integer> v1 = new Vector<>();
//        v1.add(1);
//        v1.add(2);
//        v1.add(3);
//        v1.add(4);
//        Iterator<Integer> it = v1.iterator();
//        while (it.hasNext()) {
//            System.out.println(it.next());
//        }


        //07
//        List<String> s3 = List.of("Bhargav", "Rishabh", "Paresh", "Chirag", "Amala", "Aryan");
//        NamesStartingWithA it = new NamesStartingWithA(s3.iterator());
//        while (it.hasNext()){
//            System.out.println(it.next());
//        }




        //08
//        List<String> names = List.of("Bhargav", "Rishabh", "Paresh", "Chirag", "Amal", "Abhishek");
//        Spliterator<String> spiltIt1 = names.spliterator();
//        Spliterator<String> splitIt2 = spiltIt1.trySplit();
//
//        Thread t1 = new Thread(() -> {
//            System.out.println("Thread 1 processing:");
//                spiltIt1.forEachRemaining(System.out::println);
//        });
//        Thread t2 = new Thread(() -> {
//            System.out.println("Thread 2 processing:");
//            if (splitIt2 != null) {
//                splitIt2.forEachRemaining(System.out::println);
//            }
//        });
//        t1.start();
//        t2.start();
//        try {
//            t1.join();
//            t2.join();
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }



        //09
//        LinkedList<String> l5 = new LinkedList<>();
//
//        l5.add("Bhargav");
//        l5.add("Rishabh");
//        l5.add("Paresh");
//        l5.add("Chirag");
//        System.out.println(l5);
//
//        Iterator<String> lit = l5.descendingIterator();
//        while (lit.hasNext()){
//            String s5 = lit.next();
//            System.out.println(s5);
//        }



        //10
//        Map<String, Integer> l6 = new HashMap<>();
//        l6.put("Bhargav", 20);
//        l6.put("Rishabh", 27);
//        l6.put("Paresh", 20);
//        l6.put("Chirag", 20);
//        System.out.println(l6);
//
//        Iterator<Map.Entry<String, Integer>> lit1 = l6.entrySet().iterator();
//        while (lit1.hasNext()){
//            Map.Entry<String,Integer> en = lit1.next();
//            System.out.println("Key: " + en.getKey() + " " + "Values: " + en.getValue());
//        }



        //11
//        List<String> l7 = new ArrayList<>(Arrays.asList("Bhargav", "Rishabh", "Paresh","Chirag"));
//        l7.sort(Comparator.comparing(String::intern));
//        System.out.println(l7);


        //12
//        List<Employee> employees = new ArrayList<>();
//        employees.add(new Employee("Bhargav", 500000));
//        employees.add(new Employee("Rishabh", 1000000));
//        employees.add(new Employee("Paresh", 150000));
//        System.out.println(employees);
//        employees.sort(Comparator.comparingDouble(emp -> emp.salary));
//        System.out.println("Employees sorted by salary:");
//        employees.forEach(System.out::println);



        //13
//        List<Person> people = new ArrayList<>();
//        people.add(new Person("Bhargav", 25));
//        people.add(new Person("Rishabh", 27));
//        people.add(new Person("Bhargav", 28));
//        people.add(new Person("Chirag", 22));
//
//        people.sort(Comparator.comparing((Person p) -> p.name).thenComparing((Person p) -> p.age));
//        people.forEach(System.out::println);



        //14
//        List<String> names = new ArrayList<>(Arrays.asList("Bhargav", "Rishabh", "Paresh", "Chirag", "Amal", "Abhishek"));
//        names.sort(Comparator.reverseOrder());
//        System.out.println("Reverse sorted names: " + names);


        //15
//        List<LocalDate> dates = new ArrayList<>();
//        dates.add(LocalDate.of(2025, 12, 5));
//        dates.add(LocalDate.of(2023, 1, 20));
//        dates.add(LocalDate.of(2024, 7, 15));
//
//        dates.sort((d1, d2) -> d1.compareTo(d2));
//        System.out.println("Ascending: " + dates);
//
//        dates.sort((d1, d2) -> d2.compareTo(d1));
//        System.out.println("Descending: " + dates);


        //16
//        List<String> names = new ArrayList<>(Arrays.asList("Bhargav", "rishabh", "Paresh", "chirag", "Amal", "abhishek"));
//        names.sort(String.CASE_INSENSITIVE_ORDER);
//        System.out.println("Case-insensitive sorted list: " + names);


        //17
//        List<Student> students = new ArrayList<>();
//        students.add(new Student("Bhargav", 90, 5));
//        students.add(new Student("Rishabh", 95, 2));
//        students.add(new Student("Paresh", 90, 3));
//        students.add(new Student("Chirag", 85, 4));
//        students.sort(Comparator.comparingInt((Student s) -> s.grade).thenComparingInt(s -> s.rollNumber));
//        students.forEach(System.out::println);



        //18
//        List<String> phrases = new ArrayList<>(Arrays.asList("Bhargav Prajapati", "Rishabh Prajapati", "Paresh Mehta", "Chirag Patel", "Amal Singh"));
//        Comparator<String> lastWordComparator = (s1, s2) -> {
//            String last1 = s1.substring(s1.lastIndexOf(" ") + 1);
//            String last2 = s2.substring(s2.lastIndexOf(" ") + 1);
//            return last1.compareTo(last2);
//        };
//        phrases.sort(lastWordComparator);
//        phrases.forEach(System.out::println);


        //19
//        TreeSet<Integer> n1 = new TreeSet<>(Comparator.reverseOrder());
//        n1.add(10);
//        n1.add(5);
//        n1.add(20);
//        n1.add(15);
//
//        System.out.println("TreeSet in descending order: " + n1);



        //20
//        List<String> files = new ArrayList<>(Arrays.asList("document.txt", "image.jpeg", "archive.zip", "notes.pdf", "music.mp3"));
//        Comparator<String> extensionComparator = (f1, f2) -> {
//            String ext1 = f1.substring(f1.lastIndexOf('.') + 1);
//            String ext2 = f2.substring(f2.lastIndexOf('.') + 1);
//            return ext1.compareTo(ext2);
//        };
//        files.sort(extensionComparator);
//        files.forEach(System.out::println);



        //21
//        List<Student> students = new ArrayList<>();
//        students.add(new Student("Bhargav", 85));
//        students.add(new Student("Rishabh", 95));
//        students.add(new Student("Paresh", 75));
//        students.add(new Student("Chirag", 85));
//
//        Collections.sort(students);
//
//        for (Student s : students) {
//            System.out.println(s);
//        }


        //22
//        Set<Product> products = new TreeSet<>();
//        products.add(new Product("Laptop", 1200.50));
//        products.add(new Product("Smartphone", 799.99));
//        products.add(new Product("Tablet", 450.00));
//        products.add(new Product("Headphones", 150.25));
//
//        for (Product p : products) {
//            System.out.println(p);
//        }


        //23
//        List<Book> books = new ArrayList<>();
//        books.add(new Book("Harry Potter", 29.99));
//        books.add(new Book("A Tale of Two Cities", 15.50));
//        books.add(new Book("Lord of the Rings", 35.00));
//        books.add(new Book("The Hobbit", 25.00));
//
//        Collections.sort(books);
//        for (Book b : books) {
//            System.out.println(b);
//        }


        //24
//        Set<Employee> employeeSet = new TreeSet<>();
//        employeeSet.add(new Employee(105, "Alice"));
//        employeeSet.add(new Employee(102, "Bob"));
//        employeeSet.add(new Employee(110, "Charlie"));
//        employeeSet.add(new Employee(101, "Diana"));
//
//        for (Employee e : employeeSet) {
//            System.out.println(e);
//        }


        //25
//        List<Task> tasks = new ArrayList<>();
//        tasks.add(new Task("Task A", 3, 1700000000000L));
//        tasks.add(new Task("Task B", 2, 1700000001000L));
//        tasks.add(new Task("Task C", 3, 1700000000500L));
//        tasks.add(new Task("Task D", 1, 1700000002000L));
//
//        Collections.sort(tasks);
//        System.out.println("Tasks sorted as:\nHighest priority first\nIf priority equal → older timestamps first\n");
//        for (Task t : tasks) {
//            System.out.println(t);
//        }



    }
}
