package ui.gui;
 
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

import model.EventLog;
import model.Movie;
import model.MovieList;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.JTabbedPane;
import javax.swing.JPanel;
import javax.swing.JFrame;
import java.util.List;
import java.awt.*;
import java.awt.event.*;

import java.io.FileNotFoundException;
import java.io.IOException;
 
/*
 * DialogDemo.java requires these files:
 *   CustomDialog.java
 *   /middle.gif
 */
// To show a dialog to the users
public class DialogDemo extends JPanel {
    JLabel label;
    ImageIcon icon = createImageIcon("./middle.gif");
    JFrame frame;
    String simpleDialogDesc = "Menu for changes to movie list";
    String iconDesc = "A JOptionPane has its choice of icons";
    String moreDialogDesc = "Some more dialogs";
    CustomDialog customDialog;

    private static final String JSON_STORE = "./data/movielist.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    MovieList allMovies;
 
    // Creates the GUI shown inside the frame's content pane.
    public DialogDemo(JFrame frame) {
        super(new BorderLayout());
        this.frame = frame;
        customDialog = new CustomDialog(frame, "geisel", this);
        customDialog.pack();
        allMovies = new MovieList("movies");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
 
        //Create the components.
        JPanel frequentPanel = createEditDialogBox();
        JPanel featurePanel = createFileDialogBox();
        label = createLabel();
 
        Border padding = BorderFactory.createEmptyBorder(20,20,5,20);
        frequentPanel.setBorder(padding);
        featurePanel.setBorder(padding);
 
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Edit", null,
                          frequentPanel,
                          simpleDialogDesc); //tooltip text
        tabbedPane.addTab("File", null,
                          featurePanel,
                          moreDialogDesc); //tooltip text
 
