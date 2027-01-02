package com.ohgiraffers.practice.level01.basic;

public class Application01 {

    public static void main(String[] args) {

        Student[] students = new Student[3];
        students[0] = new Student("학생1", 90);
        students[1] = new Student("학생2", 80);
        students[2] = new Student("학생3", 70);

        for (Student student : students) {
            System.out.println("이름: " + student.name + ", 점수: " + student.score);
        }

    }

}
