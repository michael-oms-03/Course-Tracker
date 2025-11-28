package ui;

import model.AcademicSession;
import model.Course;
import model.Assesment;

// Represents an inferface for CourseTrackerGui to implement and contains methods relating to switching cards
// for different application layers within CourseTrackerGui
public interface PanelSelector {
    
    // MODIFIES: this
    // EFFECTS: switches shown card to UniSessionsPanel and updates currentLayer to 0
    void selectUniSessionsPanel();

    // MODIFIES: this
    // EFFECTS: switches shown card to AcademicSessionPanel, passes in menuSession
    // as a paramenter so it can be set for the CoursePanel, also updates currentLayer to 1
    void selectAcademicSessionPanel(AcademicSession s);

    // MODIFIES: this
    // EFFECTS: switches shown card to CoursePanel, passes in menuSession and menuCourse
    // as paramenters so they can be set for the CoursePanel, also updates currentLayer to 2
    void selectCoursePanel(AcademicSession s, Course c);

    // MODIFIES: this
    // EFFECTS: switches shown card to AssesmentPanel, passes in menuSession,
    // menuCourse, and menuAssesment as paramenters so they can be set for the AssesmentPanel, 
    // also updates currentLayer to 3
    void selectAssesmentPanel(AcademicSession s, Course c, Assesment a);

}
