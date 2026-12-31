package com.markiva;

import com.markiva.data.CurriculumRepository;
import com.markiva.service.LearningService;
import com.markiva.service.ProgressStorage;
import com.markiva.ui.MarkivaFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point for Markiva — Digital Learning Platform for Culture and Heritage.
 */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        CurriculumRepository repository = new CurriculumRepository();
        ProgressStorage storage = new ProgressStorage();
        LearningService service = new LearningService(repository, storage);

        if (args.length > 0 && "--verify".equalsIgnoreCase(args[0])) {
            System.out.println("Markiva verified: "
                    + service.getAllLessons().size() + " lessons, "
                    + service.getAllQuestions().size() + " quiz questions.");
            return;
        }

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Fall back to default Swing look and feel
            }
            MarkivaFrame frame = new MarkivaFrame(service);
            frame.setVisible(true);
        });
    }
}
