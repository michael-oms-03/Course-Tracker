package ui;

import model.AcademicSession;
import model.Assesment;
import model.Course;
import model.UniversitySessions;

import javax.swing.*;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// note: used https://stackoverflow.com/questions/6578205/swing-jlabel-text-change-on-the-running-application to 
// figure out and test simple swing functions, then used https://www.tutorialspoint.com/swing/swing_cardlayout.htm
// to figure out how to use cards

// Represents the graphical user interface for which the cards of the application will be set using selectPanel methods
public class CourseTrackerGui extends JFrame implements PanelSelector {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel basePanel = new JPanel(cardLayout);
    private UniversitySessions uniSessions; // 1
    private final UniSessionsPanel uniSessionsPanel; // 1
    private AcademicSessionPanel academicSessionPanel; // 1
    private CoursePanel coursePanel; // 1
    private AssesmentPanel assesmentPanel; // 1
    private static final String CARD_UNI_SESSIONS = "UNI_SESSIONS";
    private static final String CARD_ACADEMIC_SESSION = "ACADEMIC_SESSION";
    private static final String CARD_COURSE = "COURSE";
    private static final String CARD_ASSESMENT = "ASSESMENT";
    private int currentLayer;

    // EFFECTS: contructs CourseTrackerGui setting application title, configures
    // layout settings,
    // and sets cards to basePanel for each layer of the application
    public CourseTrackerGui() {
        super("Course Tracker"); // sets top title
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setCloseBehaviour();
        uniSessions = new UniversitySessions();
        uniSessionsPanel = new UniSessionsPanel(this, uniSessions);
        academicSessionPanel = new AcademicSessionPanel(this, uniSessions);
        coursePanel = new CoursePanel(this, uniSessions);
        assesmentPanel = new AssesmentPanel(this, uniSessions);
        basePanel.add(uniSessionsPanel, CARD_UNI_SESSIONS);
        basePanel.add(academicSessionPanel, CARD_ACADEMIC_SESSION);
        basePanel.add(coursePanel, CARD_COURSE);
        basePanel.add(assesmentPanel, CARD_ASSESMENT);
        setContentPane(basePanel);
        this.currentLayer = 0;
        setPreferredSize(new Dimension(700, 570));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: prompts user with quitOptions when they try to quit the application
    // through the
    // red x on the top left corner, then they are able to quit and save or quit
    // without saving, also allows log print in terminal for red x attempt
    public void setCloseBehaviour() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (currentLayer == 0) {
                    uniSessionsPanel.quitPrompt();
                } else if (currentLayer == 1) {
                    academicSessionPanel.quitPrompt();
                } else if (currentLayer == 2) {
                    coursePanel.quitPrompt();
                } else if (currentLayer == 3) {
                    assesmentPanel.quitPrompt();
                }
            }
        });
    }

    @Override
    public void selectUniSessionsPanel() {
        this.currentLayer = 0;
        cardLayout.show(basePanel, CARD_UNI_SESSIONS);
    }

    @Override
    public void selectAcademicSessionPanel(AcademicSession ms) {
        this.currentLayer = 1;
        academicSessionPanel.setMenuSession(ms);
        cardLayout.show(basePanel, CARD_ACADEMIC_SESSION);
    }

    @Override
    public void selectCoursePanel(AcademicSession ms, Course mc) {
        this.currentLayer = 2;
        coursePanel.setMenuSession(ms);
        coursePanel.setMenuCourse(mc);
        cardLayout.show(basePanel, CARD_COURSE);
    }

    @Override
    public void selectAssesmentPanel(AcademicSession ms, Course mc, Assesment ma) {
        this.currentLayer = 3;
        assesmentPanel.setMenuSession(ms);
        assesmentPanel.setMenuCourse(mc);
        assesmentPanel.setMenuAssesment(ma);
        cardLayout.show(basePanel, CARD_ASSESMENT);
    }


}