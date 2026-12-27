package offlinelibrary.ui.notes;

import offlinelibrary.model.Note;
import offlinelibrary.dao.NoteDao;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.UUID;

public class NotePanel extends JPanel {

    private final JTextField titleField = new JTextField();
    private final JTextArea detailsArea = new JTextArea(8, 25);

    private final DefaultListModel<Note> listModel =
            new DefaultListModel<>();

    private final JList<Note> noteList = new JList<>(listModel);

    private final NoteDao noteDao = new NoteDao();

    public NotePanel() {
        setLayout(new BorderLayout(10, 10));

        // Form for entering a note
        JPanel form = new JPanel(new BorderLayout(5, 5));

        form.add(new JLabel("Note title"), BorderLayout.NORTH);

        JPanel editor = new JPanel(new BorderLayout(5, 5));
        editor.add(titleField, BorderLayout.NORTH);
        editor.add(new JLabel("Note details"), BorderLayout.CENTER);
        editor.add(new JScrollPane(detailsArea), BorderLayout.SOUTH);

        form.add(editor, BorderLayout.CENTER);

        // Buttons
        JButton saveButton = new JButton("Save");
        JButton editButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");

        JPanel buttons = new JPanel();
        buttons.add(saveButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        add(new JScrollPane(noteList), BorderLayout.WEST);
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        saveButton.addActionListener(e -> saveNote());
        editButton.addActionListener(e -> updateNote());
        deleteButton.addActionListener(e -> deleteNote());
        clearButton.addActionListener(e -> clearForm());

        noteList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Note selected = noteList.getSelectedValue();

                if (selected != null) {
                    titleField.setText(selected.getTitle());
                    detailsArea.setText(selected.getDetails());
                }
            }
        });

        refreshNotes();
    }

    private void saveNote() {
        String title = titleField.getText().trim();
        String details = detailsArea.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a title.");
            return;
        }

        String id = UUID.randomUUID().toString();
        Note note = new Note(id, title, details);

        try {
            noteDao.add(note);
            refreshNotes();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Could not save note.");
        }
    }

    private void updateNote() {
        Note selected = noteList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a note first.");
            return;
        }

        String title = titleField.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a title.");
            return;
        }

        selected.setTitle(title);
        selected.setDetails(detailsArea.getText().trim());

        try {
            noteDao.update(selected);
            refreshNotes();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Could not update note.");
        }
    }

    private void deleteNote() {
        Note selected = noteList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a note first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this, "Delete this note?", "Confirm",
                JOptionPane.YES_NO_OPTION);

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            noteDao.delete(selected);
            refreshNotes();
            clearForm();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Could not delete note.");
        }
    }

    private void refreshNotes() {
        try {
            var notes = noteDao.findAll();
            listModel.clear();

            for (Note note : notes) {
                listModel.addElement(note);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Could not load notes.");
        }
    }

    private void clearForm() {
        noteList.clearSelection();
        titleField.setText("");
        detailsArea.setText("");
    }
}
