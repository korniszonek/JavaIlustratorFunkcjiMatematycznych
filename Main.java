import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.File;
import java.io.FileNotFoundException;
import static java.lang.Integer.parseInt;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            Configuration config = setConfig();

            JFrame window = new JFrame("Function graph");
            window.setLayout(new BorderLayout());

            DrawingFunction df = new DrawingFunction(
                    config.width,
                    (config.height - config.height / 10),
                    config.maxRange);

            FunctionPane fp = new FunctionPane(
                    config.width,
                    config.height / 10,
                    df
                );
            df.setPreferredSize(new Dimension(config.width,
                    config.height - config.height / 10));

            window.add(fp, BorderLayout.NORTH);
            window.add(df, BorderLayout.CENTER);

            window.pack();
            window.setResizable(false);
            window.setVisible(true);
        });
    }

    static Configuration setConfig() {
        File file = new File("config.txt");
        ArrayList<String> configData = new ArrayList<>();
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine().trim();
                if (line.startsWith("config.")) {
                    configData.add(line);
                }
                /*
                 * układ pliku
                 * config.{width/height/maxRange} - zapisuje sie do arrayLista config data
                 * jeśli nie - komentarz
                 */
            }
            Configuration config = new Configuration(0, 0, 0);
            for (int i = 0; i < configData.size(); i++) {
                String regex = "=";
                String[] split = configData.get(i).split(regex, 2);
                int configValue = 600; // by default (width/height)
                try {
                    configValue = parseInt(split[1]);
                } catch (Exception e) {
                    System.out.println("Error - value: " + split[1] + " at line " + split[0]
                            + " is not parsable - the window is setted to default congfiguration");
                    return setDefaultConfig();

                }
                switch (split[0]) {
                    case "config.width":
                        if (configValue > 0) {
                            config.setWidth(configValue);
                            break;
                        } else {
                            return setDefaultConfig();
                        }
                    case "config.height":
                        if (configValue > 0) {
                            config.setHeight(configValue);
                            break;
                        } else {
                            return setDefaultConfig();
                        }
                    case "config.maxRange":
                        if (configValue > 0) {
                            config.setMaxRange(configValue);
                            break;
                        } else {
                            return setDefaultConfig();
                        }
                }

            }
            return config;
        } catch (FileNotFoundException e) {
            System.out.println(
                    "Błąd - nie znaleziono pliku config.txt - rozdzielczość oraz maksymalna wartość X zostaną ustawione na domyślne");
            return setDefaultConfig();
        }
    };

    static Configuration setDefaultConfig() {
        Configuration config = new Configuration(800, 880, 100);
        return config;
    }

}