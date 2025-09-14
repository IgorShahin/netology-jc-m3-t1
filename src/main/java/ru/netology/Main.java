package ru.netology;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    private static final File GAMES_DIR =
            new File(System.getProperty("user.home") + File.separator + "Games");

    private static final StringBuilder LOG = new StringBuilder();

    public static void main(String[] args) {
        File src = new File(GAMES_DIR, "src");
        File res = new File(GAMES_DIR, "res");
        File savegames = new File(GAMES_DIR, "savegames");
        File temp = new File(GAMES_DIR, "temp");

        File mainDir = new File(src, "main");
        File testDir = new File(src, "test");

        File mainJava = new File(mainDir, "Main.java");
        File utilsJava = new File(mainDir, "Utils.java");

        File drawables = new File(res, "drawables");
        File vectors = new File(res, "vectors");
        File icons = new File(res, "icons");

        File tempTxt = new File(temp, "temp.txt");

        createDir(GAMES_DIR);
        createDir(src);
        createDir(res);
        createDir(savegames);
        createDir(temp);

        createDir(mainDir);
        createDir(testDir);

        createDir(drawables);
        createDir(vectors);
        createDir(icons);

        createFile(mainJava);
        createFile(utilsJava);

        writeIfEmpty(mainJava,
                """
                        package main;
                        
                        public class Main {
                            public static void main(String[] args) {
                                System.out.println("Game installer skeleton");
                            }
                        }
                        """);

        writeIfEmpty(utilsJava,
                """
                        package main;
                        
                        public class Utils {
                            // utility methods go here
                        }
                        """);

        createFile(tempTxt);
        writeLog(tempTxt);
    }

    private static void createDir(File dir) {
        if (dir.exists()) {
            LOG.append("Каталог уже существует: ").append(dir.getAbsolutePath()).append('\n');
            return;
        }
        boolean ok = dir.mkdir();
        LOG.append(ok ? "Каталог создан: " : "Не удалось создать каталог: ")
                .append(dir.getAbsolutePath()).append('\n');
    }

    private static void createFile(File file) {
        if (file.exists()) {
            LOG.append("Файл уже существует: ").append(file.getAbsolutePath()).append('\n');
            return;
        }
        try {
            boolean ok = file.createNewFile();
            LOG.append(ok ? "Файл создан: " : "Не удалось создать файл: ")
                    .append(file.getAbsolutePath()).append('\n');
        } catch (IOException e) {
            LOG.append("Ошибка при создании файла: ").append(file.getAbsolutePath())
                    .append(" — ").append(e.getMessage()).append('\n');
        }
    }

    private static void writeIfEmpty(File file, String content) {
        if (!file.exists()) return;
        if (file.length() > 0) {
            LOG.append("Пропущена запись: файл не пустой — ")
                    .append(file.getAbsolutePath()).append('\n');
            return;
        }
        try (FileWriter fw = new FileWriter(file)) {
            fw.write(content);
            LOG.append("В файл записана заготовка: ").append(file.getAbsolutePath()).append('\n');
        } catch (IOException e) {
            LOG.append("Ошибка записи в файл: ").append(file.getAbsolutePath())
                    .append(" — ").append(e.getMessage()).append('\n');
        }
    }

    private static void writeLog(File tempTxt) {
        try (FileWriter writer = new FileWriter(tempTxt, false)) {
            writer.write(LOG.toString());
        } catch (IOException e) {
            System.err.println("Не удалось записать лог в " + tempTxt.getAbsolutePath() +
                    ": " + e.getMessage());
        }
    }
}