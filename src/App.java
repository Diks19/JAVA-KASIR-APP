import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.formdev.flatlaf.FlatLightLaf;

import controller.AppController;
import view.AppView;

public class App {

  public static void main(String[] args) {
    setupLookAndFeel();
    launchApplication();
  }

  private static void setupLookAndFeel() {
    try {
      FlatLightLaf.setup();
      JFrame.setDefaultLookAndFeelDecorated(true);
    } catch (Exception exception) {
      System.err.println("Gagal load FlatLaf: " + exception.getMessage());
    }

    try {
      for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
        if ("Nimbus".equals(info.getName())) {
          UIManager.setLookAndFeel(info.getClassName());
          break;
        }
      }
    } catch (Exception exception) {
      System.err.println("Gagal load tema Nimbus: " + exception.getMessage());
    }
  }

  private static void launchApplication() {
    SwingUtilities.invokeLater(() -> {
      AppView appView = new AppView();
      new AppController(appView);
      appView.setVisible(true);
    });
  }
}
