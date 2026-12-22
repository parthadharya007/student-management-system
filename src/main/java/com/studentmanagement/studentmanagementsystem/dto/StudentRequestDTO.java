package com.studentmanagement.studentmanagementsystem.dto;

public class StudentRequestDTO {

   private int age;
   private String name;

   public StudentRequestDTO(){

   }
   public StudentRequestDTO(int age,String name){
    this.age=age;
    this.name=name;
   }
   public String getName(){
    return name;
   }
   public void setName(String name){
    this.name=name;
   }
   public int getAge(){
    return age;
   }
   public void setAge(int age){
    this.age=age;
   }



}
