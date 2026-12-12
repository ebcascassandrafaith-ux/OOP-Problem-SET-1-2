// Group: Fantastic Ninja Turtles
// Members: Cassandra Faith A. Ebcas, Marc Cabanlas, Avril Celesios,
//          Aubrey Gel Patindol, Hannah Tabuan
// Section: IT2R6
// Part: Basic Input Validation
//
// SNIPPET ONLY: paste these two methods inside your GUI class.
// It is not a complete program and will not compile on its own.

    public static boolean validateInput() {
        if (txtName.getText().trim().isEmpty()) {
            showError("Please enter the Student Name.");
            txtName.requestFocus();
            return false;
        }
        if (txtCourse.getText().trim().isEmpty()) {
            showError("Please enter the Course.");
            txtCourse.requestFocus();
            return false;
        }
        if (txtYear.getText().trim().isEmpty()) {
            showError("Please enter the Year Level.");
            txtYear.requestFocus();
            return false;
        }
        return true; // all fields are completed
    }

    public static void showError(String message) {
        JOptionPane.showMessageDialog(null, message,
                "Incomplete Information", JOptionPane.ERROR_MESSAGE);
    }
