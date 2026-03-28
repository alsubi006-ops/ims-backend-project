package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
@RestController
@RequestMapping("/student")

public class StudentController {

    // LOGIN API
    @PostMapping("/login")
    public String login(@RequestBody Student student) {

        if (student.getEmail().equals("student@gmail.com")
                && student.getPassword().equals("1234")) {

            return "Login Successful";
        }

        return "Invalid Login";
    }


    // ATTENDANCE API
    @GetMapping("/attendance")
    public Map<String, Object> getAttendance() {

        Map<String, Object> response = new HashMap<>();
        response.put("attendancePercentage", 85);

        return response;
    }


    // TIMETABLE API
    @GetMapping("/timetable")
    public Map<String, Object> getTimetable(@RequestParam String dept,
                                            @RequestParam int sem) {

        Map<String, Object> timetable = new HashMap<>();

        if(sem == 4){

            // ================= CSBS =================
            if(dept.equalsIgnoreCase("CSBS")){

                timetable.put("Monday", List.of(
                        Map.of("period",1,"subject","Business Analytics","subjectHandler","Dr Kumar"),
                        Map.of("period",2,"subject","Java Programming","subjectHandler","Dr Meena"),
                        Map.of("period",3,"subject","DBMS","subjectHandler","Prof Ravi"),
                        Map.of("period",4,"subject","Statistics","subjectHandler","Dr Priya"),
                        Map.of("period",5,"subject","Break","subjectHandler",""),
                        Map.of("period",6,"subject","Analytics Lab","subjectHandler","Dr Meena"),
                        Map.of("period",7,"subject","Communication","subjectHandler","Dr Anitha")
                ));

                timetable.put("Tuesday", List.of(
                        Map.of("period",1,"subject","DBMS","subjectHandler","Prof Ravi"),
                        Map.of("period",2,"subject","Business Analytics","subjectHandler","Dr Kumar"),
                        Map.of("period",3,"subject","Java Programming","subjectHandler","Dr Meena"),
                        Map.of("period",4,"subject","Statistics","subjectHandler","Dr Priya"),
                        Map.of("period",5,"subject","Break","subjectHandler",""),
                        Map.of("period",6,"subject","Lab","subjectHandler","Dr Meena"),
                        Map.of("period",7,"subject","Seminar","subjectHandler","Dr Anitha")
                ));

                timetable.put("Wednesday", timetable.get("Monday"));
                timetable.put("Thursday", timetable.get("Tuesday"));
                timetable.put("Friday", timetable.get("Monday"));
            }

            // ================= CSE =================
            else if(dept.equalsIgnoreCase("CSE")){

                timetable.put("Monday", List.of(
                        Map.of("period",1,"subject","Operating Systems","subjectHandler","Dr Kumar"),
                        Map.of("period",2,"subject","Java","subjectHandler","Dr Meena"),
                        Map.of("period",3,"subject","DBMS","subjectHandler","Prof Ravi"),
                        Map.of("period",4,"subject","Computer Networks","subjectHandler","Dr Priya"),
                        Map.of("period",5,"subject","Break","subjectHandler",""),
                        Map.of("period",6,"subject","Java Lab","subjectHandler","Dr Meena"),
                        Map.of("period",7,"subject","Maths","subjectHandler","Dr Anitha")
                ));

                timetable.put("Tuesday", List.of(
                        Map.of("period",1,"subject","DBMS","subjectHandler","Prof Ravi"),
                        Map.of("period",2,"subject","OS","subjectHandler","Dr Kumar"),
                        Map.of("period",3,"subject","Java","subjectHandler","Dr Meena"),
                        Map.of("period",4,"subject","CN","subjectHandler","Dr Priya"),
                        Map.of("period",5,"subject","Break","subjectHandler",""),
                        Map.of("period",6,"subject","Lab","subjectHandler","Dr Meena"),
                        Map.of("period",7,"subject","Seminar","subjectHandler","Dr Anitha")
                ));

                timetable.put("Wednesday", timetable.get("Monday"));
                timetable.put("Thursday", timetable.get("Tuesday"));
                timetable.put("Friday", timetable.get("Monday"));
            }

            // ================= ECE =================
            else if(dept.equalsIgnoreCase("ECE")){

                timetable.put("Monday", List.of(
                        Map.of("period",1,"subject","Signals","subjectHandler","Dr Arun"),
                        Map.of("period",2,"subject","Digital Electronics","subjectHandler","Dr Kavitha"),
                        Map.of("period",3,"subject","Microprocessors","subjectHandler","Prof Manoj"),
                        Map.of("period",4,"subject","Communication","subjectHandler","Dr Devi"),
                        Map.of("period",5,"subject","Break","subjectHandler",""),
                        Map.of("period",6,"subject","Lab","subjectHandler","Dr Kavitha"),
                        Map.of("period",7,"subject","Maths","subjectHandler","Dr Arun")
                ));

                timetable.put("Tuesday", timetable.get("Monday"));
                timetable.put("Wednesday", timetable.get("Monday"));
                timetable.put("Thursday", timetable.get("Monday"));
                timetable.put("Friday", timetable.get("Monday"));
            }

            // ================= MECH =================
            else if(dept.equalsIgnoreCase("MECH")){

                timetable.put("Monday", List.of(
                        Map.of("period",1,"subject","Thermodynamics","subjectHandler","Dr Ramesh"),
                        Map.of("period",2,"subject","Mechanics","subjectHandler","Dr Karthik"),
                        Map.of("period",3,"subject","Manufacturing","subjectHandler","Prof Suresh"),
                        Map.of("period",4,"subject","Design","subjectHandler","Dr Priya"),
                        Map.of("period",5,"subject","Break","subjectHandler",""),
                        Map.of("period",6,"subject","Workshop","subjectHandler","Mr Raj"),
                        Map.of("period",7,"subject","Seminar","subjectHandler","Dr Ramesh")
                ));

                timetable.put("Tuesday", timetable.get("Monday"));
                timetable.put("Wednesday", timetable.get("Monday"));
                timetable.put("Thursday", timetable.get("Monday"));
                timetable.put("Friday", timetable.get("Monday"));
            }
        }

        return timetable;
    }
    // INTERNAL MARKS API (CAT1, CAT2, CAT3 FOR EACH SUBJECT)
    @GetMapping("/internalmarks")
    public Map<String, Object> getInternalMarks() {

        Map<String, Object> response = new HashMap<>();

        Map<String, Object> aiml = new HashMap<>();
        aiml.put("cat1", 30);
        aiml.put("cat2", 28);
        aiml.put("cat3", 29);

        Map<String, Object> os = new HashMap<>();
        os.put("cat1", 43);
        os.put("cat2", 40);
        os.put("cat3", 42);

        Map<String, Object> dbms = new HashMap<>();
        dbms.put("cat1", 34);
        dbms.put("cat2", 36);
        dbms.put("cat3", 35);

        response.put("AIML", aiml);
        response.put("OS", os);
        response.put("DBMS", dbms);

        return response;
    }

