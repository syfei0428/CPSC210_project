package ui.gui;
 
import javax.swing.JOptionPane;
import javax.swing.JDialog;
import javax.swing.JTextField;
import java.beans.*; //property change stuff
import java.awt.*;
import java.awt.event.*;

// Create all the pop-up menu stuff.
class CustomDialog extends JDialog
                   implements ActionListener,
                              PropertyChangeListener {
    private String typedText = null;
    private JTextField textField;
    private DialogDemo dd;
 
    private String magicWord;
    private JOptionPane optionPane;
 
    private String btnString1 = "Enter";
    private String btnString2 = "Cancel";

    // MODIFIES: this
    // return null if the typed string was invalid;
    // otherwise, return the string as the user entered it.
    public String getValidatedText() {
        return typedText;
    }
 
    // MODIFIES: this
    // EFFECTS: create a reusable dialog.
    public CustomDialog(Frame frame, String word, DialogDemo parent) {
        super(frame, true);
        dd = parent;
 
        magicWord = word.toUpperCase();
        setTitle("Quiz");
 
        textField = new JTextField(10);
 
        Object[] array = getArray();
 
        //Create an array specifying the number of dialog buttons
        //and their text.
        Object[] options = {btnString1, btnString2};
 
        getOptionPane(array, options);
 
        //Make this dialog display it.
        setContentPane(optionPane);
 
        //Handle window closing correctly.
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent we) {
                /*
                 * Instead of directly closing the window,
                 * we're going to change the JOptionPane's
                 * value property.
                 */
                optionPane.setValue(Integer.valueOf(JOptionPane.CLOSED_OPTION));
            }
        });
 
        //Ensure the text field always gets the first focus.
        addComponentListener(new ComponentAdapter() {
            public void componentShown(ComponentEvent ce) {
                textField.requestFocusInWindow();
            }
        });
 
        //Register an event handler that puts the text into the option pane.
        textField.addActionListener(this);
 
        //Register an event handler that reacts to option pane state changes.
        optionPane.addPropertyChangeListener(this);
    }

    // EFFECTS: create the JOptionPane.
    private void getOptionPane(Object[] array, Object[] options) {
        optionPane = new JOptionPane(array,
                                    JOptionPane.QUESTION_MESSAGE,
                                    JOptionPane.YES_NO_OPTION,
                                    null,
                                    options,
                                    options[0]);
    }

    // MODIFIES: this
    // EFFECTS: create an array of the text and components to be displayed.
    private Object[] getArray() {
        String msgString1 = "What was Dr. SEUSS's real last name?";
        String msgString2 = "(The answer is \"" + magicWord + "\".)";
        Object[] array = {msgString1, msgString2, textField};
        return array;
    }
 
    // MODIFIES: this
    // EFFECTS: handle events for the text field.
    public void actionPerformed(ActionEvent e) {
        optionPane.setValue(btnString1);
    }
 
    // MODIFIES: this
    // EFFECTS: react to state changes in the option pane.
    public void propertyChange(PropertyChangeEvent e) {
        String prop = e.getPropertyName();
 
        if (isQualified(e, prop)) {
            Object value = optionPane.getValue();
 
            if (value == JOptionPane.UNINITIALIZED_VALUE) {
                //ignore reset
                return;
            }
 
            //Reset the JOptionPane's value.
            optionPane.setValue(
                    JOptionPane.UNINITIALIZED_VALUE);
 
            if (btnString1.equals(value)) {
                typedText = textField.getText();
                String ucText = typedText.toUpperCase();
                if (magicWord.equals(ucText)) {
                    //we're done; clear and dismiss the dialog
                    clearAndHide();
                } else {
                    //text was invalid
                    createDialogWhenInvalid();
                }
            } else { //user closed dialog or clicked cancel
                createDialogWhenClosed();
            }
        }
    }

    // EFFECTS: determine whether the dialog is visible
    //     and the source equals to the option pane
    //     and the value equals to the prop or the input value equals to the prop.
    private boolean isQualified(PropertyChangeEvent e, String prop) {
        return isVisible()
                && (e.getSource() == optionPane)
                && (JOptionPane.VALUE_PROPERTY.equals(prop) 
                ||
                JOptionPane.INPUT_VALUE_PROPERTY.equals(prop));
    }

    // MODIFES: this
    // EFFECTS: create a message dialog when the dialog is invalid.
    private void createDialogWhenInvalid() {
        textField.selectAll();
        JOptionPane.showMessageDialog(
                        CustomDialog.this,
                        "Sorry, \"" + typedText + "\" "
                        + "isn't a valid response.\n"
                        + "Please enter "
                        + magicWord + ".",
                        "Try again",
                        JOptionPane.ERROR_MESSAGE);
        typedText = null;
        textField.requestFocusInWindow();
    }

    // MODIFIES: this
    // EFFECTS: create a message dialog when the dialog is closed.
    private void createDialogWhenClosed() {
        dd.setLabel("It's OK.  "
                 + "We won't force you to type "
                 + magicWord + ".");
        typedText = null;
        clearAndHide();
    }
 
    /** This method clears the dialog and hides it. */
    public void clearAndHide() {
        textField.setText(null);
        setVisible(false);
    }
}