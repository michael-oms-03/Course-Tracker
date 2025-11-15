package ui;

import model.AcademicSession;
import model.Assesment;
import model.Course;
import model.UniversitySessions;

// Represents the card for Assesment which is the fourth layer (currentLayer == 3) card for 
// the Course Tracker Application, allows users to navigate all of their studyTechniques in menuAssesment,
// and edit menuAssesment
public class AssesmentPanel extends CourseTrackerPanel {
    private final PanelSelector panelSelector;

    // EFFECTS: Constructs the Assesment card and sets currentLayer to 3 and currentWords to Study Technique
    public AssesmentPanel(PanelSelector panelSelector, UniversitySessions uniSessions) {
        super(3, "Study Technique");
        this.panelSelector = panelSelector;
        this.uniSessions = uniSessions;
    }

    @Override
    public void uniqueSelectElement() {
        panelSelector.selectAssesmentPanel(menuSession, menuCourse, menuAssesment);
    }

    @Override
    public void uniqueGoBack() {
        panelSelector.selectCoursePanel(menuSession, menuCourse);
    }

    @Override
    public void viewInfo() {
        // required 
    }

    @Override
    public void editInfo() {
        // required 
    }

    @Override
    public void calendar() {
        // not required for this layer
    }

    @Override
    public void completeAndSetGrade() {
        // required
    }
}
