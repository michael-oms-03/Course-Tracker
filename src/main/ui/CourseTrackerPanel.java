package ui;

import model.AcademicSession;
import model.Assesment;
import model.Course;
import model.EventLog;
import model.Event;
import model.UniversitySessions;
import persistence.JsonReaderCt;
import persistence.JsonWriterCt;

import javax.swing.*;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

// note: used https://stackoverflow.com/questions/6578205/swing-jlabel-text-change-on-the-running-application to 
// figure out and test simple swing functions, then used https://www.tutorialspoint.com/swing/swing_cardlayout.htm
// to figure out how to use cards

// Represents a default panel for the Course Tracker Application which can be extended for card specific functions.
// Handles base buttons and functions available to all layer cards
public abstract class CourseTrackerPanel extends JPanel implements ActionListener {
    protected static final String JSON_STORE = "./data/courseTracker.json";
    protected ImageIcon logoCT = new ImageIcon("src/main/images/CTLOGO.png");
    protected JLabel logoLabel;
    protected JsonReaderCt jsonReader; // 1
    protected JsonWriterCt jsonWriter; // 1
    protected String currentWords;
    protected int currentLayer;
    protected List<JButton> sessionButtons;
    protected JButton enterBtn;
    protected JButton cancelBtn;
    protected JButton selectButton;
    protected JButton removeButton;
    protected JButton saveAndQuitButton;
    protected JButton quitWithoutSaveButton;
    protected JButton loadButton;
    protected JButton viewAndSelectBtn;
    protected JButton addElementBtn;
    protected JButton saveButton;
    protected JButton quitButton;
    protected JButton backButton;
    protected JTextField fieldTitle;
    protected JTextField fieldYear;
    protected JTextField fieldTerm;
    protected JLabel labelTitle;
    protected JLabel labelYear;
    protected JLabel labelTerm;
    protected JLabel labelConfirm;
    protected UniversitySessions uniSessions; // 1
    protected int selectedSessionIndex;
    protected AcademicSession selectedSession; // 0..2
    protected Course selectedCourse; // 0..2
    protected int selectedCourseIndex;
    protected Assesment selectedAssesment; // 0..2
    protected int selectedAssesmentIndex;
    protected String selectedStudyTechnique;
    protected int selectedStudyTechniqueIndex;
    protected AcademicSession menuSession; // 0..2
    protected Course menuCourse; // 0..2
    protected Assesment menuAssesment; // 0..2
    protected EventLog eventLog; // 1

    // EFFECTS: constructs panel taking in currentLayer and currentWords to format
    // panel elements based on layer
    public CourseTrackerPanel(int currentLayer, String currentWords) {
        this.currentLayer = currentLayer;
        this.currentWords = currentWords;
        this.jsonReader = new JsonReaderCt(JSON_STORE);
        this.jsonWriter = new JsonWriterCt(JSON_STORE);
        sessionButtons = new ArrayList<>();
        setLayout(null);
        initButtons();
        eventLog = eventLog.getInstance();
        labelConfirm = null;
        logoLabel = new JLabel(logoCT);
        Image largeLogo = logoCT.getImage();
        int smallWidth = largeLogo.getWidth(null) / 4;
        int smallHeight = largeLogo.getHeight(null) / 4;
        Image smallLogo = largeLogo.getScaledInstance(smallWidth, smallHeight, Image.SCALE_SMOOTH);
        ImageIcon smallIcon = new ImageIcon(smallLogo);
        logoLabel = new JLabel(smallIcon);
        logoLabel.setBounds(260, 130, 400, 400);
        add(logoLabel);
        revalidate();
        repaint();
    }

