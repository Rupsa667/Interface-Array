package com.example;

interface StudentOperation{
    void addStudent(int rolln,String name,int age);
    void viewStudent();
    void searchStudent(int roll);
    void deleteStudent(int roll);
}
public class Student {
int rollo;
String name;
int age;
public Student(int roll,String name,int age){
    this.rollo=roll;
    this.name=name;
    this.age=age;
}
void display(){
    System.out.println("Roll no."+rollo+" Name:"+name+" Age:"+age);
}
}
