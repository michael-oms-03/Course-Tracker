package ui;

import model.AcademicSession;
import model.Course;
import model.UniversitySessions;
import model.Assesment;

// Represents the card for Course which is the third layer (currentLayer == 2) card for 
// the Course Tracker Application, allows users to navigate all of their Assesments in menuCourse, and edit menuCourse
public class CoursePanel extends CourseTrackerPanel {
    private final PanelSelector panelSelector;

    // EFFECTS: Constructs the Course card and sets currentLayer to 2 and currentWords to Assesment
    public CoursePanel(PanelSelector panelSelector, UniversitySessions uniSessions) {
        super(2, "Assesment");
        this.panelSelector = panelSelector;
        this.uniSessions = uniSessions;
    }

    @Override
    public void uniqueSelectElement() {
        panelSelector.selectAssesmentPanel(menuSession, menuCourse, menuAssesment);
    }

    @Override
    public void uniqueGoBack() {
        panelSelector.selectAcademicSessionPanel(menuSession);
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
        // required 
    }

    @Override
    public void completeAndSetGrade() {
        // required
    }

}
