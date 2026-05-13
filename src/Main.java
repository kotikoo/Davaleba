import java.util.ArrayList;
import java.util.HashMap;

abstract class Person {
    String saxeli;
    int id;

    Person(String saxeli, int id) {
        this.saxeli = saxeli;
        this.id = id;
    }

    abstract void displayInfo();
}

class Student extends Person {
    ArrayList<String> kursebi = new ArrayList<>();

    Student(String saxeli, int id) {
        super(saxeli, id);
    }

    void addCourse(String kursi) {
        kursebi.add(kursi);
    }

    int getCoursesCount() {
        return kursebi.size();
    }

    @Override
    void displayInfo() {
        System.out.println("სტუდენტის სახელი: " + saxeli);
        System.out.println("სტუდენტის ID: " + id);
        System.out.println("კურსები: " + kursebi);
        System.out.println("კურსების რაოდენობა: " + getCoursesCount());
        System.out.println();
    }
}

class Lecturer extends Person {
    ArrayList<String> saswavloKursebi = new ArrayList<>();

    Lecturer(String saxeli, int id) {
        super(saxeli, id);
    }

    void addTeachingCourse(String kursi) {
        saswavloKursebi.add(kursi);
    }

    @Override
    void displayInfo() {
        System.out.println("ლექტორი: " + saxeli);
        System.out.println("ლექოტრის ID: " + id);
        System.out.println("კურსი: " + saswavloKursebi);
        System.out.println();
    }
}

class Course {
    String kursisSaxeli;
    Lecturer leqtori;
    ArrayList<Student> studentebi = new ArrayList<>();

    Course(String kursisSaxeli, Lecturer leqtori) {
        this.kursisSaxeli = kursisSaxeli;
        this.leqtori = leqtori;

        leqtori.addTeachingCourse(kursisSaxeli);
    }

    void addStudent(Student studenti) {
        studentebi.add(studenti);
        studenti.addCourse(kursisSaxeli);
    }

    void removeStudent(Student studenti) {
        studentebi.remove(studenti);
        studenti.kursebi.remove(kursisSaxeli);
    }

    void displayCourseInfo() {
        System.out.println("კურსი: " + kursisSaxeli);
        System.out.println("ლექტორი: " + leqtori.saxeli);
        System.out.println("სტუდენტები:");

        for (Student studenti : studentebi) {
            System.out.println("- " + studenti.saxeli + " ID: " + studenti.id);
        }

        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        HashMap<Integer, Student> studentebisMap = new HashMap<>();
        HashMap<String, Course> kursebisMap = new HashMap<>();

        Student studenti1 = new Student("Gela", 1);
        Student studenti2 = new Student("Nika", 2);
        Student studenti3 = new Student("Luka", 3);

        Lecturer leqtori1 = new Lecturer("Giorgi", 101);
        Lecturer leqtori2 = new Lecturer("Nino", 102);

        Course kursi1 = new Course("Java", leqtori1);
        Course kursi2 = new Course("Databases", leqtori2);

        studentebisMap.put(studenti1.id, studenti1);
        studentebisMap.put(studenti2.id, studenti2);
        studentebisMap.put(studenti3.id, studenti3);

        kursebisMap.put(kursi1.kursisSaxeli, kursi1);
        kursebisMap.put(kursi2.kursisSaxeli, kursi2);

        kursi1.addStudent(studenti1);
        kursi1.addStudent(studenti2);

        kursi2.addStudent(studenti1);
        kursi2.addStudent(studenti3);

        kursi1.displayCourseInfo();
        kursi2.displayCourseInfo();

        studenti1.displayInfo();
        studenti2.displayInfo();
        studenti3.displayInfo();

        leqtori1.displayInfo();
        leqtori2.displayInfo();

        Student modzebniliStudenti = studentebisMap.get(1);

        if (modzebniliStudenti != null) {
            System.out.println("სტუდენტი:");
            modzebniliStudenti.displayInfo();
        }

        kursi1.removeStudent(studenti2);

        System.out.println("წაშლილია:");

        kursi1.displayCourseInfo();
    }
}