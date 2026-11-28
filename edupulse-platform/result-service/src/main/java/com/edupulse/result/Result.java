package com.edupulse.result;
import jakarta.persistence.*;
@Entity @Table(name="student_results")
public class Result {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long resultId;
 @Column(nullable=false) private Long studentId; @Column(nullable=false) private String subject; @Column(nullable=false) private Double marks;
 public Result(){} public Long getResultId(){return resultId;} public Long getStudentId(){return studentId;} public void setStudentId(Long v){studentId=v;}
 public String getSubject(){return subject;} public void setSubject(String v){subject=v;} public Double getMarks(){return marks;} public void setMarks(Double v){marks=v;}
 public String getGrade(){if(marks==null)return "N/A";if(marks>=90)return "A+";if(marks>=80)return "A";if(marks>=70)return "B";if(marks>=60)return "C";if(marks>=50)return "D";return "F";}
}
