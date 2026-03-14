package com.repodna.repodna_backend.analyzer;

import java.io.File;

public class CodeAnalyzer {
    public int countLinesOfCode(File folder) {

        int lines = 0;

        File[] files = folder.listFiles();

        if (files == null) return 0;

        for (File file : files) {

            if (file.isDirectory()) {
                lines += countLinesOfCode(file);
            }
            else if (file.getName().endsWith(".java")) {

                try (java.util.Scanner scanner = new java.util.Scanner(file)) {

                    while (scanner.hasNextLine()) {
                        scanner.nextLine();
                        lines++;
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }

        }

        return lines;
    }
    public int countMethods(File folder) {

        int methodCount = 0;

        File[] files = folder.listFiles();

        if (files == null) return 0;

        for (File file : files) {

            if (file.isDirectory()) {
                methodCount += countMethods(file);
            }
            else if (file.getName().endsWith(".java")) {

                try (java.util.Scanner scanner = new java.util.Scanner(file)) {

                    while (scanner.hasNextLine()) {

                        String line = scanner.nextLine().trim();

                        if (line.matches(".*\\(.*\\).*\\{")) {
                            methodCount++;
                        }

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }

        }

        return methodCount;
    }
    public int countClasses(File folder) {

        int classCount = 0;

        File[] files = folder.listFiles();

        if (files == null) return 0;

        for (File file : files) {

            if (file.isDirectory()) {
                classCount += countClasses(file);
            }
            else if (file.getName().endsWith(".java")) {

                try (java.util.Scanner scanner = new java.util.Scanner(file)) {

                    while (scanner.hasNextLine()) {

                        String line = scanner.nextLine();

                        if (line.contains("class ")) {
                            classCount++;
                        }

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }

        }

        return classCount;
    }

    public int countJavaFiles(File folder) {

        int count = 0;

        File[] files = folder.listFiles();

        if (files == null) return 0;

        for (File file : files) {

            if (file.isDirectory()) {
                count += countJavaFiles(file);
            }
            else if (file.getName().endsWith(".java")) {
                count++;
            }

        }

        return count;
    }
}