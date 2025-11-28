package ui;

import java.awt.event.ActionEvent;

import model.UniversitySessions;



// Represents the card for UniversitySessions which is the first (currentLayer == 0) card for 
// the Course Tracker Application, allows users to navigate all of their Academic Sessions in uniSessions
public class UniSessionsPanel extends CourseTrackerPanel {
    private final PanelSelector panelSelector;

    // EFFECTS: Constructs the UniversitySessions card and sets currentLayer to 0 and currentWords to Academic Session
    public UniSessionsPanel(PanelSelector panelSelector, UniversitySessions uniSessions) {
        super(0, "Academic Session");
        this.panelSelector = panelSelector;
        this.uniSessions = uniSessions;
    }

    @Override
    public void uniqueSelectElement() {
        panelSelector.selectAcademicSessionPanel(menuSession);
    }

    @Override
    public void specializedEvents(ActionEvent e) {
        // not required for this layer
        
    }


    @Override
    public void uniqueGoBack() {
        // not required for this layer
    }

    @Override
    public void viewInfo() {
        // not required for this layer
    }

    @Override
    public void editInfo() {
        // not required for this layer
    }

    @Override
    public void calendar() {
        // not required for this layer
    }

    @Override
    public void completeAndSetGrade() {
        // not required for this layer
    }
}
