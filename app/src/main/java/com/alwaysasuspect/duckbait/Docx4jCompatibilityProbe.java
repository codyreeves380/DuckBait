package com.alwaysasuspect.duckbait;

import org.docx4j.Docx4J;
import org.docx4j.convert.out.FOSettings;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;

/**
 * Compile-time probe only. Android compatibility workflow rerun marker. This class does not participate in document generation.
 * It verifies that docx4j and its FO export API can be resolved and dexed for Android.
 */
final class Docx4jCompatibilityProbe {
    private Docx4jCompatibilityProbe() { }

    static boolean apiClassesAvailable() {
        return Docx4J.class != null
                && FOSettings.class != null
                && WordprocessingMLPackage.class != null;
    }
}
