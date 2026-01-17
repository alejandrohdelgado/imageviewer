package software.ulpgc.imageviewer.application.swing;

import software.ulpgc.imageviewer.architecture.presenter.Command;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;

import static java.awt.BorderLayout.SOUTH;
import static java.awt.FlowLayout.CENTER;

public class Desktop extends JFrame {
    private final Map<String, Command> commands;

    public static Desktop create(SwingImageDisplay imageDisplay) {
        return new Desktop(imageDisplay);
    }

    private Desktop(SwingImageDisplay imageDisplay) throws HeadlessException {
        this.commands = new HashMap<>();
        this.setTitle("Image Viewer");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setLayout(new BorderLayout());
        this.createToolbar();
        this.setLocationRelativeTo(null);
        this.getContentPane().add(imageDisplay);
        setupKeyBinding();

    }

    private void setupKeyBinding() {
        bindKey("LEFT", "prev");
        bindKey("RIGHT", "next");
    }

    private void bindKey(String key, String commandName) {
        this.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(key), commandName);

        this.getRootPane().getActionMap().put(commandName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                execute(commandName);
            }
        });

    }

    private void createToolbar() {
        this.getContentPane().add(toolbar(), SOUTH);
    }

    private JPanel toolbar() {
        JPanel panel = new JPanel(new FlowLayout(CENTER));
        panel.add(button("prev"));
        panel.add(button("next"));
        return panel;
    }

    private JButton button(String name) {
        JButton button = new JButton(name);
        button.addActionListener(_ -> execute(name));
        return button;
    }

    private void execute(String command) {
        commands.get(command).execute();
    }

    public Desktop put(String name, Command command) {
        commands.put(name, command);
        return this;
    }
}


