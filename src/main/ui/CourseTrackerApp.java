package ui;

import model.AcademicSession;
import model.Assesment;
import model.Course;
import model.UniversitySessions;
import persistence.JsonReaderCt;
import persistence.JsonWriterCt;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

// Created using the TellerApp as a template for the first few methods implemented regarding the constructor,
// runCourseTracker(), init(), displayUniSessionsMenu(), and handleCommand().

// Implemented methods saveUniversitySessions() and loadUniversitySessions() with the help of JsonSerializationDemo
// as a template

// Represents the Course Tracker app that takes in user input and is able to store Academic Sessions,
// Courses within those Academic sessions as well as simple statistics for Session averages and credits, 
// Assesments within courses that have an associated time, courseweight, and grade, as well as a list of Strings
// that represent study techniques for that assesment, This class represents the ui for this application.

// Note: Created using the TellerApp as a template for the first few methods implemented regarding the constructor,
// runCourseTracker(), init(), displayUniSessionsMenu(), and handleCommand().
public class CourseTrackerApp {
    private static final String JSON_STORE = "./data/courseTracker.json";
    private UniversitySessions uniSessions; // 1
    private AcademicSession selectedSession; // 0..1
    private Course selectedCourse; // 0..1
    private Assesment selectedAssesment; // 0..1
    private JsonReaderCt jsonReader; // 1
    private JsonWriterCt jsonWriter; // 1
    private Scanner input;
    private boolean active;
    private String currentMenu;

    // EFFECTS: runs the Course Tracker application
    public CourseTrackerApp() {
        runCourseTracker();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runCourseTracker() {
        this.active = true;
        this.currentMenu = "MainMenu";

        init();

        while (active) {
            menuHandler(this.currentMenu);
        }

        System.out.println("\nThanks for using the CourseTracker App!\n Have a nice day, Goodbye!");
    }

    // MODIFIES: this
    // EFFECTS: handles which menu to display depending on the currentMenu field
    private void menuHandler(String menuType) {
        String command = null;
        if (menuType.equals("MainMenu")) {
            displayUniSessionsMenu();
            command = input.next();
            handleCommand(command);
        } else if (menuType.equals("SessionMenu")) {
            displayAcademicSessionMenu();
            command = input.next();
            handleAcademicSessionCommand(command);
        } else if (menuType.equals("CourseMenu")) {
            displayCourseMenu();
            command = input.next();
            handleCourseCommand(command);
        } else if (menuType.equals("AssesmentMenu")) {
            displayAssesmentMenu();
            command = input.next();
            handleAssesmentCommand(command);
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes fields at default starting values
    private void init() {
        this.uniSessions = new UniversitySessions();
        this.jsonWriter = new JsonWriterCt(JSON_STORE);
        this.jsonReader = new JsonReaderCt(JSON_STORE);
        this.selectedSession = null;
        this.selectedCourse = null;
        this.selectedAssesment = null;
        this.input = new Scanner(System.in);
        this.input.useDelimiter("\r?\n|\r");
    }

    // START OF MENU AND HANDLE BLOCK -------------------

    // EFFECTS: displays main menu of options to user
    private void displayUniSessionsMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\t1 -> view all academic sessions");
        System.out.println("\t2 -> select an academic session");
        System.out.println("\t3 -> add an academic session");
        System.out.println("\t4 -> remove an academic session");
        System.out.println("\tl -> load last saved state of application");
        System.out.println("\ts -> save current state of application");
        System.out.println("\tq -> quit with option to save");
    }

    // MODIFIES: this
    // EFFECTS: processes user command for main menu
    private void handleCommand(String command) {
        try {
            if (command.equals("1")) {
                viewAllSessions();
            } else if (command.equals("2")) {
                selectSession();
            } else if (command.equals("3")) {
                addSession();
            } else if (command.equals("4")) {
                removeSession();
            } else if (command.equals("l")) {
                loadUniversitySessions();
            } else if (command.equals("s")) {
                saveUniversitySessions();
            } else if (command.equals("q")) {
                saveAndQuit();
            } else {
                System.out.println("Please select one of the displayed options");
            }
        } catch (InputMismatchException e) {
            System.out.println("You were returned to the menu as the value you inputted was not valid");
        }
    }

    // EFFECTS: displays Academic Session menu of options to user
    private void displayAcademicSessionMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\t1 -> view session Info"); // AcademicSession, Course, and Assesment 
        System.out.println("\t2 -> view session courses"); 
        System.out.println("\t3 -> view session due dates"); //UniqueIsh calendar graphic ordered by date
        System.out.println("\t4 -> edit session Info"); // AcademicSession, Course, and Assesment
        System.out.println("\t5 -> select a course");
        System.out.println("\t6 -> add a course");
        System.out.println("\t7 -> remove a course");
        System.out.println("\tb -> Go back");
        System.out.println("\tq -> quit with option to save");
    }

    // MODIFIES: this
    // EFFECTS: processes user command for Academic Session Menu
    private void handleAcademicSessionCommand(String command) {
        try {
            if (command.equals("1") || command.equals("2") || command.equals("3")) {
                handleViewSession(command);
            } else if (command.equals("4")) {
                editSessionInfo();
            } else if (command.equals("5")) {
                selectCourse();
            } else if (command.equals("6")) {
                addCourse();
            } else if (command.equals("7")) { 
                removeCourse();
            } else if (command.equals("b")) { 
                this.currentMenu = "MainMenu";
            } else if (command.equals("q")) { 
                saveAndQuit();
            } else {
                System.out.println("Please select one of the displayed options");
            }
        } catch (InputMismatchException e) {
            System.out.println("You were returned to the menu as the value you inputted was not valid");
        }
    }

    // EFFECTS: processes user command for Academic Session Menu in terms of view methods
    private void handleViewSession(String command) {
        if (command.equals("1")) {
            viewSessionInfo();
        } else if (command.equals("2")) {
            viewSessionCourses();
        } else if (command.equals("3")) {
            viewSessionDueDates();
        }
    }

    // EFFECTS: displays Course menu of options to user
    private void displayCourseMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\t1 -> view Course Info");
        System.out.println("\t2 -> view Course Assesments with due dates"); //calendar graphic ordered by date?
        System.out.println("\t3 -> view Course Assesments with grades"); // decide how to show grades maybe a graphic?
        System.out.println("\t4 -> edit Course Info");
        System.out.println("\t5 -> select an Assesment");
        System.out.println("\t6 -> add an Assesment");
        System.out.println("\t7 -> remove an Assesment");
        System.out.println("\t8 -> complete course and set final grade"); // course and assesment only 
        System.out.println("\tb -> Go back");
        System.out.println("\tq -> quit with option to save");
    }

