# **Course Tracker** 


## Project Description
<p>This application will be designed to help university students manage and track the progress of their courses in multiple ways. This will be done through creating an application that can add courses to a list consisting of term sessions, within each term session there will be a list of the courses taken during the term and session average, each course will have elements such as final grade, goal grade, exam/assignment breakdown, and key takeaways. The exam/assigment breakdown will consist of a list of graded assignments and exams with a percentage of the course grade, along with a goal grade for the assignment/exam, due date or exam date, grade acheived, and study techniques. I also intend to code some simple statistical analysis into this application which will help calculate overall average, session average, in progress achieved percentage for each course in progress, grade percentage remaining for each course in progress, and a calculation to determine what grade is needed for a final exam/assignment to achive the goal grade for the course. 
</p>
<p>This application is intended to be used by university students who would like to keep track of their academic progress and goals over multiple academic sessions, this will aslo help students see which study techniques seem to work for them for different types of exams/assignments. This project is of interest to me as I often manually calculate statistics for the courses I am taking to see what grades I have left to achieve as well as what grades I need on a final assigment to achieve my goal. I also often think about what study techniques I used for exams I was successful in and this application will help keep track of this, I also find myself scrambling around Canvas for due dates of different assignments which can be tedious between all the different courses with different schedule types, so It would be nice to input all the due dates and grade breakdowns for each course at the begining of the term to allow for easy access to this information.


## User Stories
- I want to be able to add an academic session to a list of academic sessions
- I want to be able to add a course to an academic session with elements of course code, goal grade, exam/assignment breakdown, and final grade
- I want to be able to view a course and edit any details of the course at any time, including the ability to delete a course entirely
- I want to be able to view simple statistics regarding my grades for each course
- I want to be able to view due dates for an academic session overall and by each course
- I want to be able to view a list of courses with an associated final grade displayed next to each course in an academic session
- I want to be able to add and view a list of study techniques used for each exam/assignment 
- I want to have the option to manually save the state of my program in a file with the included Academic Sessions, Courses, and Assesments that I created from the menu 
- I want to have the option to manually load the previous state of my program from a file with the previously created Academic Sessions, Courses, and Assesments from the menu

## Instructions for End User
- You can view the panel that displays the Academic Sessions that have already been added to the UniSession by clicking the button View Academic Sessions. This same process is for viewing elements such as courses in an Academic Session, Assesments in a Course, and Study Techniques in an Assesment.
- You can generate the first required action related to the user story "adding multiple Xs to a Y" by clicking the button Add Academic Session that appears in the left menu, There you will be taking to a prompt with text fields to input values of Session Title, Session Year, and Session Term. Once you have inputted these you will click the Enter Button below the prompts to add the Academic Session to the UniSession. 
- You can generate the second required action related to the user story "adding multiple Xs to a Y" by first selecting an Academic Session through the View Academic Sessions button there you will see all of the added Academic Sessions in the UniSession, then you will click on the button of the Academic Session that you would like to select and then proceed to the Select Academic Session button and click that. Once this is done you will be taken to a new menu that contains information about the selected session along with all of the courses associated with the session. Here you will find the button Edit Session Info on the left which will allow you to update the session's info if you would like to change it from what you initially entered when creating the Academic Session element, Here you will input the info you would like to change in the text fields and do not need to input the fields you would like to stay the same, then you click the Edit Inputted Info button below the prompts and text fields and the Academic Sessions infor will be updated.
- You can locate my visual component by switching to the next menu by selecting a Academic Session as described before. This logo is also seen after first starting up the application.
- You can save the state of my application by clicking the Save Current Program State button in all menu's of the application.
- You can reload the state of my application by selecting the Load Last Program State button in the starting menu of the application, if you are not in the starting menu you can click on  
the Go Back to Last Menu button until the load button appears in the same area where you can then click it.



## Phase 4: Task 2
Thu Nov 27 20:18:01 PST 2025
Most Recent Course Tracker Data Loaded from courseTracker.json

Thu Nov 27 20:18:07 PST 2025
Current Course Tracker Data Saved to courseTracker.json

Thu Nov 27 20:18:35 PST 2025
Successfully Added Academic Session: 2024W1

Thu Nov 27 20:19:09 PST 2025
Edited Session Title from 2024W1 to 2026W1

Thu Nov 27 20:19:09 PST 2025
Edited Year of 2026W1 to: 2026

Thu Nov 27 20:19:09 PST 2025
Edited Term of 2026W1 to: 1

Thu Nov 27 20:19:55 PST 2025
Edited Session Title from 2026W1 to Demo2026W1

Thu Nov 27 20:20:09 PST 2025
Successfully Added Course: DemoCourse

