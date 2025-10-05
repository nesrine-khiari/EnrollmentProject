package tn.fst.spring;
import java.util.ArrayList;
import java.util.List;

public class Enrollment {
    private String lectureName;
    private int noPlaces;
    private List<String> students;

    public Enrollment(String lectureName, int noPlaces) {
        this.lectureName = lectureName;
        this.noPlaces = noPlaces;
        this.students = new ArrayList<>();
    }

    public String getLectureName() {
        return lectureName;
    }

    public List<String> getStudents() {
        return students;
    }

    /**
     * Inscrit un étudiant dans le cours correspondant.
     * @throws IllegalStateException si le cours est plein
     */
    public void enrollStudent(String nameStudent, String lectureName) {
        // Vérifie que le cours correspond
        if (!this.lectureName.equalsIgnoreCase(lectureName)) {
            System.out.println("❌ Le cours " + lectureName + " ne correspond pas à " + this.lectureName);
            return;
        }

        // Vérifie si l'étudiant est déjà inscrit
        if (students.contains(nameStudent)) {
            System.out.println("ℹ️ " + nameStudent + " est déjà inscrit au cours " + lectureName);
            return;
        }

        // Vérifie la capacité
        if (students.size() >= noPlaces) {
            throw new IllegalStateException("❌ Plus de places disponibles dans le cours " + lectureName);
        }

        // Ajoute l'étudiant
        students.add(nameStudent);
        System.out.println("✅ " + nameStudent + " ajouté au cours " + lectureName);
    }
}
