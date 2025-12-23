package com.utils.manage.files;

import com.utils.date.DateManager;

import javax.sound.midi.Soundbank;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/**
 * It has the operations necessary to make copies of new files from a source directory
 * to a destination directory; while creating backups of existing files, traversing the
 * directory hierarchy recursively.
 *
 * @version 1.0
 * @author Janeider Rojas Tobar
 */
public class FileManager {
    private final List<Path> LIST_FILES_COPIED = new ArrayList<Path>();
    private static final String BACKUP_NAME = "_old_";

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
    private File[] getFiles(File path) {
        return path.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isFile();
            }
        });
    }

    /**
     * It is in charge of backing up the indicated file; in case it exists in the indicated destination path.
     *
     * @param file Corresponds to the file to be backed up if it exists in the target path.
     * @param dstPath Corresponds to the destination path, where the backup is performed.
     * @param caseNumber Corresponds to the case number to be specified in the file backup.
     *
     * @throws UnsupportedOperationException if the array contains a copy option that is not supported
     * @throws FileAlreadyExistsException if the target file exists but cannot be replaced because the
     * {@code REPLACE_EXISTING} option is not specified (optional specific exception)
     * @throws DirectoryNotEmptyException the {@code REPLACE_EXISTING} option is specified but the file cannot be
     * replaced because it is a non-empty directory (optional specific exception)
     * @throws AtomicMoveNotSupportedException if the options array contains the {@code ATOMIC_MOVE} option but
     * the file cannot be moved as an atomic file system operation.
     * @throws IOException if an I/ O error occurs
     * @throws SecurityException In the case of the default provider, and a security manager is installed,
     * the checkWrite method is invoked to {@code checkWrite} access to both the source and target file.
     *
     * @author Janeider Rojas Tobar
     */
    private void createFileBackup(File file, File dstPath, String caseNumber) throws IOException {
        File dstFile = new File(String.format("%s%s", dstPath.getPath().concat(File.separator), file.getName()));
        if(dstFile.exists()) {
            String backupName = BACKUP_NAME.concat(caseNumber.concat("_"));
            String backupFileName = dstFile.getPath().concat(backupName.concat(DateManager.getBackupDate()));
            Files.move(dstFile.toPath(), dstFile.toPath().resolveSibling(backupFileName),
                    StandardCopyOption.REPLACE_EXISTING);
        }
    }

    /**
     * Recursively lists and prints all files and directories within a given directory.
     *
     * <p>This method traverses the directory structure starting from the specified
     * {@code path}. It prints out the names of all files and directories found. If a
     * directory is encountered, the method calls itself recursively to explore and
     * print the contents of that directory.</p>
     *
     * @param path the starting directory from which to list files and subdirectories.
     * @throws NullPointerException if the specified path is {@code null}.
     * @throws IllegalArgumentException if the specified path does not exist or is not a directory.
     * @author Janeider Rojas Tobar
     */
    public void listAll(File path) {
        try
        {
            if (!path.exists()) {
                throw new IllegalArgumentException("Validate if the specified path exists.");
            }

            FileManager fileManager = new FileManager();
            File[] subdirectories = fileManager.getSubDirectories(path);
            File[] files = fileManager.getFiles(path);

            for (File file : files) {
                System.out.println(file.toString());
            }

            for (File subdirectory : subdirectories) {
                System.out.println(subdirectory.toString());
                listAll(subdirectory);
            }
        }
        catch (NullPointerException ex) {
            System.out.printf("The specified path parameter cannot be null %s", ex);
        }
    }

    /**
     * Recursively copies all files and directories from a specified source directory to a target location,
     * creating backups of existing files.
     *
     * <p>This method traverses the directory structure starting from the specified source path,
     * copying each file and directory to the target path. If a file already exists in the target location,
     * a backup copy is created before overwriting it; the method operates on both the parent directory
     * and all its subdirectories.</p>
     *
     * @param srcPath Corresponds to the source path where the entire hierarchy of files and
     *                subdirectories to be copied is located.
     * @param dstPath Corresponds to the destination path where all the files to be backed up are located
     *                and where the new files will be stored.
     * @param caseNumber Corresponds to the case number to be specified in the file backup.
     *
     * @return Sorted collection of type Path corresponding to the list of files that were copied
     *         from the source path to the destination path.
     *
     * @throws UnsupportedOperationException if the array contains a copy option that is not supported
     * @throws FileAlreadyExistsException if the target file exists but cannot be replaced because the
     * {@code REPLACE_EXISTING} option is not specified (optional specific exception)
     * @throws DirectoryNotEmptyException the {@code REPLACE_EXISTING} option is specified but the file cannot be
     * replaced because it is a non-empty directory (optional specific exception)
     * @throws AtomicMoveNotSupportedException if the options array contains the {@code ATOMIC_MOVE} option but
     * the file cannot be moved as an atomic file system operation.
     * @throws IOException if an I/ O error occurs
     * @throws SecurityException In the case of the default provider, and a security manager is installed,
     * the checkWrite method is invoked to {@code checkWrite} access to both the source and target file.
     *
     * @author Janeider Rojas Tobar
     */
    public List<Path> copyFiles(File srcPath, File dstPath, String caseNumber) throws IOException {
        FileManager fileManager = new FileManager();
        File[] subdirectories = fileManager.getSubDirectories(srcPath);
        File[] files = fileManager.getFiles(srcPath);

        for (File file : files) {
            //System.out.printf("\nArchivo Encontrado ==> %s", file.toString());
            createFileBackup(file, dstPath, caseNumber);
            Path copyPath = Files.copy(file.toPath(), dstPath.toPath().resolve(file.getName()),
                    StandardCopyOption.REPLACE_EXISTING);
            LIST_FILES_COPIED.add(copyPath);
        }

        for (File subdirectory : subdirectories) {
            File newDestination = new File(String.format("%s%s", dstPath.getPath().concat(File.separator),
                    subdirectory.getName()));
            if (!newDestination.exists()) {
                String created = newDestination.mkdir() ? String.format("Se creo el directorio: %s", newDestination)
                        : String.format("No se pudo crear el directorio %s", newDestination);
                System.out.println(created);
            }
            copyFiles(subdirectory, newDestination, caseNumber);
        }

        return LIST_FILES_COPIED;
    }
}
