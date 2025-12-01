package org.example.springboot.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class WebUtils {

    public static String UPLOAD_FILE_DIRECTORY = "static/images/upload/";

    public static String getUploadFileDirectory() {
        return UPLOAD_FILE_DIRECTORY + new SimpleDateFormat("yyyy/MM/dd").format(new Date());
    }

}
