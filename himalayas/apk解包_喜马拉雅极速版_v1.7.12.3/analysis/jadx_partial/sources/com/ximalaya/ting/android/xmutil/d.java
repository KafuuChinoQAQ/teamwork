package com.ximalaya.ting.android.xmutil;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.xmlog.XmCLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static String CACHE_DIR = "";
    public static String LOG_UPLOAD_FILE = "upload_log_file";
    public static boolean UPLOADING = false;
    public static String dbD;
    public static boolean isDebug;
    public static boolean isLogToFile;
    static Map<String, String> map = new HashMap();
    private static long nowTime = System.currentTimeMillis();
    private static int LOG_LEVEL = 0;

    static {
        String externalStorageState;
        BufferedReader bufferedReader;
        FileReader fileReader;
        String[] strArrSplit;
        map.clear();
        BufferedReader bufferedReader2 = null;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
            externalStorageState = null;
        }
        if (externalStorageState.equals("mounted")) {
            String str = Environment.getExternalStorageDirectory() + "/ting/config.ini";
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                if (new File(str).exists()) {
                    try {
                        fileReader = new FileReader(str);
                        try {
                            try {
                                bufferedReader = new BufferedReader(fileReader);
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line != null) {
                                            if (!TextUtils.isEmpty(line) && (strArrSplit = line.split("=")) != null && strArrSplit.length == 2) {
                                                map.put(strArrSplit[0], strArrSplit[1]);
                                            }
                                        } else {
                                            try {
                                                break;
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        bufferedReader2 = bufferedReader;
                                        e.printStackTrace();
                                        if (bufferedReader2 != null) {
                                            try {
                                                bufferedReader2.close();
                                            } catch (IOException e4) {
                                                e4.printStackTrace();
                                            }
                                        }
                                        if (fileReader == null) {
                                            return;
                                        } else {
                                            fileReader.close();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e5) {
                                                e5.printStackTrace();
                                            }
                                        }
                                        if (fileReader != null) {
                                            try {
                                                fileReader.close();
                                                throw th;
                                            } catch (IOException e6) {
                                                e6.printStackTrace();
                                                throw th;
                                            }
                                        }
                                        throw th;
                                    }
                                }
                                bufferedReader.close();
                                fileReader.close();
                            } catch (Exception e7) {
                                e = e7;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        fileReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                        fileReader = null;
                    }
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
        }
    }

    public static void log(Object obj) {
        if (isDebug) {
            Log.i("ting", obj + "");
        }
    }

    public static void logToSd(String str, File file) throws Throwable {
        if (file == null) {
            return;
        }
        PrintWriter printWriter = null;
        try {
            PrintWriter printWriter2 = new PrintWriter(new FileWriter(file, true));
            try {
                printWriter2.println(str);
                printWriter2.close();
            } catch (Throwable unused) {
                printWriter = printWriter2;
                if (printWriter != null) {
                    printWriter.close();
                }
            }
        } catch (Throwable th) {
            th = th;
        }
    }

    public static void logToSd(String str) throws Throwable {
        if (checkIfLog(str) || isDebug) {
            log(str);
            File logFilePath = getLogFilePath();
            if (logFilePath == null) {
                return;
            }
            logToSd(str, logFilePath);
        }
    }

    public static void init(Context context) {
        if (context != null) {
            File externalFilesDir = context.getExternalFilesDir("errorLog");
            if (externalFilesDir != null) {
                dbD = externalFilesDir.getPath() + "/infor.log";
                return;
            }
            dbD = context.getFilesDir().getPath() + "/errorLog/infor.log";
        }
    }

    public static File getLogFilePath() {
        if (TextUtils.isEmpty(dbD)) {
            return null;
        }
        File file = new File(dbD);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return file;
    }

    public static boolean checkIfLog(String str) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (str.contains(entry.getKey()) && entry.getValue().equals("true")) {
                return true;
            }
        }
        return false;
    }

    public static void logFuncRunTimeReset(String str) {
        log(str);
        nowTime = System.currentTimeMillis();
    }

    public static void logFuncRunTime(String str) {
        log("time " + str + Constants.COLON_SEPARATOR + (System.currentTimeMillis() - nowTime));
        nowTime = System.currentTimeMillis();
    }

    public static String getLineInfo() {
        if (!isDebug) {
            return "";
        }
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return "@" + stackTraceElement.getFileName() + ": Line " + stackTraceElement.getLineNumber();
    }

    public static void v(String str, String str2) {
        if (str2 == null || !isLoggable(str, 2)) {
            return;
        }
        Log.v(str, str2);
    }

    public static void d(String str, String str2) {
        if (str2 == null || !isLoggable(str, 3)) {
            return;
        }
        Log.d(str, str2);
    }

    public static void i(String str, String str2) {
        if (str2 == null || !isLoggable(str, 4)) {
            return;
        }
        Log.i(str, str2);
    }

    public static void w(String str, String str2) {
        if (str2 == null || !isLoggable(str, 5)) {
            return;
        }
        Log.w(str, str2);
    }

    public static void e(Exception exc) {
        e(XmCLog.JSON_ERROR, XmCLog.JSON_ERROR + exc.getMessage() + getLineInfo());
    }

    public static void e(String str, String str2) {
        if (str2 == null || !isLoggable(str, 6)) {
            return;
        }
        Log.e(str, str2);
    }

    public static void e(String str, String str2, Throwable th) {
        if (str2 == null || !isLoggable(str, 6)) {
            return;
        }
        Log.e(str, str2, th);
    }

    public static boolean isLoggable(String str, int i) {
        return isDebug && i >= LOG_LEVEL;
    }
}