Thu Nov 27 20:20:47 PST 2025
Successfully Added Assesment: DemoAssesment

Thu Nov 27 20:21:06 PST 2025
Successfully Added Study Technique: DemoStudyTechnique

Thu Nov 27 20:21:10 PST 2025
Successfully Removed Study Technique: DemoStudyTechnique

Thu Nov 27 20:21:21 PST 2025
DemoAssesment's Completion Status Set to: true

Thu Nov 27 20:21:21 PST 2025
Edited Grade of DemoAssesment to: 100

Thu Nov 27 20:21:41 PST 2025
Successfully Removed Assesment: DemoAssesment

Thu Nov 27 20:21:48 PST 2025
DemoCourse's Completion Status Set to: true

Thu Nov 27 20:21:48 PST 2025
Edited Final Grade of DemoCourse to: 99

Thu Nov 27 20:22:43 PST 2025
Successfully Added Assesment: WorksTwiceDemoAssesment

Thu Nov 27 20:23:02 PST 2025
Successfully Added Study Technique: worksTwiceDemoStudyTechnique

Thu Nov 27 20:23:06 PST 2025
Successfully Removed Study Technique: worksTwiceDemoStudyTechnique

Thu Nov 27 20:23:12 PST 2025
WorksTwiceDemoAssesment's Completion Status Set to: true

Thu Nov 27 20:23:12 PST 2025
Edited Grade of WorksTwiceDemoAssesment to: 45

Thu Nov 27 20:23:16 PST 2025
Successfully Removed Assesment: WorksTwiceDemoAssesment

Thu Nov 27 20:23:23 PST 2025
Successfully Removed Course: DemoCourse

Thu Nov 27 20:23:38 PST 2025
Successfully Added Course: worksTwiceDemoCourse

Thu Nov 27 20:23:45 PST 2025
worksTwiceDemoCourse's Completion Status Set to: true

Thu Nov 27 20:23:45 PST 2025
Edited Final Grade of worksTwiceDemoCourse to: 85

Thu Nov 27 20:23:50 PST 2025
Successfully Removed Course: worksTwiceDemoCourse

Thu Nov 27 20:24:21 PST 2025
Edited Session Title from Demo2026W1 to StillWorksForSession

Thu Nov 27 20:24:21 PST 2025
Edited Year of StillWorksForSession to: 1000

Thu Nov 27 20:24:21 PST 2025
Edited Term of StillWorksForSession to: 2

Thu Nov 27 20:24:30 PST 2025
Successfully Removed Academic Session: StillWorksForSession

Thu Nov 27 20:24:47 PST 2025
Successfully Added Course: PSYC 367

Thu Nov 27 20:25:03 PST 2025
Successfully Added Course: ENGL 200

Thu Nov 27 20:25:49 PST 2025
Successfully Added Assesment: MidTerm

Thu Nov 27 20:26:02 PST 2025
Successfully Added Study Technique: Studied Slides

Thu Nov 27 20:26:18 PST 2025
Successfully Added Study Technique: Studied Online Textbook

Thu Nov 27 20:26:26 PST 2025
Successfully Added Study Technique: didn't study demo

Thu Nov 27 20:26:29 PST 2025
Successfully Removed Study Technique: didn't study demo

Thu Nov 27 20:26:36 PST 2025
MidTerm's Completion Status Set to: true

Thu Nov 27 20:26:36 PST 2025
Edited Grade of MidTerm to: 97

Thu Nov 27 20:27:30 PST 2025
Successfully Added Assesment: Creative Rewrite

Thu Nov 27 20:27:40 PST 2025
Creative Rewrite's Completion Status Set to: true

Thu Nov 27 20:27:40 PST 2025
Edited Grade of Creative Rewrite to: 88

Thu Nov 27 20:27:55 PST 2025
Current Course Tracker Data Saved to courseTracker.json

michaelomstead@Mac ProjectStarter % 

## Phase 4: Task 3
<p>If I were to have additional time to work on the project I would probably try to reduce the coupling between my panels for the gui (UniSessionsPanel, AcademicSessionPanel, CoursePanel, and AssesmentPanel) and the model classes (UniversitySessions, AcademicSession, Course, and Assesment) as the panels in my current design each comunicate with the four above mentioned model classes which makes the dependency high. To reduce this dependency I would probably refactor these panels to follow the Single Responsibility Principle better and create a layer that handles updating all the four classes in the model package and use this layer to handle this responsibility of updating the model classes for the four panels independently. This would allow the four panels to use a single class to do all this work reducing dependency and the coupling within my current design. Although this is beyond the scope of this course I believe this refactoring would help make testing easier for the Gui in my Course Tracker project if I were to continue on with the development of this project and eventually test my gui. 