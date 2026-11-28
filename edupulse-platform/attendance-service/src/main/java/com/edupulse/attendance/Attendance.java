package com.edupulse.attendance;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="attendance_records")
public class Attendance {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long attendanceId;
 @Column(nullable=false) private Long studentId;
 @Column(nullable=false) private LocalDate date;
 @Column(nullable=false) private String status;
 public Attendance(){} public Long getAttendanceId(){return attendanceId;} public Long getStudentId(){return studentId;} public void setStudentId(Long v){studentId=v;}
 public LocalDate getDate(){return date;} public void setDate(LocalDate v){date=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
