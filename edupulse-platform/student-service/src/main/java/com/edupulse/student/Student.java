package com.edupulse.student;
import jakarta.persistence.*;
@Entity @Table(name="students")
public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long studentId;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private String studentClass;
 @Column(nullable=false) private String section;
 public Student(){} public Student(String name,String studentClass,String section){this.name=name;this.studentClass=studentClass;this.section=section;}
 public Long getStudentId(){return studentId;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getStudentClass(){return studentClass;} public void setStudentClass(String v){studentClass=v;}
 public String getSection(){return section;} public void setSection(String v){section=v;}
}
