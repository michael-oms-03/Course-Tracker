package ui;

import model.AcademicSession;
import model.Assesment;
import model.Course;
import model.UniversitySessions;

import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

// Represents the card for Assesment which is the fourth layer (currentLayer == 3) card for 
// the Course Tracker Application, allows users to navigate all of their studyTechniques in menuAssesment,
// and edit menuAssesment
public class AssesmentPanel extends CourseTrackerPanel {
    private final PanelSelector panelSelector;
    private JButton completeAssesmentButton;
    private JButton completeConfirm;

    // EFFECTS: Constructs the Assesment card and sets currentLayer to 3 and
    // currentWords to Study Technique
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
    public void initButtons() {
        super.initButtons();
        completeAssesmentButton = new JButton("Complete Assesment!");
        buttonBuilder(completeAssesmentButton, "completeAndSetGrade", 6, true, -25, 0);
    }

    @Override
    public void specializedEvents(ActionEvent e) {
        if (e.getActionCommand().equals("completeConfirm")) {
            completeAssesment();
        }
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
        int len = this.menuAssesment.getTitle().length();
        removeAndRepaintAll();
        labelYear = new JLabel("Set " + this.menuAssesment.getTitle() + "'s Grade(%):");
        fieldYear = new JTextField();
        autoSetBounds(null, fieldYear, labelYear, 2, 15, 8 + (len * 7), 0);
        completeConfirm = new JButton("Set " + this.menuAssesment.getTitle() + " to Complete!");
        buttonBuilder(completeConfirm, "completeConfirm", 0, false, -0, 0);
        completeConfirm.setBounds(290, 150, 120 + (len * 8), 40);
        cancelBtn.setBounds(420 + (len * 8), 150, 100, 40);
        add(cancelBtn);
        add(completeConfirm);
        add(labelYear);
        add(fieldYear);
        revalidateAndRepaint();
    }


    // MODIFIES: this
    // EFFECTS: Sets course status to complete and sets the final grade provided by
    // the user
    public void completeAssesment() {
        removeAndRepaintAll();
        try {
            int asYear = Integer.parseInt(fieldYear.getText());
            if (asYear >= 0 && asYear <= 100) {
                this.menuAssesment.setCompleted();
                this.menuAssesment.setGrade(asYear);
                labelConfirm = new JLabel(this.menuAssesment.getTitle() + "'s Status Has Been Set to Complete!");
            } else {
                labelConfirm = new JLabel("Please Input an Integer Between 0-100 for the Grade");
            }
        } catch (Exception e) {
            labelConfirm = new JLabel("ERROR: Please Input an INTEGER Between 0-100 for the Grade");
        }
        labelConfirm.setBounds(225, 50, 500, 30);
        add(labelConfirm);
        revalidateAndRepaint();
    }



    @Override
    public void removeAndRepaintAll() {
        super.removeAndRepaintAll();
        if (completeConfirm != null) {
            remove(completeConfirm);
            remove(cancelBtn);
            revalidateAndRepaint();
        }
    }
}
