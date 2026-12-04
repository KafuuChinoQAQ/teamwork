package com.ximalaya.ting.android.xmlog.manager;

import com.ximalaya.ting.android.xmlog.XmLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class FileUtil {

    static class FileLastModifiedSort implements Comparator<File> {
        FileLastModifiedSort() {
        }

        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            if (file.lastModified() > file2.lastModified()) {
                return 1;
            }
            return file.lastModified() == file2.lastModified() ? 0 : -1;
        }
    }

    public static ArrayList<File> getCanUploadFiles(String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 1) {
            return null;
        }
        Arrays.sort(fileArrListFiles, new FileLastModifiedSort());
        ArrayList<File> arrayList = new ArrayList<>();
        arrayList.addAll(Arrays.asList(fileArrListFiles));
        arrayList.remove(arrayList.size() - 1);
        return arrayList;
    }

    public static ArrayList<File> getAllFile(String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return null;
        }
        ArrayList<File> arrayList = new ArrayList<>(fileArrListFiles.length);
        arrayList.addAll(Arrays.asList(fileArrListFiles));
        return arrayList;
    }

    public static ArrayList<File> getAllFile(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return null;
        }
        ArrayList<File> arrayList = new ArrayList<>(fileArrListFiles.length);
        arrayList.addAll(Arrays.asList(fileArrListFiles));
        return arrayList;
    }

    public static void cleanUnFormalFile(String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && !file.getName().startsWith("xmlog")) {
                    file.delete();
                }
            }
        }
    }

    public static void removeSpaceCache(String str) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || filesSize(fileArrListFiles) <= 5242880) {
            return;
        }
        double length = fileArrListFiles.length;
        Double.isNaN(length);
        int iCeil = (int) Math.ceil(length * 0.4d);
        Arrays.sort(fileArrListFiles, new FileLastModifiedSort());
        long length2 = 0;
        for (int i = 0; i < iCeil; i++) {
            File file = fileArrListFiles[i];
            if (file.isFile()) {
                length2 += file.length();
                file.delete();
            }
        }
        XmLogger.log(XmLogger.Builder.buildLog("ctrace", "xlog_localClean").putInt("trigger", 1).putString("length", length2 + ""));
    }

    public static int filesSize(File[] fileArr) {
        int length = 0;
        for (File file : fileArr) {
            if (file.isFile()) {
                length = (int) (((long) length) + file.length());
            }
        }
        return length;
    }
}