    // MODIFIES: this
    // EFFECTS: processes user command for Course Menu
    private void handleCourseCommand(String command) {
        try {
            if (command.equals("1") || command.equals("2") || command.equals("3")) {
                handleViewCourse(command);
            } else if (command.equals("4")) {
                editCourseInfo();
            } else if (command.equals("5")) {
                selectAssesment();
            } else if (command.equals("6")) {
                addAssesment();
            } else if (command.equals("7")) {
                removeAssesment();
            } else if (command.equals("8")) {
                completeCourseAndSetFinalGrade();
            } else if (command.equals("b")) {
                this.currentMenu = "SessionMenu";
            } else if (command.equals("q")) {
                saveAndQuit();
            } else {
                System.out.println("Please select one of the displayed options");
            }
        } catch (InputMismatchException e) {
            System.out.println("You were returned to the menu as the value you inputted was not valid");
        }
    }

    // EFFECTS: processes user command for Course Menu in terms of view methods
    private void handleViewCourse(String command) {
        if (command.equals("1")) {
            viewCourseInfo();
        } else if (command.equals("2")) {
            viewCourseAssesmentsWithDates();
        } else if (command.equals("3")) {
            viewCourseAssesmentsWithGrades();
        }
    }

    // EFFECTS: displays Assesment menu of options to user
    private void displayAssesmentMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\t1 -> view Assesment Info");
        System.out.println("\t2 -> view list of study techniques");
        System.out.println("\t3 -> edit Assesment Info");
        System.out.println("\t4 -> add a study technique");
        System.out.println("\t5 -> remove a study technique");
        System.out.println("\t6 -> complete Assesment and set grade");
        System.out.println("\tb -> Go back");
        System.out.println("\tq -> quit with option to save");
    }

    // MODIFIES: this
    // EFFECTS: processes user command for Assesment Menu
    private void handleAssesmentCommand(String command) {
        try {
            if (command.equals("1")) {
                viewAssesmentInfo();
            } else if (command.equals("2")) {
                viewStudyTechniques();
            } else if (command.equals("3")) {
                editAssesmentInfo();
            } else if (command.equals("4")) {
                addStudyTechnique();
            } else if (command.equals("5")) {
                removeStudyTechnique();
            } else if (command.equals("6")) {
                completeAssesmentAndSetGrade();
            } else if (command.equals("b")) {
                this.currentMenu = "CourseMenu";
            } else if (command.equals("q")) {
                saveAndQuit();
            } else {
                System.out.println("Please select one of the displayed options");
            }
        } catch (InputMismatchException e) {
            System.out.println("You were returned to the menu as the value you inputted was not valid");
        }
    }

    // START OF VIEW BLOCK -----------------------

    // EFFECTS: Displays all Academic Session title's in uniSessions to the user
    private void viewAllSessions() {
        List<String> uniSessionNames = new ArrayList<String>();
        for (AcademicSession session : uniSessions.getAcademicSessionsList()) {
            uniSessionNames.add(session.getSession());
        }
        System.out.println("Here are all of your Academic Sessions: \n" + uniSessionNames);
    }

    // EFFECTS: Displays Academic Session info of selected Academic Session
    private void viewSessionInfo() {
        System.out.println("Session: " + this.selectedSession.getSession());
        System.out.println("Year: " + this.selectedSession.getYear());
        System.out.println("Term: " + this.selectedSession.getTerm());
        System.out.println("Credits: " + this.selectedSession.getSessionCredits());
        System.out.println("Average of completed Courses: " + this.selectedSession.getSessionAverage() + "%");
        System.out.println("to continue press enter");
        String command = input.next();
    }

    // EFFECTS: Displays Course info of selected Course
    private void viewCourseInfo() {
        System.out.println("Course Code: " + this.selectedCourse.getCourseCode());
        System.out.println("Credits: " + this.selectedCourse.getCredits());
        System.out.println("Final grade (0 is for incomplete): " + this.selectedCourse.getFinalGrade() + "%");
        System.out.println("Goal grade: " + this.selectedCourse.getGoalGrade() + "%");
        System.out.println("Course Completed?: " + this.selectedCourse.getCompleted());
        System.out.println("to continue press enter");
        String command = input.next();
    }

    // EFFECTS: Displays Assesment info of selected Assesment
    private void viewAssesmentInfo() {
        System.out.println("Assesment title: " + this.selectedAssesment.getTitle());
        System.out.println("Course weight: " + this.selectedAssesment.getCourseWeight() + "%");
        System.out.println("Grade (0 is for incomplete): " + this.selectedAssesment.getGrade() + "%");
        System.out.println("Assesment Completed?: " + this.selectedAssesment.getCompleted());
        System.out.println("Date and time of Assesment: " + this.selectedAssesment.getAssesmentTime());
        System.out.println("to continue press enter");
        String command = input.next();
    }

    // EFFECTS: Displays all Course codes in an Academic Session to the user
    private void viewSessionCourses() {
        List<String> courseCodes = new ArrayList<String>();
        for (Course course : this.selectedSession.getCourses()) {
            courseCodes.add(course.getCourseCode());
        }
        System.out.println("Here are all of your Courses in this session: \n" + courseCodes);
        System.out.println("to continue press enter");
        String command = input.next();
    }

    // EFFECTS: Displays all assesment title's and due dates in a course to the user
    private void viewCourseAssesmentsWithDates() {
        List<String> assesmentTitles = new ArrayList<String>();
        List<LocalDateTime> assesmentDates = new ArrayList<LocalDateTime>();
        for (Assesment assesment : this.selectedCourse.getCourseAssesments()) {
            assesmentTitles.add(assesment.getTitle());
            assesmentDates.add(assesment.getAssesmentTime());
        }
        System.out.println("Here are all of your Assessments in this Course with due dates:");
        System.out.println("Assesment Titles:" + assesmentTitles);
        System.out.println("\n Assesment Dates:" + assesmentDates);
        System.out.println("to continue press enter");
        String command = input.next();
    }

    // EFFECTS: Displays all assesment title's and grades in a course to the user
    private void viewCourseAssesmentsWithGrades() {
        List<String> assesmentTitles = new ArrayList<String>();
        List<Integer> assesmentGrades = new ArrayList<Integer>();
        for (Assesment assesment : this.selectedCourse.getCourseAssesments()) {
            assesmentTitles.add(assesment.getTitle());
            assesmentGrades.add(assesment.getGrade());
        }
        System.out.println("Here are all of your Assessments in this Course with grades:");
        System.out.println("Assesment Titles:" + assesmentTitles);
        System.out.println("\n Assesment Grades:" + assesmentGrades);
        System.out.println("to continue press enter");
        String command = input.next();
    }

    // EFFECTS: Displays all study techniques used for an Assesment to the user
    private void viewStudyTechniques() {
        System.out.println("Here are all of your study techniques used for this Assesment: \n");
        int counter = 0;
        for (String studytechnique : this.selectedAssesment.getStudyTechniquesList()) {
            counter++;
            System.out.println(counter + ": " + studytechnique);
        }
        System.out.println("\nto continue press enter");
        String command = input.next();
    }

    // EFFECTS: Displays all due dates for an Academic Session
    private void viewSessionDueDates() {
        System.out.println("Here are the due dates in this session: \n" + this.selectedSession.getSessionDueDates());
        System.out.println("to continue press enter");
        String command = input.next();
    }

    // START OF SELECT BLOCK ----------------

    // MODIFIES: this
    // EFFECTS: selects an Academic Session from uniSessions
    private void selectSession() {
        viewAllSessions();
        System.out.println("Select Session by inputing the number for where it appears on the list (first=1):");
        int index = input.nextInt();
        if (index <= this.uniSessions.getAcademicSessionsList().size() && index >= 1) {
            this.selectedSession = this.uniSessions.getAcademicSessionsList().get(index - 1);
            System.out.println("You selected: " + this.selectedSession.getSession());
            this.currentMenu = "SessionMenu";
        } else {
            System.out.println("Please select a valid Session in the list");
        }
    }

    // MODIFIES: this
    // EFFECTS: selects a Course from selectedSession
    private void selectCourse() {
        viewSessionCourses();
        System.out.println("Select Course by inputing the number for where it appears on the list (first=1):");
        int index = input.nextInt();
        if (index <= this.selectedSession.getCourses().size() && index >= 1) {
            this.selectedCourse = this.selectedSession.getCourses().get(index - 1);
            System.out.println("You selected: " + this.selectedCourse.getCourseCode());
            this.currentMenu = "CourseMenu";
        } else {
            System.out.println("Please select a valid Course in the list");
        }
    }

    // MODIFIES: this
    // EFFECTS: selects an Assesment from selectedCourse
    private void selectAssesment() {
        viewCourseAssesmentsWithGrades();
        System.out.println("Select Assesment by inputing the number for where it appears on the list (first=1):");
        int index = input.nextInt();
        if (index <= this.selectedCourse.getCourseAssesments().size() && index >= 1) {
            this.selectedAssesment = this.selectedCourse.getCourseAssesments().get(index - 1);
            System.out.println("You selected: " + this.selectedAssesment.getTitle());
            this.currentMenu = "AssesmentMenu";
        } else {
            System.out.println("Please select a valid Assesment in the list");
        }
    }

    // START OF ADD BLOCK -------------------

    // MODIFIES: this
    // EFFECTS: adds an Academic Session to uniSessions
    private void addSession() {
        System.out.println("\nSession title:");
        String title = input.next();
        System.out.println("\nYear at start of Session:");
        int year = input.nextInt();
        System.out.println("Term of Session (1 or 2):");
        int term = input.nextInt();
        boolean updated = this.uniSessions.addAcademicSession(title, year, term);
        if (updated) {
            System.out.println("New Session Successfully added");
        } else {
            System.out.println("Session is either already present in the list or input fields are incorrect");
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a Course to selectedSession
    private void addCourse() {
        System.out.println("\nCourse Code:");
        String courseCode = input.next();
        System.out.println("\nCourse Credits:");
        int credits = input.nextInt();
        System.out.println("Goal Percentage Grade for Course (0-100):");
        int goalGrade = input.nextInt();
        boolean updated = this.selectedSession.addCourse(courseCode, credits, goalGrade);
        if (updated) {
            System.out.println("New Course Successfully added to this Academic Session");
        } else {
            System.out.println("Course is either already present in the list or input fields are incorrect");
        }
    }

    // MODIFIES: this
    // EFFECTS: adds an Assesment to selectedCourse
    private void addAssesment() {
        System.out.println("\nAssesment Title:");
        String assesmentTitle = input.next();
        System.out.println("\nAssesment weight in Course (0-100)%:");
        int courseWeight = input.nextInt();
        System.out.println("\nAssesment date and time of form (yyyy-MM-dd HH:mm:ss):");
        String assesmentDateString = input.next();
        boolean updated = this.selectedCourse.addNewAssesment(assesmentTitle, courseWeight, assesmentDateString);
        if (updated) {
            System.out.println("New Assesment Successfully added to this Course");
        } else {
            System.out.println("Assesment is either already present in the list or input fields are incorrect");
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a study technique to selectedAssesment
    private void addStudyTechnique() {
        System.out.println("\nType in new Study Technique:");
        String newStudyTechnique = input.next();
        boolean updated = this.selectedAssesment.addStudyTechnique(newStudyTechnique);
        if (updated) {
            System.out.println("New study technique Successfully added to this Assesment");
        } else {
            System.out.println("Study technique is either already present in the list or input fields are incorrect");
        }
    }

    // START OF EDIT BLOCK -------------------

    // MODIFIES : this
    // EFFECTS: allows user to edit the selected Academic Session's details
    private void editSessionInfo() {
        ArrayList<String> sessionList = new ArrayList<>();
        for (AcademicSession academicSession : this.uniSessions.getAcademicSessionsList()) {
            sessionList.add(academicSession.getSession());
        }
        System.out.println("\nNew session title:");
        String newTitle = input.next();
        if (newTitle.equals(this.selectedSession.getSession())) {
            System.out.println("Same title as before");
        } else if (!sessionList.contains(newTitle)) {
            this.selectedSession.setNewSession(newTitle);
        } else {
            System.out.println("There is already a session with that title!");
            System.out.println("Title not updated!");
        }
        System.out.println("\nNew year at start of Session:");
        int newYear = input.nextInt();
        this.selectedSession.setNewYear(newYear);
        System.out.println("New Term of Session (1 or 2):");
        int newTerm = input.nextInt();
        this.selectedSession.setNewTerm(newTerm);
        System.out.println("Session Info Successfully Updated!");
        System.out.println("New Session Info: ");
        viewSessionInfo();
    }

    // MODIFIES : this
    // EFFECTS: allows user to edit the selected course's details
    private void editCourseInfo() {
        ArrayList<String> courseList = new ArrayList<>();
        for (Course course : this.selectedSession.getCourses()) {
            courseList.add(course.getCourseCode());
        }
        System.out.println("\nNew Course Code:");
        String newCourseCode = input.next();
        if (newCourseCode.equals(this.selectedCourse.getCourseCode())) {
            System.out.println("Same course code as before");
        } else if (!courseList.contains(newCourseCode)) {
            this.selectedCourse.setNewCourseCode(newCourseCode);
        } else {
            System.out.println("There is already a course with that course code! \n Course code not updated!");
        }
        System.out.println("\nNew Credits:");
        int newCredits = input.nextInt();
        this.selectedCourse.setNewCredits(newCredits);
        this.selectedSession.updateSessionCredits();
        System.out.println("New goal grade:");
        int newGoalGrade = input.nextInt();
        this.selectedCourse.setNewGoalGrade(newGoalGrade);
        System.out.println("Course Info Successfully Updated!");
        System.out.println("New Course Info: ");
        viewCourseInfo();
    }

    // MODIFIES : this
    // EFFECTS: allows user to edit the selected Assesment's details
    private void editAssesmentInfo() {
        ArrayList<String> assesmentList = new ArrayList<>();
        for (Assesment assesment : this.selectedCourse.getCourseAssesments()) {
            assesmentList.add(assesment.getTitle());
        }
        System.out.println("\nNew assesment title:");
        String newTitle = input.next();
        if (newTitle.equals(this.selectedAssesment.getTitle())) {
            System.out.println("Same title as before");
        } else if (!assesmentList.contains(newTitle)) {
            this.selectedAssesment.setNewTitle(newTitle);
        } else {
            System.out.println("There is already an Assesment with that title!");
            System.out.println("Assesment title not updated!");
        }
        System.out.println("\nNew course weight (0-100):");
        int newCourseWeight = input.nextInt();
        this.selectedAssesment.setNewCourseWeight(newCourseWeight);
        System.out.println("New Assesment date and time (yyyy-MM-dd HH:mm:ss):");
        String newAssesmentDate = input.next();
        this.selectedAssesment.setNewAssesmentTime(newAssesmentDate);
        System.out.println("Assesment Info Successfully Updated!");
        System.out.println("New Assesment Info: ");
        viewAssesmentInfo();
    }

    // MODIFIES : this
    // EFFECTS: allows user to set a final grade for the selected Course and sets
    // this course to completed
    private void completeCourseAndSetFinalGrade() {
        int finalGrade = -1;
        while (finalGrade < 0) {
            System.out.println("\nFinal Course Grade (0-100):");
            finalGrade = input.nextInt();
            if (finalGrade > 100) {
                System.out.println("Please input a number between 0 and 100");
                finalGrade = -1;
            } else {
                this.selectedCourse.setFinalGrade(finalGrade, true);
                System.out.println("Final Course grade set to " + this.selectedCourse.getFinalGrade());
            }
        }
        this.selectedCourse.setCompleted();
        System.out.println("Course set to completed");
        this.selectedSession.updateSessionAverage();
        System.out.println("New Course Info: ");
        viewCourseInfo();
    }

    // MODIFIES : this
    // EFFECTS: allows user to set a grade for the selected Assesment and sets this
    // Assesment to completed
    private void completeAssesmentAndSetGrade() {
        int grade = -1;
        while (grade < 0) {
            System.out.println("\nAssesment Grade (0-100):");
            grade = input.nextInt();
            if (grade > 100) {
                System.out.println("Please input a number between 0 and 100");
                grade = -1;
            } else {
                this.selectedAssesment.setGrade(grade, true);
                System.out.println("Assesment grade set to " + this.selectedAssesment.getGrade());
            }
        }
        this.selectedAssesment.setCompleted();
        System.out.println("Assesment set to completed");
        System.out.println("New Assesment Info: ");
        viewAssesmentInfo();
    }

    // START OF REMOVE BLOCK ---------------------

    // MODIFIES: this
    // EFFECTS: removes an Academic Session from the list of Academic Sessions
    private void removeSession() {
        viewAllSessions();
        System.out.println("Select to remove by inputing the number for where it appears on the list (first=1):");
        int index = input.nextInt();
        AcademicSession removedSession;
        String confirmation;
        if (index <= this.uniSessions.getAcademicSessionsList().size() && index >= 1) {
            removedSession = this.uniSessions.getAcademicSessionsList().get(index - 1);
            System.out.println("You selected: " + removedSession.getSession());
            System.out.println("Are you sure you would like to remove " + removedSession.getSession() + "?");
            System.out.println("type yes to confirm or anything else to cancel");
            confirmation = input.next();
            if (confirmation.equals("yes")) {
                this.uniSessions.getAcademicSessionsList().remove(index - 1);
                System.out.println("Session Successfully removed!");
            } else {
                System.out.println("Cancelled! Session was not removed");
            }
        } else {
            System.out.println("Please select a valid session next time");
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a Course from the list of Courses for the current selected
    // Academic Session
    private void removeCourse() {
        viewSessionCourses();
        System.out.println("Select to remove by inputing the number for where it appears on the list (first=1):");
        int index = input.nextInt();
        Course removedCourse;
        String confirmation;
        if (index <= this.selectedSession.getCourses().size() && index >= 1) {
            removedCourse = this.selectedSession.getCourses().get(index - 1);
            System.out.println("You selected: " + removedCourse.getCourseCode());
            System.out.println("Are you sure you would like to remove " + removedCourse.getCourseCode() + "?");
            System.out.println("type yes to confirm or anything else to cancel");
            confirmation = input.next();
            if (confirmation.equals("yes")) {
                this.selectedSession.getCourses().remove(index - 1);
                System.out.println("Course Successfully removed!");
                this.selectedSession.updateSessionAverage();
                this.selectedSession.updateSessionCredits();
                this.selectedSession.updateSessionDueDates();
            } else {
                System.out.println("Cancelled! Course was not removed");
            }
        } else {
            System.out.println("Please select a valid course next time");
        }
    }

    // MODIFIES: this
    // EFFECTS: removes an Assesment from the list of Assesments for the current
    // selected Course
    private void removeAssesment() {
        viewCourseAssesmentsWithGrades();
        System.out.println("Select to remove by inputing the number for where it appears on the list (first=1):");
        int index = input.nextInt();
        Assesment removedAssesment;
        String confirmation;
        if (index <= this.selectedCourse.getCourseAssesments().size() && index >= 1) {
            removedAssesment = this.selectedCourse.getCourseAssesments().get(index - 1);
            System.out.println("You selected: " + removedAssesment.getTitle());
            System.out.println("Are you sure you would like to remove " + removedAssesment.getTitle() + "?");
            System.out.println("type yes to confirm or anything else to cancel");
            confirmation = input.next();
            if (confirmation.equals("yes")) {
                this.selectedCourse.getCourseAssesments().remove(index - 1);
                System.out.println("Assesment Successfully removed!");
            } else {
                System.out.println("Cancelled! Assesment was not removed");
            }
        } else {
            System.out.println("Please select a valid Assesment next time");
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a study technique from the list of study techniques for the
    // current selected Assesment
    private void removeStudyTechnique() {
        viewStudyTechniques();
        System.out.println("Select to remove by inputing the number for where it appears on the list (first=1):");
        int index = input.nextInt();
        String removedStudyTechnique;
        String confirmation;
        if (index <= this.selectedAssesment.getStudyTechniquesList().size() && index >= 1) {
            removedStudyTechnique = this.selectedAssesment.getStudyTechniquesList().get(index - 1);
            System.out.println("You selected: " + removedStudyTechnique);
            System.out.println("Are you sure you would like to remove " + removedStudyTechnique + "?");
            System.out.println("type yes to confirm or anything else to cancel");
            confirmation = input.next();
            if (confirmation.equals("yes")) {
                this.selectedAssesment.getStudyTechniquesList().remove(index - 1);
                System.out.println("Study Technique Successfully removed!");
            } else {
                System.out.println("Cancelled! Study Technique was not removed");
            }
        } else {
            System.out.println("Please select a valid Study Technique next time");
        }
    }

    // START OF PERSISTENCE BLOCK -------------------

    // MODIFIES: JSON_STORE
    // EFFECTS: saves uniSessions to file
    private void saveUniversitySessions() {
        try {
            jsonWriter.open();
            jsonWriter.write(uniSessions);
            jsonWriter.close();
            System.out.println("Saved current program state to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads uniSessions from JSON_STORE
    private void loadUniversitySessions() {
        try {
            uniSessions = this.jsonReader.read();
            System.out.println("Loaded last saved program state from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this and JSON_STORE
    // EFFECTS: asks user if they would like to save uniSessions to JSON_STORE and
    // then ends the program and saves
    // the state of the program to JSON_STORE or just ends the program
    private void saveAndQuit() {
        System.out.println("Would you like to save the state of your program before quiting the application (y/n)");
        String save = input.next();
        if (save.equals("y")) {
            saveUniversitySessions();
            this.active = false;
        } else if (save.equals("n")) {
            this.active = false;
        } else {
            System.out.println("Please type y for save and quit or n for quit without saving");
            System.out.println("Press enter to continue");
            String cont = input.next();
        }
    }
}
