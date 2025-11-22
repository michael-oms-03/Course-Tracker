package ui;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;

import model.AcademicSession;
import model.UniversitySessions;
import model.Course;

// Represents the card for AcademicSession which is the second layer (currentLayer == 1) card for 
// the Course Tracker Application, allows users to navigate all of their Courses in menuSession, and edit menuSession
public class AcademicSessionPanel extends CourseTrackerPanel {
    private final PanelSelector panelSelector;
    private JButton editButton;
    private JButton confirmEditBtn;

    // EFFECTS: Constructs the AcademicSession card and sets currentLayer to 1 and
    // currentWords to Course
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
        editButton = new JButton("Edit Session Info");
        buttonBuilder(editButton, "editInfo", 6, true, -25, 0);
    }

    @Override
    public void specializedEvents(ActionEvent e) {
        if (e.getActionCommand().equals("editInfoConfirm")) {
            editConfirm();
        }

    }

    @Override
    public void viewInfo() {

    }

    @Override
    public void editInfo() {
        int titleLen = this.menuSession.getSession().length();
        String space = "";
        int diffSpace = (4 - titleLen) + 1;
        if (titleLen > 4) {
            space = spaceStringLoop(titleLen + 1);
            diffSpace = 0;
        }
        String titleSpace = spaceStringLoop(diffSpace);
        String titlePrompt = "Current Title: " + this.menuSession.getSession() + "," + titleSpace + "   New Title:";
        String yearPrompt = "Current Year: " + this.menuSession.getYear() + "," + space + " New Year:";
        String termPrompt = "Current Term: " + this.menuSession.getTerm() + "," + space + "     New Term:";
        addElementCT(titlePrompt, yearPrompt, termPrompt, 100 + (titleLen * 5), 0);
        remove(enterBtn);
        confirmEditBtn = new JButton("Edit Inputted Info");
        buttonBuilder(confirmEditBtn, "editInfoConfirm", 0, false, 0, 0);
        confirmEditBtn.setBounds(300, 190, 150, 40);
        add(confirmEditBtn);
        revalidateAndRepaint();
    }

    // EFFECTS: creates a string with numSpaces using a loop 
    public String spaceStringLoop(int numSpaces) {
        String spacer = "";
        for (int i = 0; i < numSpaces; i++) {
            spacer = spacer + " ";
        }
        return spacer;
    }

    @Override
    public void removeAndRepaintAll() {
        super.removeAndRepaintAll();
        if (confirmEditBtn != null) {
            remove(confirmEditBtn);
        }
        revalidateAndRepaint();
    }

    // MODIFIES: this
    // EFFECTS: confirms edits and updates inputted values for menuSession
    public void editConfirm() {
        removeAndRepaintAll();
        int asYear = -99;
        int asTerm = -99;
        try {
            String asTitle = fieldTitle.getText();
            if (!fieldYear.getText().equals("")) {
                asYear = Integer.parseInt(fieldYear.getText());
            }
            if (!fieldTerm.getText().equals("")) {
                asTerm = Integer.parseInt(fieldTerm.getText());
            }
            boolean isChanged = checkAndUpdate(asTitle, asYear, asTerm);
            if (isChanged) {
                labelConfirm = new JLabel("Academic Session Successfully Updated!");
            } else {
                labelConfirm = new JLabel("Nothing Updated, Either Nothing was Inputed or Values were the same!");
            }
        } catch (Exception e) {
            labelConfirm = new JLabel("Please only Input Integers for Year and Term Fields");
        }
        labelConfirm.setBounds(225, 50, 500, 30);
        add(labelConfirm);
        revalidateAndRepaint();
    }


    // MODIFES: this
    // EFFECTS: checks to see if the fields have been inputed or changed and then updates menuSession if they have
    public boolean checkAndUpdate(String title, int year, int term) {
        boolean isChanged = false;
        if ((!title.equals(this.menuSession.getSession())) && (!title.equals(""))) {
            this.menuSession.setNewSession(title);
            isChanged = true;
        }
        if ((this.menuSession.getYear() != year) && (year != -99)) {
            this.menuSession.setNewYear(year);
            isChanged = true;
        }
        if ((this.menuSession.getTerm() != term) && (term != -99)) {
            this.menuSession.setNewTerm(term);
            isChanged = true;
        }
        return isChanged;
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
