package com.udemy.digester;

import java.io.File;

import org.junit.Test;

public class FileDigesterTest {

    @Test
    public void testGenerateChecksumHashForJpgFile() throws Exception {
        String jpgFilePath = "src/main/resources/Picnic.jpg";
        File jpgFile = new File(jpgFilePath);
        FileDigester fileDigester = new FileDigester(jpgFile);

        String checksumHash = fileDigester.generateChecksumHash();

        assert checksumHash.equals("b120214077c052b6a6024b9512a64aad");
    }

    @Test
    public void testGenerateChecksumHashForCompromisedPdfFile() throws Exception {
        String pdfFilePath = "src/main/resources/Confidential.pdf";
        File pdfFile = new File(pdfFilePath);
        FileDigester fileDigester = new FileDigester(pdfFile);

        String checksumHash = fileDigester.generateChecksumHash();

        assert !checksumHash.equals("e78fdb2eca221b2f92c1bf03d111eb42");
        assert checksumHash.equals("f6e7db2eca443b2f92c1bf03d849df76");
    }

    @Test
    public void testGenerateChecksumHashForTxtFile() throws Exception {
        String txtFilePath = "src/main/resources/file.txt";
        File txtFile = new File(txtFilePath);
        FileDigester fileDigester = new FileDigester(txtFile);

        String checksumHash = fileDigester.generateChecksumHash();

        assert checksumHash.equals("63ca6800ed5c1fb712b40ffcfdc1848a");
    }
}