package com.udemy;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.udemy.digester.FileDigester;

public class Main {

    private static Logger logger = LogManager.getLogger(FileDigester.class);

    public static void main(String[] args) {

        System.out.println("====================================================");
        System.out.println("Starting the hashing process...");

        MessageDigest hashingFunction;

        String fileName = "Picnic.jpg";

        FileDigester fileDigester = new FileDigester(fileName);

        try {
            hashingFunction = getMessageDigest();
            
            File filePath = new File("hashing/src/main/resources/" + fileName);
            FileInputStream fileData = new FileInputStream(filePath);

            String digestString = generateChecksumHash(fileData, hashingFunction);
            System.out.println("Digest as string: " + digestString);
            String fileChecksumHash = fileDigester.generateChecksumHash();
            logger.info("Generated checksum hash: " + fileChecksumHash);
        } catch (NoSuchAlgorithmException e) {
            String errorMessage = "Hashing algorithm not found: " + e.getMessage();
            logger.error(errorMessage, e);
        } catch (IOException e) {
            logger.error("IO Exception occurred while reading the file.", e);
        } finally {
            logger.info("Execution completed.");
        }
    }

    public static MessageDigest getMessageDigest() throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("MD5");
    }

    public static String generateChecksumHash(FileInputStream fileData, MessageDigest hashingFunction) throws IOException {
        byte[] buffer = new byte[1024];
        int bytesCount;

        while ((bytesCount = fileData.read(buffer)) != -1) {
            hashingFunction.update(buffer, 0, bytesCount);
        }
        fileData.close();

        byte[] binaryFileHash = hashingFunction.digest();

        StringBuilder fileChecksum = new StringBuilder();

        for (int i = 0; i < binaryFileHash.length; i++) {
            fileChecksum.append(Integer
                    .toString((binaryFileHash[i] & 0xff) + 0x100, 16)
                    .substring(1));
        }

        return fileChecksum.toString();
    }
}