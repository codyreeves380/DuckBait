package com.alwaysasuspect.duckbait;

import android.content.Context;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import org.docx4j.Docx4J;
import org.docx4j.convert.out.FOSettings;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.junit.Test;
import org.junit.runner.RunWith;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class Docx4jPdfConversionTest {
    @Test
    public void convertsRealCountyTemplateToPdfOnAndroid() throws Exception {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        byte[] docx;
        try (InputStream input = context.getAssets().open("templates/Alabama/Autauga.docx");
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {
            byte[] chunk = new byte[8192];
            int count;
            while ((count = input.read(chunk)) != -1) buffer.write(chunk, 0, count);
            docx = buffer.toByteArray();
        }
        assertTrue("County DOCX template must be present", docx.length > 0);

        WordprocessingMLPackage wordPackage =
                WordprocessingMLPackage.load(new java.io.ByteArrayInputStream(docx));
        FOSettings settings = Docx4J.createFOSettings();
        settings.setWmlPackage(wordPackage);
        ByteArrayOutputStream pdf = new ByteArrayOutputStream();
        Docx4J.toFO(settings, pdf, Docx4J.FLAG_EXPORT_PREFER_XSL);

        byte[] output = pdf.toByteArray();
        assertTrue("PDF output should not be empty", output.length > 1000);
        assertTrue("Output must begin with the PDF signature",
                new String(output, 0, 5, java.nio.charset.StandardCharsets.US_ASCII).equals("%PDF-"));
        assertTrue("Output must contain an EOF marker",
                new String(output, java.nio.charset.StandardCharsets.ISO_8859_1).contains("%%EOF"));
    }
}