    // MODIFES: this
    // EFFECTS: initializes all buttons required at the start of the program
    public void initButtons() {
        enterBtn = new JButton("Enter");
        buttonBuilder(enterBtn, "Enter", 0, false, 0, 0);
        selectButton = new JButton("Select " + currentWords);
        buttonBuilder(selectButton, "selectElement", 0, false, 0, 0);
        removeButton = new JButton("Remove " + currentWords);
        buttonBuilder(removeButton, "removeElement", 0, false, 0, 0);
        cancelBtn = new JButton("Cancel");
        buttonBuilder(cancelBtn, "Cancel", 0, false, 0, 0);
        saveAndQuitButton = new JButton("Quit And Save Program State");
        buttonBuilder(saveAndQuitButton, "quitAndSave", 0, false, 0, 0);
        quitWithoutSaveButton = new JButton("Quit Without Saving Program State!");
        buttonBuilder(quitWithoutSaveButton, "quitWithoutSave", 0, false, 0, 0);
        addElementBtn = new JButton("Add " + currentWords);
        buttonBuilder(addElementBtn, "AddElement", 5, true, -25, 0);
        viewAndSelectBtn = new JButton("View " + currentWords + "s");
        buttonBuilder(viewAndSelectBtn, "viewSelectRemove", 4, true, -25, 0);
        saveButton = new JButton("Save Current Program State");
        buttonBuilder(saveButton, "save", 2, true, -25, 0);
        quitButton = new JButton("Quit Program");
        buttonBuilder(quitButton, "quit", 1, true, -25, 0);
        whichButton();
    }

    // MODIFES: this
    // EFFECTS: decides which button to display, load or go back, based on
    // currentLayer
    public void whichButton() {
        if (currentLayer == 0) {
            loadButton = new JButton("Load Last Program State");
            buttonBuilder(loadButton, "load", 3, true, -25, 0);
        } else if (currentLayer != 0) {
            backButton = new JButton("Go Back to Last Menu");
            buttonBuilder(backButton, "back", 3, true, -25, 0);
        }
    }

    // MODIFIES: this
    // EFFECTS: simplifies the button creation process
    public void buttonBuilder(JButton button, String command, int position, boolean addorNot, int shifterVal, int aw) {
        button.setActionCommand(command);
        button.addActionListener(this);
        autoSetBounds(button, null, null, position, shifterVal, 0, aw);
        if (addorNot) {
            add(button);
        }
    }

    // MODIFIES: this
    // EFFECTS: sets menuSession to the passed in parameter session
    public void setMenuSession(AcademicSession session) {
        this.menuSession = session;
    }

    // MODIFIES: this
    // EFFECTS: sets menuCourse to the passed in parameter course
    public void setMenuCourse(Course course) {
        this.menuCourse = course;
    }

    // MODIFIES: this
    // EFFECTS: sets menuAssesment to the passed in parameter assesment
    public void setMenuAssesment(Assesment assesment) {
        this.menuAssesment = assesment;
    }

