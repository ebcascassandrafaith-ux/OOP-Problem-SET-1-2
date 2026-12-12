# Student Record File Manager - Clear Fields

IT214 Laboratory Group Activity (File I/O: Reading and Writing Text Files)

**Group:** Fantastic Ninja Turtles
**Section:** IT2R6
**Members:** Cassandra Faith A. Ebcas, Marc Cabanlas, Avril Celesios, Aubrey Gel Patindol, Hannah Tabuan

## My part
**Clear Fields** - Avril Celesios

The `clearFields()` method empties the Student Name, Course and Year Level
text fields and moves the cursor back to the first field.

## How to run
```bash
cd src
javac ClearFieldsDemo.java
java ClearFieldsDemo
```

## Merging with the group project
1. Copy the `clearFields()` method into the GUI class.
2. Rename `txtName`, `txtCourse`, `txtYear` to match the GUI's field names.
3. Add `btnClear.addActionListener(e -> clearFields());` to the Clear Fields button.
