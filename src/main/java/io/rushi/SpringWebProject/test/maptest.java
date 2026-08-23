package io.rushi.SpringWebProject.test;

import com.cloudinary.utils.ObjectUtils;

import java.util.Map;

/**
 * Small manual helper matching the reference repository's Cloudinary-map demo.
 * It is not a JUnit test and is not run by Maven's test phase.
 */
public class maptest {

    public static void main(String[] args) {
        Map<String, Object> values = ObjectUtils.asMap("1", "apple");
        System.out.println(values);
    }
}
