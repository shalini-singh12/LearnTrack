package com.airtribe.learntrack.util;

public class IdGenerator {
        //Counters are static so every part of the program shares one sequence of IDs. They are private so only the getNext methods can change them.
        private static int studentIdCounter=0;
        private static int courseIdCounter=0;
        private static int enrollmentIdCounter=0;

    private IdGenerator() {
    }

    public static int getNextStudentId(){
            return studentIdCounter=studentIdCounter+1;
        }

        public static int getNextCourseId(){
            return courseIdCounter=courseIdCounter+1;
        }

        public static int getNextEnrollmentId(){
            return enrollmentIdCounter=enrollmentIdCounter+1;
        }
    }

