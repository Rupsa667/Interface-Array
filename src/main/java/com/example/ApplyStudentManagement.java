package com.example;
import  java.util.Scanner;
public class ApplyStudentManagement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        StudentManagementSystem manager=new StudentManagementSystem(10);

        while(true){
            System.out.println("1.Add Student");
            System.out.println("2.View All Students");
            System.out.println("3.Search Student By Roll Number");
            System.out.println("4.Delete Student By Roll Number");
            System.out.println("5.Exit");

            System.out.println("Enter your choice : ");
            int choice=sc.nextInt();
            if(choice==5){
                break;
            }
            switch(choice){
                case 1:
                    System.out.println("Enter Roll Number");
                    int rollno=sc.nextInt();
                    System.out.println("Enter Name");
                    String name=sc.next();
                    System.out.println("Enter Age");
                    int age=sc.nextInt();
                    manager.addStudent(rollno,name,age);
                    break;
                    case 2:
                        manager.viewStudent();
                        break;
                        case 3:
                            System.out.println("Enter Roll Number for search:");
                            int sroll=sc.nextInt();
                            manager.searchStudent(sroll);
                            break;
                        case 4:
                            System.out.println("Enter Roll Number for delete student information:");
                              int droll=sc.nextInt();
                              manager.deleteStudent(droll);
                               break;
                            default:
                                System.out.println("Invalid choice");

            }
        }
    }
}

