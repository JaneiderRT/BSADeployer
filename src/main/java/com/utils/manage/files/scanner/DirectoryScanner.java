package com.utils.manage.files.scanner;

import java.io.File;
import java.io.FileFilter;

public class DirectoryScanner {
    /**
     * Get all subdirectories that a parent directory contains
     * @param path Directory from which subdirectories are obtained
     * @return A list of subdirectories of type File
     * @author Janeider Rojas Tobar
     */
    public File[] getSubDirectories(File path) {
        return path.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isDirectory();
            }
        });
    }

    /**
     * Gets all files found in a parent directory
     * @param path Directory from which the files are obtained
     * @return A list of files of type File
     * @author Janeider Rojas Tobar
     */
    public File[] getFiles(File path) {
        return path.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isFile();
            }
        });
    }
}
