package com.example.studentprofiledemo;
public class Userprofile
{
     private int id;
     private String name;
     private String department;
     //Getter method
     public int getId(){
         return id;
     }
     //setter method
     public void setId(int id){
         this.id=id;
     }
     public String getName(){
         return name;
     }
     public void setName(String name){
         this.name=name;
     }
     public String getDepartment(){
         return department;
     }
     public void setDepartment(String department){
         this.department=department;
     }
}