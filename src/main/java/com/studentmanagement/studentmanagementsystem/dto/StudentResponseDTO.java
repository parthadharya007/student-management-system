package com.studentmanagement.studentmanagementsystem.dto;

public class StudentResponseDTO {
    private String name;
    private int age;
    private int id;

    public StudentResponseDTO(){

    }
    public StudentResponseDTO(String name,int age,int id){
        this.name=name;
        this.age=age;
        this.id=id;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return age;
    }
    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }


}
