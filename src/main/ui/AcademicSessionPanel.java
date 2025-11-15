package ui;

import javax.swing.JButton;

import model.AcademicSession;
import model.UniversitySessions;
import model.Course;

// Represents the card for AcademicSession which is the second layer (currentLayer == 1) card for 
// the Course Tracker Application, allows users to navigate all of their Courses in menuSession, and edit menuSession
public class AcademicSessionPanel extends CourseTrackerPanel {
    private final PanelSelector panelSelector;

    // EFFECTS: Constructs the AcademicSession card and sets currentLayer to 1 and currentWords to Course
    public AcademicSessionPanel(PanelSelector panelSelector, UniversitySessions uniSessions) {
        super(1, "Course");
        this.panelSelector = panelSelector;
        this.uniSessions = uniSessions;
    }

    @Override
    public void uniqueSelectElement() {
        panelSelector.selectCoursePanel(menuSession, menuCourse);
    }

    @Override
    public void uniqueGoBack() {
        panelSelector.selectUniSessionsPanel();
    }

    @Override
    public void initButtons() {
        super.initButtons();
        addElementBtn = new JButton("Add " + currentWords);
        buttonBuilder(addElementBtn, "AddElement", 5, true, menuBtnShift);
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
        // not required for this layer
    }

}