    // MODIFIES: this
    // EFFECTS: handles ActionEvents for all buttons
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("AddElement")) {
            layerAdd();
        } else if (e.getActionCommand().equals("Enter")) {
            enter();
        } else if (e.getActionCommand().equals("Cancel")) {
            cancel();
        } else if (e.getActionCommand().equals("viewSelectRemove")) {
            viewSelectRemove("Here are Your " + currentWords + "s, Choose an element by clicking on it");
        } else if ((e.getActionCommand().equals("load")) || (e.getActionCommand().equals("back"))) {
            loadOrBack(e);
        } else if (e.getActionCommand().equals("save")) {
            saveUniversitySessions();
        } else if (e.getActionCommand().equals("quit")) {
            quitPrompt();
        } else if (intChecker(e.getActionCommand())) {
            chooseElement(e);
        } else if ((e.getActionCommand().equals("selectElement")) || (e.getActionCommand().equals("removeElement"))) {
            removeOrSelect(e);
        } else if ((e.getActionCommand().equals("quitAndSave")) || (e.getActionCommand().equals("quitWithoutSave"))) {
            quitOptions(e);
        } else if (currentLayer > 0) {
            layerSpecificEvents(e);
        }
    }

    // MODIFIES: this
    // EFFECTS: handles ActionEvents for buttons included for currentLayer > 0
    public void layerSpecificEvents(ActionEvent e) {
        if (e.getActionCommand().equals("viewInfo")) {
            viewInfo();
        } else if (e.getActionCommand().equals("editInfo")) {
            editInfo();
        } else if ((currentLayer == 1 || currentLayer == 2) && (e.getActionCommand().equals("calendar"))) {
            calendar(); // different implementations for Session and Course
        } else if ((currentLayer > 1) && (e.getActionCommand().equals("completeAndSetGrade"))) {
            completeAndSetGrade();
        } else if (currentLayer > 0) {
            specializedEvents(e);
        }
    }

    // MODIFIES: this
    // EFFECTS: acts as a template for any ActionEvents that may need to be more
    // specialized
    public abstract void specializedEvents(ActionEvent e);

    // MODIFIES: this
    // EFFECTS: shows info for layer specific elements
    public abstract void viewInfo();

    // MODIFIES: this
    // EFFECTS: allows user to edit Info for layer specific elements
    public abstract void editInfo();

    // MODIFIES: this
    // EFFECTS: shows assesment Dates for a whole academic Session or a specific
    // course based on currentLayer
    public abstract void calendar();

    // MODIFIES: this
    // EFFECTS: allows user to set completed status to true and to set a grade for a
    // specific Course or Assesment
    public abstract void completeAndSetGrade();

    // MODIFIES: this
    // EFFECTS: handles ActionEvents for remove and select buttons deciding which
    // function to use based on the event
    public void removeOrSelect(ActionEvent e) {
        if (e.getActionCommand().equals("removeElement")) {
            removeElementCT();
        } else if (e.getActionCommand().equals("selectElement")) {
            selectElement();
        }
    }

    // MODIFIES: this
    // EFFECTS: handles ActionEvents for load and go back buttons deciding which
    // function to use based on the event
    public void loadOrBack(ActionEvent e) {
        if (e.getActionCommand().equals("load")) {
            loadUniversitySessions();
        } else if (e.getActionCommand().equals("back")) {
            goBack();
        }
    }

    // MODIFIES: this
    // EFFECTS: sets menuElement to selectedElemnet and switches cards to nect card
    // based on currentLayer
    public void selectElement() {
        if (selectedSession != null && currentLayer == 0) {
            removeAndRepaintAll();
            this.menuSession = selectedSession;
            uniqueSelectElement();
        } else if (selectedCourse != null && currentLayer == 1) {
            removeAndRepaintAll();
            this.menuCourse = selectedCourse;
            uniqueSelectElement();
        } else if (selectedAssesment != null && currentLayer == 2) {
            removeAndRepaintAll();
            this.menuAssesment = selectedAssesment;
            uniqueSelectElement();
        } else {
            removeAndRepaintAll();
            labelConfirm = new JLabel("Please click on a " + currentWords + " to select!");
            labelConfirm.setBounds(240, 50, 700, 30);
            add(labelConfirm);
            revalidateAndRepaint();
        }
    }

    // MODIFIES: this
    // EFFECTS: sets current menuElement to null and switches cards to previous card
    // based on currentLayer
    public void goBack() {
        removeAndRepaintAll();
        if (currentLayer == 1) {
            this.menuSession = null;
            uniqueGoBack();
        } else if (menuSession != null && currentLayer == 2) {
            this.menuCourse = null;
            uniqueGoBack();
        } else if (menuCourse != null && currentLayer == 3) {
            this.menuAssesment = null;
            uniqueGoBack();
        }
    }

    // MODIFIES: this
    // EFFECTS: allows panelSelector to go to the next element card based on
    // currentLayer
    public abstract void uniqueSelectElement();

    // MODIFIES: this
    // EFFECTS: allows panelSelector to go back to the previous element card based
    // on currentLayer
    public abstract void uniqueGoBack();

    // MODIFIES: this
    // EFFECTS: selects which prompts to use for addElementCT based on currentLayer
    public void layerAdd() {
        if (currentLayer == 0) {
            addElementCT("Session Title:", "Session Year:", "Session Term:", 0, 60);
        } else if (currentLayer == 1) {
            addElementCT("Course Code:", "Course Credits:", "Goal Grade:", 7,60);
        } else if (currentLayer == 2) {
            addElementCT("Enter Assesment Title:", "Enter Course Weight:", "(YYYY-MM-DD hh:mm:ss):", 77,60);
        } else if (currentLayer == 3) {
            addStudyTechnique();
        }
    }

    // MODIFIES: this
    // EFFECTS: add element for studyTechnique sets up buttons, labels, and
    // textfields for adding a studyTechnique
    public void addStudyTechnique() {
        removeAndRepaintAll();
        labelTitle = new JLabel("Add Study Technique Below:");
        fieldTitle = new JTextField();
        autoSetBounds(null, null, labelTitle, 1, 135, 0, 0);
        fieldTitle.setBounds(250, 93, 437, 30);
        enterBtn.setBounds(358, 140, 100, 40);
        cancelBtn.setBounds(465, 140, 100, 40);
        add(fieldTitle);
        add(labelTitle);
        add(cancelBtn);
        add(enterBtn);
        revalidateAndRepaint();
    }

    // MODIFIES: this
    // EFFECTS: removes the chosen element from the list and sets a confirm label
    public void removeElementCT() {
        removeAndRepaintAll();
        if ((selectedSession != null) && (currentLayer == 0)) {
            uniSessions.removeAcademicSession(selectedSession.getSession());
            labelConfirm = new JLabel("You removed " + selectedSession.getSession() + " from your list");
        } else if ((selectedCourse != null) && (currentLayer == 1)) {
            menuSession.removeCourse(selectedCourse.getCourseCode());
            labelConfirm = new JLabel("You removed " + selectedCourse.getCourseCode() + " from your list");
        } else if ((selectedAssesment != null) && (currentLayer == 2)) {
            menuCourse.removeAssesment(selectedAssesment.getTitle());
            labelConfirm = new JLabel("You removed " + selectedAssesment.getTitle() + " from your list");
        } else if ((selectedStudyTechnique != null) && (currentLayer == 3)) {
            menuAssesment.removeStudyTechnique(selectedStudyTechniqueIndex);
            labelConfirm = new JLabel("You removed " + selectedStudyTechnique + " from your list");
        } else {
            labelConfirm = new JLabel("You need to click on a " + currentWords + " to remove it!");
        }
        resetSelectedElements();
        labelConfirm.setBounds(240, 50, 700, 30);
        add(labelConfirm);
    }

    // MODIFIES: this
    // EFFECTS: updates selectedSession, selectedCourse, based
    // on which element button is clicked and which layer the program is in
    public void chooseElement(ActionEvent e) { // shorten this
        int i = 0;
        if (currentLayer == 0) {
            for (AcademicSession session : uniSessions.getAcademicSessionsList()) {
                if (e.getActionCommand().equals("" + i)) {
                    selectedSession = uniSessions.getAcademicSessionsList().get(i);
                    selectedSessionIndex = i;
                }
                i++;
            }
        } else if (currentLayer == 1) {
            for (Course course : menuSession.getCourses()) {
                if (e.getActionCommand().equals("" + i)) {
                    selectedCourse = menuSession.getCourses().get(i);
                    selectedCourseIndex = i;
                }
                i++;
            }
        } else {
            chooseElementSetTwo(e);
        }
    }

    // MODIFIES: this
    // EFFECTS: updates selectedAssesment, selectedStudyTechnique, based
    // on which element button is clicked and which layer the program is in
    public void chooseElementSetTwo(ActionEvent e) {
        int i = 0;
        if (currentLayer == 2) {
            for (Assesment assesment : menuCourse.getCourseAssesments()) {
                if (e.getActionCommand().equals("" + i)) {
                    selectedAssesment = menuCourse.getCourseAssesments().get(i);
                    selectedAssesmentIndex = i;
                }
                i++;
            }
        } else if (currentLayer == 3) {
            for (String studyTechnique : menuAssesment.getStudyTechniquesList()) {
                if (e.getActionCommand().equals("" + i)) {
                    selectedStudyTechnique = menuAssesment.getStudyTechniquesList().get(i);
                    selectedStudyTechniqueIndex = i;
                }
                i++;
            }
        }
    }

    // EFFECTS: checks if a given string can be parsed into an Integer for
    // actionPerformed
    public boolean intChecker(String string) {
        try {
            int integer = Integer.parseInt(string);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // MODIFIES: this
    // EFFECTS: Displays textFields and labels for creating a new Element for
    // uniSessions and
    // then sets and adds enter and cancel buttons
    public void addElementCT(String prompt1, String prompt2, String prompt3, int spacerValue, int shiftVal) {
        removeAndRepaintAll();
        labelTitle = new JLabel(prompt1);
        fieldTitle = new JTextField();
        labelYear = new JLabel(prompt2);
        fieldYear = new JTextField();
        labelTerm = new JLabel(prompt3);
        fieldTerm = new JTextField();
        autoSetBounds(null, fieldTitle, labelTitle, 1, shiftVal, spacerValue, 0);
        autoSetBounds(null, fieldYear, labelYear, 2, shiftVal, spacerValue, 0);
        autoSetBounds(null, fieldTerm, labelTerm, 3, shiftVal, spacerValue, 0);
        enterBtn.setBounds(350, 190, 100, 40);
        cancelBtn.setBounds(475, 190, 100, 40);
        add(fieldTitle);
        add(fieldYear);
        add(fieldTerm);
        add(cancelBtn);
        add(enterBtn);
        add(labelTitle);
        add(labelYear);
        add(labelTerm);
        revalidateAndRepaint();
    }

    // MODIFIES: this
    // EFFECTS: combines revalidate and repaint for efficiency
    public void revalidateAndRepaint() {
        revalidate();
        repaint();
    }

    // MODIFIES: this
    // EFFECTS: Displays label for viewing element lists and creates a button for
    // each
    // element then sets and adds select and remove buttons
    public void viewSelectRemove(String labelText) {
        resetSelectedElements();
        removeAndRepaintAll();
        labelConfirmFormatter(labelText, 0);
        sessionButtons = new ArrayList<>();
        buttonBuildLoop();
        if (currentLayer == 3) {
            removeButton.setBounds(355, 450, 200, 40);
            add(removeButton);
        } else {
            selectButton.setBounds(275, 450, 180, 40);
            removeButton.setBounds(475, 450, 180, 40);
            add(selectButton);
            add(removeButton);
        }
        revalidateAndRepaint();
    }

    // MODIFES: this
    // EFFECTS: resets all selectedElements and their respective index fields
    public void resetSelectedElements() {
        selectedSession = null;
        selectedSessionIndex = -1;
        selectedCourse = null;
        selectedCourseIndex = -1;
        selectedAssesment = null;
        selectedAssesmentIndex = -1;
        selectedStudyTechnique = null;
        selectedStudyTechniqueIndex = -1;
    }

    // MODIFES: this
    // EFFECTS: sets labelConfirm field and spacing and then adds it
    public void labelConfirmFormatter(String labelText, int labelCenter) {
        labelConfirm = new JLabel(labelText);
        labelConfirm.setBounds(40 + 200, 50, 700, 30);
        add(labelConfirm);
    }

    // MODIFIES: this
    // EFFECTS: creates buttons for the current element list based off of
    // currentLayer
    public void buttonBuildLoop() {
        int position = 0;
        if (currentLayer == 0) {
            for (AcademicSession session : uniSessions.getAcademicSessionsList()) {
                JButton btn = new JButton(session.getSession());
                addBuildShift(btn, position, false, -40, 50);
                position++;
            }
        } else if (currentLayer == 1) {
            for (Course course : menuSession.getCourses()) {
                JButton btn = new JButton(course.getCourseCode());
                addBuildShift(btn, position, false, -40, 50);
                position++;
            }
        } else if (currentLayer == 2) {
            for (Assesment assesment : menuCourse.getCourseAssesments()) {
                JButton btn = new JButton(assesment.getTitle());
                addBuildShift(btn, position, false, -40, 50);
                position++;
            }
        } else if (currentLayer == 3) {
            studyTechniqueButtonBuildLoop();
        }
    }

    // MODIFIES: this
    // EFFECTS: creates buttons for studyTechniques in menuAssesment in a
    // specialized format
    public void studyTechniqueButtonBuildLoop() {
        int position = 0;
        for (String studyTechnique : menuAssesment.getStudyTechniquesList()) {
            JButton btn = new JButton(studyTechnique);
            addBuildShift(btn, position, true, 0, 0);
            position++;
        }
    }

    // MODIFIES: this
    // EFFECTS: combines add, ButtonBuilder, and shifter for btn, taking position
    // and btn as arguments
    public void addBuildShift(JButton btn, int position, boolean isStudyTechnique, int shifterVal, int addWidth) {
        sessionButtons.add(btn);
        buttonBuilder(btn, "" + position, position + 4, true, shifterVal, addWidth);
        shifter(btn, position, isStudyTechnique, addWidth, shifterVal);
    }

    // MODIFIES: this
    // EFFECTS: uses the value of position to determine which row and column the
    // button should be placed in
    public void shifter(JButton btn, int position, boolean isStudyTechnique, int addWidth, int shifterVal) {
        if (isStudyTechnique) {
            btn.setBounds(240, (30) * ((position + 1) + 1) + 20, 440, 30);
        } else if (position > 20) {
            btn.setBounds(577 + (3 * addWidth) + shifterVal, (50) * ((position - 21) + 1) + 40, 90 + addWidth, 40);
        } else if (position > 13) {
            btn.setBounds(477 + (2 * addWidth) + shifterVal, (50) * ((position - 14) + 1) + 40, 90 + addWidth, 40);
        } else if (position > 6) {
            btn.setBounds(377 + addWidth + shifterVal, (50) * ((position - 7) + 1) + 40, 90 + addWidth, 40);
        } else {
            btn.setBounds(277 + shifterVal, (50) * (position + 1) + 40, 90 + addWidth, 40);
        }
    }

    // MODIFES: this
    // EFFECTS: Takes the text from respective textFields to add an element
    // to uniSessions, menuSession, menuCourse, or menuAssesment and sets a confirm
    // label based off of currentLayer
    public void enter() {
        removeAndRepaintAll();
        try {
            boolean added = false;
            String asTitle = fieldTitle.getText();
            if (currentLayer == 3) {
                added = menuAssesment.addStudyTechnique(asTitle);
            } else {
                int asYear = Integer.parseInt(fieldYear.getText());
                String termStr = fieldTerm.getText();
                int asTerm = intCheckerReturn(termStr);
                if (currentLayer == 0 && asTerm >= 0) {
                    added = uniSessions.addAcademicSession(asTitle, asYear, asTerm);
                } else if (currentLayer == 1 && asTerm >= 0) {
                    added = menuSession.addCourse(asTitle, asYear, asTerm);
                } else if (currentLayer == 2) {
                    added = menuCourse.addNewAssesment(asTitle, asYear, termStr);
                }
            }
            addedOrNot(added);
        } catch (Exception e) {
            labelConfirmFormatter("Error: Please make sure to input all values in the correct format!", 0);
        }
        revalidateAndRepaint();
    }

    // MODIFIES: this
    // EFFECTS: checks if a string can be parsed to an integer and returns parsed
    // integer if so else returns -1
    public int intCheckerReturn(String string) {
        try {
            int integer = Integer.parseInt(string);
            return integer;
        } catch (Exception e) {
            return -1;
        }
    }

    // MODIFES: this
    // EFFECTS: checks if an element was successfully added to the list and updates
    // labelConfirm accordingly
    public void addedOrNot(boolean added) {
        if (added) {
            labelConfirmFormatter(currentWords + " Added Successfully!", 0);
        } else {
            labelConfirmFormatter("Please make sure to input all values in the correct format!", 0);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes all elements of AddElementCT and sets a confirm label and
    // adds it
    public void cancel() { // works for all
        removeAndRepaintAll();
        labelConfirm = new JLabel("Operation Cancelled!");
        labelConfirm.setBounds(240, 50, 400, 30);
        add(labelConfirm);
        revalidateAndRepaint();
    }

    // MODIFIES: this
    // EFFECTS: removes elements created in viewSelectRemove
    public void removeAndRepaintForSelect() { // reusable for Addcourse and add Assesment
        int index = 0;
        if (!sessionButtons.isEmpty()) {
            for (JButton button : sessionButtons) {
                remove(sessionButtons.get(index));
                index++;
            }
        }
        remove(selectButton);
        remove(removeButton);
    }

    // MODIFIES: this
    // EFFECTS: removes elements created in addElementCT with checks for differences
    // across layers
    public void removeAndRepaintForAdd() { // reusable for Addcourse and add Assesment
        if (fieldTitle != null) {
            remove(fieldTitle);
            remove(labelTitle);
            remove(cancelBtn);
            remove(enterBtn);
        }
        if (fieldYear != null) {
            remove(fieldYear);
            remove(labelYear);
        }
        if (fieldTerm != null) {
            remove(fieldTerm);
            remove(labelTerm);
        }
        if (labelConfirm != null) {
            remove(labelConfirm);
        }
    }

    // MODIFIES: this
    // EFFECTS: resets all elements that aren't the menu buttons
    public void removeAndRepaintAll() {
        removeAndRepaintForAdd();
        removeAndRepaintForSelect();
        remove(saveAndQuitButton);
        remove(quitWithoutSaveButton);
        revalidateAndRepaint();
        if (logoLabel != null) {
            remove(logoLabel);
        }
    }

    // MODIFIES: this
    // EFFECTS: Formats graphics elements in a nice format based on where we want
    // them from top to bottom (position: 1 is top row and 10 is bottom row) and
    // from
    // left to right (shifterValue: 1 left and 5 right), allows buttons, textFields
    // and labels to be alligned in a row
    public void autoSetBounds(JButton btn, JTextField field, JLabel label, int pos, int shiftVal, int sp, int aw) {
        int math = (50) * pos;
        if (btn != null) {
            btn.setBounds(shiftVal + 40, math - 20, 200 + aw, 35);
        }
        if (field != null) {
            field.setBounds(shiftVal + 330 + sp, math, 200 + aw, 30);
        }
        if (label != null) {
            label.setBounds(shiftVal + 240, math, 250 + aw, 30);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads uniSessions from JSON_STORE and sets a confirmation label that
    // it has loaded the file or has run into an error
    public void loadUniversitySessions() {
        try {
            UniversitySessions loaded = this.jsonReader.read();
            uniSessions.getAcademicSessionsList().clear();
            uniSessions.getAcademicSessionsList().addAll(loaded.getAcademicSessionsList());
            removeAndRepaintAll();
            labelConfirm = new JLabel("Loaded last saved program state from" + JSON_STORE);
            labelConfirm.setBounds(240, 50, 400, 30);
            add(labelConfirm);
            revalidateAndRepaint();
        } catch (IOException e) {
            labelConfirm = new JLabel("Unable to read from file: " + JSON_STORE);
            labelConfirm.setBounds(240, 50, 400, 30);
            add(labelConfirm);
        }
    }

    // MODIFIES: this and JSON_STORE
    // EFFECTS: saves uniSessions to JSON_STORE and sets a confirmation label that
    // it has been saved or has run into an error
    public void saveUniversitySessions() {
        try {
            jsonWriter.open();
            jsonWriter.write(this.uniSessions);
            jsonWriter.close();
            removeAndRepaintAll();
            labelConfirm = new JLabel("Saved current program state to " + JSON_STORE);
            labelConfirm.setBounds(240, 50, 400, 30);
            add(labelConfirm);
            revalidateAndRepaint();
        } catch (FileNotFoundException e) {
            labelConfirm = new JLabel("Unable to write to file: " + JSON_STORE);
            labelConfirm.setBounds(240, 50, 400, 30);
            add(labelConfirm);
        }
    }

    // MODIFIES: this
    // EFFECTS: sets the label for quit options, sets and adds saveAndQuitButton and
    // quitWithoutSaveButton
    public void quitPrompt() {
        removeAndRepaintAll();
        saveAndQuitButton.setBounds(330, 100, 235, 45);
        quitWithoutSaveButton.setBounds(330, 150, 235, 45);
        labelConfirm = new JLabel("Select One of the following options");
        labelConfirm.setBounds(240, 50, 400, 30);
        add(labelConfirm);
        add(saveAndQuitButton);
        add(quitWithoutSaveButton);
        revalidateAndRepaint();
    }

    // MODIFIES: this and JSON_STORE
    // EFFECTS: checks which button user pressed if they clicked the quitAndSave
    // button,
    // save to JSON_STORE and then exits the application, if they click the quit
    // without save button, just exits the application
    public void quitOptions(ActionEvent e) {
        if (e.getActionCommand().equals("quitAndSave")) {
            saveUniversitySessions();
            removeAndRepaintAll();
            printLog();
            System.exit(0);
        } else if (e.getActionCommand().equals("quitWithoutSave")) {
            removeAndRepaintAll();
            printLog();
            System.exit(0);
        }
    }

    // EFFECTS: prints all the Events in eventLog all at once when this method is called, at the end of the program
    // this happens when the user decides to quit the application and selects either quit Options in quitOptions()
    public void printLog() {
        for (Event nextEvent : eventLog.getInstance()) {
            System.out.println(nextEvent.toString() + "\n");
        }
    }

}
