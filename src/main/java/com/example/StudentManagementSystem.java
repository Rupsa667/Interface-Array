package com.example;

class StudentManagementSystem implements StudentOperation {
    private Student[] students;
    private int count;

    StudentManagementSystem(int size) {
        students = new Student[size];
        count = 0;
    }

    @Override
    public void addStudent(int rollp, String name, int age) {
        if(count>=students.length) {
            System.out.println("student list is full");
            return;
   }
        students[count] = new Student(rollp,name,age);
        count++;
        System.out.println("student added successfully");
    }

    @Override
    public void viewStudent() {
        if(count==0) {
            System.out.println("student list is empty");
            return;
        }
        System.out.println("students details:");
        for(int i=0;i<count;i++) {
            students[i].display();
        }
    }

    @Override
    public void searchStudent(int roll) {
        if(count==0) {
            System.out.println("student list is empty");
            return;
        }
        for(int i=0;i<count;i++) {
            if(students[i].rollo==roll) {
                students[i].display();
                return;
            }
        }
        System.out.println("student not found");
    }

    @Override
    public void deleteStudent(int roll) {
         if(count==0) {
             System.out.println("student list is empty");
             return;
         }
       for(int i=0;i<count;i++) {
           if(students[i].rollo==roll) {
               for(int j=i;j<count-1;j++) {
                   students[j]=students[j+1];
               }
               students[count-1]=null;
               count--;
               System.out.println("student deleted successfully");
               return;
           }

       }
        System.out.println("student not found");
    }
}
