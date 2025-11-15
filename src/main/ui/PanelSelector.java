package ui;

import model.UniversitySessions;
import model.AcademicSession;
import model.Course;
import model.Assesment;

// Represents an inferface for CourseTrackerGui to implement and contains methods relating to switching cards
// for different application layers within CourseTrackerGui
public interface PanelSelector {
    
    // MODIFIES: this
    // EFFECTS: switches shown card to UniSessionsPanel
    void selectUniSessionsPanel();

    // MODIFIES: this
    // EFFECTS: switches shown card to AcademicSessionPanel, passes in menuSession
    // as a paramenter so it can be set for the CoursePanel
    void selectAcademicSessionPanel(AcademicSession s);

    // MODIFIES: this
    // EFFECTS: switches shown card to CoursePanel, passes in menuSession and menuCourse
    // as paramenters so they can be set for the CoursePanel
    void selectCoursePanel(AcademicSession s, Course c);

    // MODIFIES: this
    // EFFECTS: switches shown card to AssesmentPanel, passes in menuSession,
    // menuCourse, and menuAssesment as paramenters so they can be set for the AssesmentPanel
    void selectAssesmentPanel(AcademicSession s, Course c, Assesment a);

}
