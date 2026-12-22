package com.studentmanagement.studentmanagementsystem.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    @NotBlank(message="Name cannot be blank")
    private String name;

    @Min(value=1 , message="Age must be atleast 1")
    @Max(value=120 , message="Age must not be greater then 120") 
    private int age;
    private Integer impcode;
    public Student(){

    }
    public Student(String name,int age,Integer impcode){
        this.name=name;
        this.age=age;
        this.impcode=impcode;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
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
    public void setImpCode(Integer impcode){
        this.impcode=impcode;
    }
    public int getImpCode(){
        return impcode;
    }

}
