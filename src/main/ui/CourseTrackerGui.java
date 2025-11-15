package ui;

import model.AcademicSession;
import model.Assesment;
import model.Course;
import model.UniversitySessions;

import javax.swing.*;

import java.awt.*;

// note: used https://stackoverflow.com/questions/6578205/swing-jlabel-text-change-on-the-running-application to 
// figure out and test simple swing functions, then used https://www.tutorialspoint.com/swing/swing_cardlayout.htm
// to figure out how to use cards

// Represents the graphical user interface for which the cards of the application will be set using selectPanel methods
public class CourseTrackerGui extends JFrame implements PanelSelector {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel basePanel = new JPanel(cardLayout);
    private UniversitySessions uniSessions;
    private final UniSessionsPanel uniSessionsPanel;
    private AcademicSessionPanel academicSessionPanel;
    private CoursePanel coursePanel;
    private AssesmentPanel assesmentPanel;
    private static final String CARD_UNI_SESSIONS = "UNI_SESSIONS";
    private static final String CARD_ACADEMIC_SESSION = "ACADEMIC_SESSION";
    private static final String CARD_COURSE = "COURSE";
    private static final String CARD_ASSESMENT = "ASSESMENT";

    


    // EFFECTS: contructs CourseTrackerGui setting application title, configures layout settings,
    // and sets cards to basePanel for each layer of the application 
    public CourseTrackerGui() {
        super("Course Tracker"); // sets top title
        setDefaultCloseOperation(EXIT_ON_CLOSE);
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
        setPreferredSize(new Dimension(700, 570));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void selectUniSessionsPanel() {
        cardLayout.show(basePanel, CARD_UNI_SESSIONS);
    }

    @Override
    public void selectAcademicSessionPanel(AcademicSession ms) {
        academicSessionPanel.setMenuSession(ms);
        cardLayout.show(basePanel, CARD_ACADEMIC_SESSION);
    }

    @Override
    public void selectCoursePanel(AcademicSession ms, Course mc) {
        coursePanel.setMenuSession(ms);
        coursePanel.setMenuCourse(mc);
        cardLayout.show(basePanel, CARD_COURSE);
    }

    @Override
    public void selectAssesmentPanel(AcademicSession ms, Course mc, Assesment ma) {
        assesmentPanel.setMenuSession(ms);
        assesmentPanel.setMenuCourse(mc);
        assesmentPanel.setMenuAssesment(ma);
        cardLayout.show(basePanel, CARD_ASSESMENT);
    }

}