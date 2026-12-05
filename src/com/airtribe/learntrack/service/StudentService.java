package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.ArrayList;

public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();

    // This method add a Student object that already exists
    public Student addStudent(Student student) {
        if (student == null) {
            throw new InvalidInputException("Student list cannot be empty.");
        }
        students.add(student);
        return student;
    }

    // build the Student from raw details, and generate student ID here
    public Student addStudent(String firstName, String lastName, String email, int batch) {
        checkName(firstName, lastName);
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch, true);
        return addStudent(student);
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student", id);
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    // This method change only the batch
    public void updateStudent(int id, int newBatch) {
        Student student = findStudentById(id);
        student.setBatch(newBatch);
    }

    // This method update the name
    public void updateStudent(int id, String firstName, String lastName) {
        checkName(firstName, lastName);
        Student student = findStudentById(id);
        student.setFirstName(firstName);
        student.setLastName(lastName);
    }

    // The student instance stays in the list but is marked inactive
    public void deactivateStudent(int id) {
        findStudentById(id).setActive(false);
    }

    // The student instance is removed from the list
    public void removeStudent(int id) {
        Student student = findStudentById(id);
        students.remove(student);
    }

    private void checkName(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty() || lastName == null || lastName.trim().isEmpty()) {
            throw new InvalidInputException("First name and last name cannot be empty.");
        }
    }
}