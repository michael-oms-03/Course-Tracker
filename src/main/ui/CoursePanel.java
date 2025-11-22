package ui;

import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

import model.AcademicSession;
import model.Course;
import model.UniversitySessions;
import model.Assesment;

// Represents the card for Course which is the third layer (currentLayer == 2) card for 
// the Course Tracker Application, allows users to navigate all of their Assesments in menuCourse, and edit menuCourse
public class CoursePanel extends CourseTrackerPanel {
    private final PanelSelector panelSelector;
    private JButton completeCourseButton;
    private JButton completeConfirm;

    // EFFECTS: Constructs the Course card and sets currentLayer to 2 and
    // currentWords to Assesment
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
    public void initButtons() {
        super.initButtons();
        try {
        if (currentLayer == 2) {
            completeCourseButton = new JButton("Complete Course!");
            buttonBuilder(completeCourseButton, "completeAndSetGrade", 6, true, -25, 0);
        }
    } catch (Exception e) {
        // do nothing
    }
    }

    @Override
    public void specializedEvents(ActionEvent e) {
        if (e.getActionCommand().equals("completeConfirm")) {
            completeCourse();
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
        // required
    }

    @Override
    public void completeAndSetGrade() {
        // required
        int len = this.menuCourse.getCourseCode().length();
        removeAndRepaintAll();
        labelYear = new JLabel("Set " + this.menuCourse.getCourseCode() + "'s Final Grade(%):");
        fieldYear = new JTextField();
        autoSetBounds(null, fieldYear, labelYear, 2, 15, 45 + (len*7), 0);
        completeConfirm = new JButton("Set " + this.menuCourse.getCourseCode() + " to Complete!");
        buttonBuilder(completeConfirm, "completeConfirm", 0, false, -0, 0);
        completeConfirm.setBounds(290, 150, 120 + (len*8), 40);
        cancelBtn.setBounds(420 + (len*8), 150, 100, 40);
        add(cancelBtn);
        add(completeConfirm);
        add(labelYear);
        add(fieldYear);
        revalidateAndRepaint();

    }

    // MODIFIES: this
    // EFFECTS: Sets course status to complete and sets the final grade provided by
    // the user
    public void completeCourse() {
        removeAndRepaintAll();
        try {
            int asYear = Integer.parseInt(fieldYear.getText());
            if (asYear >= 0 && asYear <= 100) {
                this.menuCourse.setCompleted();
                this.menuCourse.setFinalGrade(asYear);
                labelConfirm = new JLabel(this.menuCourse.getCourseCode() + "'s Status Has Been Set to Complete!");
            } else {
                labelConfirm = new JLabel("Please Input an Integer Between 0-100 for the Final Grade");
            }
        } catch (Exception e) {
            labelConfirm = new JLabel("ERROR: Please Input an INTEGER Between 0-100 for the Final Grade");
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
