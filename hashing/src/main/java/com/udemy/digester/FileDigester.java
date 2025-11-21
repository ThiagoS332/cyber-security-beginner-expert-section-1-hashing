package com.udemy.digester;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FileDigester {

    private final String algorithm;
    private final String fileName;
    private final String filePath;
    private final File fileToBeChecksummed;

    private MessageDigest messageDigester;
    private FileInputStream fileData;

    private static Logger logger = LogManager.getLogger(FileDigester.class);

    public FileDigester(String fileName) {
        this.algorithm = "MD5";
        this.fileName = fileName;
        this.filePath = "hashing/src/main/resources/" + this.fileName;
        this.fileToBeChecksummed = new File(this.filePath);
        

        configure();
    }

    public FileDigester(File fileToBeChecksummed) {
        this.algorithm = "MD5";
        this.fileName = null;
        this.filePath = null;
        this.fileToBeChecksummed = fileToBeChecksummed;

        configure();
    }

    public FileDigester(String algorithm, String fileName) {
        this.algorithm = algorithm;
        this.fileName = fileName;
        this.filePath = "hashing/src/main/resources/" + fileName;
        this.fileToBeChecksummed = new File(this.filePath);

        configure();
    }

    public FileDigester(String algorithm, File fileToBeChecksummed) {
        this.algorithm = algorithm;
        this.fileName = null;
        this.filePath = null;
        this.fileToBeChecksummed = fileToBeChecksummed;

        configure();
    }

    private void configure() {
        try {
            setHashingAlgorithm();
            setFileData();
        } catch (NoSuchAlgorithmException e) {
            logger.error("Invalid hashing algorithm: " + this.algorithm, e);
            throw new RuntimeException(e);
        } catch (IOException e) {
            logger.error("Error reading file: " + this.fileToBeChecksummed, e);
            throw new RuntimeException(e);
        } finally {
            logger.info("FileDigester configured with algorithm: " + this.algorithm +
                        ", file: " + this.fileToBeChecksummed.getAbsolutePath());
        }
    }

    private void setFileData() throws IOException {
        this.fileData = new FileInputStream(this.fileToBeChecksummed);
    }

    private void setHashingAlgorithm() throws NoSuchAlgorithmException {
        this.messageDigester = MessageDigest.getInstance(this.algorithm);
    }

    public String generateChecksumHash() throws IOException {
        byte[] binaryFileHash = digestFile();

        StringBuilder fileChecksumHash = new StringBuilder();
        for (byte b : binaryFileHash) {
            fileChecksumHash.append(String.format("%02x", b));
        }
        return fileChecksumHash.toString();
    }

    private byte[] digestFile() throws IOException {
        byte[] buffer = new byte[1024];
        int bytesCount;

        while ((bytesCount = this.fileData.read(buffer)) != -1) {
            this.messageDigester.update(buffer, 0, bytesCount);
        }
        this.fileData.close();

        return this.messageDigester.digest();
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public File getFileToBeChecksummed() {
        return this.fileToBeChecksummed;
    }

}