        add(tabbedPane, BorderLayout.CENTER);
        add(label, BorderLayout.PAGE_END);
        label.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
    }

    private JLabel createLabel() {
        return new JLabel("Click the \"Show it!\" button"
                           + " to bring up the selected dialog.",
                           JLabel.CENTER);
    }
 
    // MODIFIES: this
    // EFFECTS: sets the text displayed at the bottom of the frame.
    void setLabel(String newText) {
        label.setText(newText);
    }
 
    // MODIFIES: this
    // EFFECTS: returns an ImageIcon, or null if the path was invalid.
    protected static ImageIcon createImageIcon(String path) {
        java.net.URL imgURL = DialogDemo.class.getResource(path);
        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }
 
    // REQUIRES: the list should not be empty (Plz load a file before you start)
    // MODIFIES: this
    // EFFECTS: creates the panel shown by the first tab.
    @SuppressWarnings("methodlength")
    private JPanel createEditDialogBox() {
        final int numButtons = 5;
        JRadioButton[] radioButtons = new JRadioButton[numButtons];
        final ButtonGroup group = new ButtonGroup();
        JButton showItButton = null;
 
        final String addCommand = "add a movie to the program";
        final String likeOrDislikeCommand = "add a like or dislike to a movie";
        final String viewAllCommand = "view all movies in the category";
        final String viewPopularityCommand = "view the popularity of a movie";
        final String viewTop3Command = "view top 3 movies in a category";
 
        createFiveButtons(radioButtons, addCommand, likeOrDislikeCommand, viewAllCommand, viewPopularityCommand,
                viewTop3Command);
 
        addButtons(numButtons, radioButtons, group);
        radioButtons[0].setSelected(true);
 
        showItButton = new JButton("Show it!");
        showItButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String command = group.getSelection().getActionCommand();
 
                // add a movie command
                if (command == addCommand) {
                    Object[] possibilities = getPossibilities();
                    String s = getCategory(possibilities);
                    //If a string was returned, say so.
                    setLabel(getAllMoviesInCategory(s));

                    String c = getMovieName();
                     //If a string was returned, say so.
                    if ((c != null) && (c.length() > 0)) {
                        setLabel(addMovieIfNotIn(s, c));
                        return;
                    }
                    //If you're here, the return value was null/empty.
                    setLabel("Please enter a movie!");
                    return;
 
                // add a like or dislike command
                } else if (command == likeOrDislikeCommand) {
                    String c = getMovieName();
 
                    //If a string was returned, say so.
                    if ((c != null) && (c.length() > 0)) {
                        setLabel(likeOrDislike(c));
                    } else {
                        //If you're here, the return value was null/empty.
                        setLabel("Please enter a movie!");
                    }
                    return;
 
                // view all the movies in a category command
                } else if (command == viewAllCommand) {
                    Object[] possibilities = getPossibilities();
                    String s = getCategory(possibilities);
                    //If a string was returned, say so.
                    setLabel(getAllMoviesInCategory(s));
 
                // view the popularity of a certain movie command
                } else if (command == viewPopularityCommand) {
                    String c = getMovieName();
                    //If a string was returned, say so.
                    if ((c != null) && (c.length() > 0)) {
                        setLabel(getMovieRate(c));
                    } else {
                        //If you're here, the return value was null/empty.
                        setLabel("Please enter a movie!");
                    }
                    return;

                // view top 3 movies in this category command
                } else if (command == viewTop3Command) {
                    Object[] possibilities = getPossibilities();
                    String s = getCategory(possibilities);
                    //If a string was returned, say so.
                    setLabel(getTop3Movies(s));
                    return;
                }
                return;
            }
        });
 
        return createPane(simpleDialogDesc + ":",
                          radioButtons,
                          showItButton);
    }

    // EFFECTS: add buttons for Edit menu.
    private void createFiveButtons(JRadioButton[] radioButtons, final String addCommand,
            final String likeOrDislikeCommand,
            final String viewAllCommand, final String viewPopularityCommand, final String viewTop3Command) {
        radioButtons[0] = new JRadioButton("add a movie to the program");
        radioButtons[0].setActionCommand(addCommand);
 
        radioButtons[1] = new JRadioButton("add a like or dislike to a movie");
        radioButtons[1].setActionCommand(likeOrDislikeCommand);
 
        radioButtons[2] = new JRadioButton("view all movies in the category");
        radioButtons[2].setActionCommand(viewAllCommand);
 
        radioButtons[3] = new JRadioButton("view the popularity of a movie");
        radioButtons[3].setActionCommand(viewPopularityCommand);

        radioButtons[4] = new JRadioButton("view top 3 movies in a category");
        radioButtons[4].setActionCommand(viewTop3Command);
    }

    // EFFECTS: add the movie into the category if it is not in the program.
    private String addMovieIfNotIn(String s, String c) {
        if (allMovies.inTheList(c)) {
            return "The movie is already in the program!";
        } else {
            Movie m = new Movie(c, s);
            allMovies.addToList(m);
            return "Successfully add the movie " + c + " to the " + s + " category!";
        }
    }

    // EFFECTS: give user a panel to add like or dislike.
    private String likeOrDislike(String c) {
        if (allMovies.getMovie(c) != null) {
            int n = JOptionPane.showConfirmDialog(
                    frame, "Do you like the movie?\n" 
                    + "Choose yes to add a like, choose no to add a dislike",
                    "Like or dislike",
                    JOptionPane.YES_NO_OPTION);
            if (n == JOptionPane.YES_OPTION) {
                allMovies.getMovie(c).addLikes();
                return "Successfully add a like to this movie!";
            } else if (n == JOptionPane.NO_OPTION) {
                allMovies.getMovie(c).addDislikes();
                return "Successfully add a dislike to this movie!";
            } else {
                return "Come on -- tell me!";
            }
        } else {
            return "The movie is not in the program, please add the movie first";
        }
    }

    // EFFECTS: get the top 3 movies in the category
    private String getTop3Movies(String s) {
        MovieList movieList = allMovies.getMoviesInCategory(s);
        if (movieList.getList().size() < 3) {
            return "There are not enough movies in " + s + " category!";
        } else {
            List<Movie> top3 = movieList.viewTop3();
            String list = top3.get(0).getName();
            top3.remove(0);
            for (Movie movie : top3) {
                list = list + ", " + movie.getName();
            }
            return "Here's top 3 movies in " + s + ": \n" + list;
        }
    }

    // EFFECTS: get all the movies in the category
    private String getAllMoviesInCategory(String s) {
        MovieList movieList = allMovies.getMoviesInCategory(s);
        if (movieList.isEmpty()) {
            return "There's no movie in " + s + " category!";
        } else {
            String list = movieList.getList().get(0).getName();
            List<Movie> newList = movieList.getList();
            newList.remove(0);
            for (Movie movie : newList) {
                list = list + ", " + movie.getName();
            }
            return "Here's all the movie in " + s + " movie list: " + list;
        }
    }

    // EFFECTS: get the rate of the movie if it is in the list.
    private String getMovieRate(String c) {
        Movie m = allMovies.getMovie(c);
        if (m != null) {
            return "The rate of " + c + " is: " + Integer.toString(m.getReview());
        } else {
            return "The movie is not in the program, please add the movie first";
        }
    }

    // EFFECTS: get a movie name from the user.
    private String getMovieName() {
        String c = (String)JOptionPane.showInputDialog(
                        frame,
                        "Input the movie name: ",
                        "Choose a movie",
                        JOptionPane.PLAIN_MESSAGE,
                            icon,
                        null,
                        null);
        return c;
    }

    // EFFECTS: create all the possible choices for category and get the category from the user.
    private String getCategory(Object[] possibilities) {
        String s = (String)JOptionPane.showInputDialog(
                            frame,
                            "What category do you want to check?",
                            "Choose a category",
                            JOptionPane.PLAIN_MESSAGE,
                            icon,
                            possibilities,
                            "action");
        return s;
    }

    // EFFECTS: get all the possible choices for category.
    private Object[] getPossibilities() {
        Object[] possibilities = {"action", "comedy", "horror", "mystery",
            "crime", "romance", "sciencefiction"};
        return possibilities;
    }
 

    // MODIFIES: this
    // EFFECTS: Used by createSimpleDialogBox and createFeatureDialogBox
    // to create a pane containing a description, a single column of radio buttons,
    // and the Show it! button.
    private JPanel createPane(String description,
                              JRadioButton[] radioButtons,
                              JButton showButton) {
 
        int numChoices = radioButtons.length;
        JPanel box = new JPanel();
        JLabel label = new JLabel(description);
 
        box.setLayout(new BoxLayout(box, BoxLayout.PAGE_AXIS));
        box.add(label);
 
        for (int i = 0; i < numChoices; i++) {
            box.add(radioButtons[i]);
        }
 
        JPanel pane = new JPanel(new BorderLayout());
        pane.add(box, BorderLayout.PAGE_START);
        pane.add(showButton, BorderLayout.PAGE_END);
        return pane;
    }
 

    // MODIFIES: this
    // EFFECTS: creates the panel shown by the second tab
    private JPanel createFileDialogBox() {
        final int numButtons = 2;
        JRadioButton[] radioButtons = new JRadioButton[numButtons];
        final ButtonGroup group = new ButtonGroup();
        JButton showItButton = null;
        final String saveCommand = "save";
        final String loadCommand = "load";
 
        createTwoButtons(radioButtons, saveCommand, loadCommand);
        addButtons(numButtons, radioButtons, group);
 
        showItButton = new JButton("Show it!");
        showItButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String command = group.getSelection().getActionCommand();
 
                // save the file you're working on command
                if (command == saveCommand) {
                    setLabel(saveMethod());
 
                // load a file command
                } else if (command == loadCommand) {
                    setLabel(loadMethod());
                }
            }
        });
 
        return createReturnPanel(radioButtons, showItButton);
    }

    // EFFECTS: save the file and return the string we need to show.
    private String saveMethod() {
        try {
            saveProcess();
            return "Saved all " + allMovies.getCategory() + " lists to " + JSON_STORE;
        } catch (FileNotFoundException e1) {
            return "Unable to save to file: " + JSON_STORE;
        }
    }

    // EFFECTS: load the file and return the string we need to show.
    private String loadMethod() {
        try {
            allMovies = jsonReader.read();
            return "Loaded " + allMovies.getCategory() + " from " + JSON_STORE;
        } catch (IOException e2) {
            return "Unable to read from file: " + JSON_STORE;
        }
    }

    // EFFECTS: create a return panel.
    private JPanel createReturnPanel(JRadioButton[] radioButtons, JButton showItButton) {
        return createPane(moreDialogDesc + ":",
                          radioButtons,
                          showItButton);
    }

    // MODIFIES: this
    // EFFECTS: add buttons to the group.
    private void addButtons(final int numButtons, JRadioButton[] radioButtons, final ButtonGroup group) {
        for (int i = 0; i < numButtons; i++) {
            group.add(radioButtons[i]);
        }
        radioButtons[0].setSelected(true);
    }

    // MODIFIES: this
    // EFFECTS: create two panel for file menu: save and load.
    private void createTwoButtons(JRadioButton[] radioButtons, final String saveCommand, final String loadCommand) {
        radioButtons[0] = new JRadioButton("Save movie list to file");
        radioButtons[0].setActionCommand(saveCommand);
 
        radioButtons[1] = new JRadioButton("Load movie list from file");
        radioButtons[1].setActionCommand(loadCommand);
    }

    // EFFECTS: save the file user is working on.
    private void saveProcess() throws FileNotFoundException {
        jsonWriter.open();
        jsonWriter.write(allMovies);
        jsonWriter.close();
    }

    // MODIFIES: this
    // EFFECTS: Create the GUI and show it
    private static void createAndShowGUI() {
        //Create and set up the window.
        JFrame frame = new JFrame("Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        //Create and set up the content pane.
        DialogDemo newContentPane = new DialogDemo(frame);
        newContentPane.setOpaque(true); //content panes must be opaque
        frame.setContentPane(newContentPane);
 
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLog();
            }
        });
        
        //Display the window.
        frame.pack();
        frame.setVisible(true);
    }
 
    // EFFECTS: starts here!
    public static void main(String[] args) {
        //Schedule a job for the event-dispatching thread:
        //creating and showing this application's GUI.
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }

    // EFFECTS: print the event log.
    private static void printEventLog() {
        EventLog log = EventLog.getInstance();
        System.out.println("Application is closing. Events logged:");
        for (model.Event event : log) {
            System.out.println(event);
        }
    }
 
}