    @GetMapping("/catstatus")
    public String getCatStatus() {

        String cat1Status = "Completed";
        String cat2Status = "Upcoming";
        String cat3Status = "Upcoming";

        return "CAT1 Status : " + cat1Status +
                ", CAT2 Status : " + cat2Status +
                ", CAT3 Status : " + cat3Status;
    }


    // SEMESTER RESULT API (GRADES + CGPA)
    @GetMapping("/semesterresult")
    public Map<String, Object> getSemesterResult() {

        Map<String, Object> result = new HashMap<>();

        result.put("OS", "O");
        result.put("AIML", "A+");
        result.put("DBMS", "A");
        result.put("CGPA", 9.0);

        return result;
    }


    // GRADE → GRADE POINT CONVERSION
    public int getGradePoint(String grade) {

        switch (grade) {
            case "O":
                return 10;
            case "A+":
                return 9;
            case "A":
                return 8;
            case "B+":
                return 7;
            case "B":
                return 6;
            default:
                return 0;
        }

    }

    // EXAM SEATING API
    @GetMapping("/examseat")
    public Map<String, Object> getExamSeat() {

        Map<String, Object> seat = new HashMap<>();

        seat.put("hall", "Hall A");
        seat.put("seatNumber", 24);

        return seat;
    }

    @PostMapping("/uploadOD")
    public String uploadOD(@RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return "No file uploaded";
        }

        String fileName = file.getOriginalFilename();

        return "Certificate uploaded successfully: " + fileName +
                ". OD request submitted.";
    }
    @GetMapping("/notifications")
    public Map<String, Object> getNotifications(){

        Map<String, Object> response = new HashMap<>();

        List<String> notifications = new ArrayList<>();

        notifications.add("OS class for Period 2 moved to Lab 3");
        notifications.add("DBMS class for Period 4 moved to Room 204");
        notifications.add("AIML class for Period 1 moved to Seminar Hall");

        response.put("notifications", notifications);

        return response;
    }
    @GetMapping("/assignment-marks")
    public Map<String, Object> getAssignmentMarks(@RequestParam String dept){

        Map<String, Object> response = new HashMap<>();

        if(dept.equalsIgnoreCase("CSE")){

            response.put("AIML", getAssignments());
            response.put("OperatingSystems", getAssignments());
            response.put("DBMS", getAssignments());
            response.put("ComputerNetworks", getAssignments());
            response.put("SoftwareEngineering", getAssignments());
            response.put("DataScience", getAssignments());
        }

        else if(dept.equalsIgnoreCase("ECE")){

            response.put("SignalsAndSystems", getAssignments());
            response.put("DigitalElectronics", getAssignments());
            response.put("AnalogCommunication", getAssignments());
            response.put("Microprocessors", getAssignments());
            response.put("VLSI", getAssignments());
            response.put("EmbeddedSystems", getAssignments());
        }

        else if(dept.equalsIgnoreCase("MECH")){

            response.put("Thermodynamics", getAssignments());
            response.put("EngineeringMechanics", getAssignments());
            response.put("FluidMechanics", getAssignments());
            response.put("MachineDesign", getAssignments());
            response.put("ManufacturingTechnology", getAssignments());
            response.put("HeatTransfer", getAssignments());
        }

        else if(dept.equalsIgnoreCase("CSBS")){

            response.put("CloudComputing", getAssignments());
            response.put("CyberSecurity", getAssignments());
            response.put("WebTechnologies", getAssignments());
            response.put("ArtificialIntelligence", getAssignments());
            response.put("BigData", getAssignments());
            response.put("DataMining", getAssignments());
        }

        return response;
    }
    public Map<String,Integer> getAssignments(){

        Map<String,Integer> assignments = new HashMap<>();

        assignments.put("Assignment1",18);
        assignments.put("Assignment2",19);
        assignments.put("Assignment3",20);
        assignments.put("Assignment4",17);
        assignments.put("Assignment5",18);

        return assignments;
    }
    @PostMapping("/certificate-request")
    public Map<String, String> requestCertificate(@RequestBody Map<String, String> data){

        String type = data.get("type");

        Map<String, String> response = new HashMap<>();

        response.put("message", type + " request submitted successfully");
        response.put("status", "Pending");

        return response;
    }
    @GetMapping("/certificate-status")
    public Map<String, Object> getCertificateStatus(){

        Map<String, Object> status = new HashMap<>();

        status.put("certificateType", "Bonafide");
        status.put("status", "Waiting for Principal Signature");
        status.put("message", "Your request is under processing");

        return status;
    }
    @GetMapping("/dashboard")
    public Map<String, Object> getStudentDashboard(@RequestParam String dept){

        Map<String, Object> dashboard = new HashMap<>();

        // Attendance
        dashboard.put("attendancePercentage", 85);

        // Notifications
        List<String> notifications = new ArrayList<>();
        notifications.add("OS class for Period 2 moved to Lab 3");
        notifications.add("Assignment 3 submission deadline tomorrow");
        dashboard.put("notifications", notifications);

        // Timetable (call existing method)
        dashboard.put("timetable", getTimetable(dept, 4));

        // Assignment marks
        dashboard.put("assignmentMarks", getAssignmentMarks(dept));

        return dashboard;
    }
    }