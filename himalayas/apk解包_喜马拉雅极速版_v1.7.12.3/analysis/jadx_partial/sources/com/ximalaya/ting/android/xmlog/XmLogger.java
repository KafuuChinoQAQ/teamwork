package com.ximalaya.ting.android.xmlog;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.xmlog.action.ILogLibLoader;
import com.ximalaya.ting.android.xmlog.action.IUploadHandler;
import com.ximalaya.ting.android.xmlog.action.IUploadSyncLogHandler;
import com.ximalaya.ting.android.xmlog.manager.Log;
import com.ximalaya.ting.android.xmlog.manager.LogFileObserver;
import com.ximalaya.ting.android.xmlog.manager.Util;
import com.ximalaya.ting.android.xmlog.manager.Xlog;
import com.ximalaya.ting.android.xmlog.manager.XmLogConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class XmLogger {
    private static List<String> closeTypes;
    private static LogFileObserver logFileObserver;
    private static XmLogConfig config = new XmLogConfig.Builder().build();
    private static long sessionId = System.currentTimeMillis();
    private static int MAX_LOG_LENGTH = 51200;
    private static boolean notSend = false;

    public static void init(Context context, XmLogConfig xmLogConfig) {
        init(context, xmLogConfig, null);
    }

    public static void init(Context context, XmLogConfig xmLogConfig, ILogLibLoader iLogLibLoader) {
        String fileDir;
        String str;
        if (context == null || xmLogConfig == null) {
            return;
        }
        config = xmLogConfig;
        String processName = Util.getProcessName(context);
        if (xmLogConfig.getUploadHandler() != null && !TextUtils.isEmpty(xmLogConfig.getUploadHandler().getCacheDir()) && !TextUtils.isEmpty(xmLogConfig.getUploadHandler().getFileDir())) {
            String cacheDir = xmLogConfig.getUploadHandler().getCacheDir();
            fileDir = xmLogConfig.getUploadHandler().getFileDir();
            str = cacheDir;
        } else {
            String str2 = context.getFilesDir().getPath() + "/xlog_" + processName;
            fileDir = context.getFilesDir().getPath() + "/xloggo/xlog_" + processName;
            str = str2;
        }
        Xlog.open(true, 0, 0, str, fileDir, "xmlog_" + processName, xmLogConfig.isEncryptEnable() ? xmLogConfig.getPUB_KEY() : null, iLogLibLoader);
        Xlog.setConsoleLogOpen(false);
        Log.setLogImp(new Xlog());
        Xlog.checkLogDir();
        logFileObserver = new LogFileObserver(context, fileDir, xmLogConfig);
        logFileObserver.startWatching();
        asyncFlush();
    }

    private static void asyncFlush() {
        new Timer().schedule(new TimerTask() { // from class: com.ximalaya.ting.android.xmlog.XmLogger.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (XmLogger.config.isWritFileEnable()) {
                    XmLogger.flush(true);
                    XmLogger.manualFlushFile();
                }
            }
        }, 20000L);
    }

    public static void setCloseTypes(List<String> list) {
        closeTypes = list;
    }

    public static boolean isCloseType(String str) {
        List<String> list = closeTypes;
        return list != null && list.contains(str);
    }

    public static void setNotSend(boolean z) {
        notSend = z;
    }

    public static boolean isNotSend() {
        return notSend;
    }

    @Deprecated
    public static void log(String str) {
        if (str != null) {
            String[] strArrSplit = str.split("&&");
            if (strArrSplit.length > 0) {
                String strSubstring = null;
                String strSubstring2 = null;
                for (String str2 : strArrSplit) {
                    if (str2 != null) {
                        if (str2.startsWith("type=") && strSubstring == null) {
                            strSubstring = str2.substring(5, str2.length());
                        } else if (str2.startsWith("subType=") && strSubstring2 == null) {
                            strSubstring2 = str2.substring(8);
                        }
                        if (strSubstring != null && strSubstring2 != null) {
                            break;
                        }
                    }
                }
                if (strSubstring == null || strSubstring2 == null) {
                    return;
                }
                asyncLog(strSubstring, strSubstring2, str);
            }
        }
    }

    public static void log(Builder builder) {
        if (builder == null) {
            return;
        }
        asyncLog(builder.getType(), builder.getSubType(), builder.build());
    }

    public static void log(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        asyncLog(str, str2, Builder.buildLog(str, str2).setContent(str3).build());
    }

    private static void asyncLog(String str, String str2, String str3) {
        if (str3 != null && str3.length() > MAX_LOG_LENGTH) {
            log(Builder.buildLog("ctrace", "xlog_bigMsg").putString("type", str).putString("subType", str2).putString("length", str3.length() + ""));
            return;
        }
        if (isCloseType(str)) {
            return;
        }
        asyncLog(str3);
    }

    private static void asyncLog(String str) {
        if (config.isWritFileEnable()) {
            Log.d("", str);
        }
    }

    @Deprecated
    public static void syncLog(String str) {
        if (str != null) {
            String[] strArrSplit = str.split("&&");
            if (strArrSplit.length > 0) {
                String strSubstring = null;
                String strSubstring2 = null;
                for (String str2 : strArrSplit) {
                    if (str2 != null) {
                        if (str2.startsWith("type=") && strSubstring == null) {
                            strSubstring = str2.substring(5, str2.length());
                        } else if (str2.startsWith("subType=") && strSubstring2 == null) {
                            strSubstring2 = str2.substring(8);
                        }
                        if (strSubstring != null && strSubstring2 != null) {
                            break;
                        }
                    }
                }
                if (strSubstring == null || strSubstring2 == null) {
                    return;
                }
                inSyncLog(strSubstring, strSubstring2, str);
            }
        }
    }

    public static void syncLog(Builder builder) {
        if (builder == null) {
            return;
        }
        inSyncLog(builder.getType(), builder.getSubType(), builder.build());
    }

    public static void syncLog(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        inSyncLog(str, str2, Builder.buildLog(str, str2).setContent(str3).build());
    }

    private static void inSyncLog(String str, String str2, String str3) {
        if (str3 != null && str3.length() > MAX_LOG_LENGTH) {
            log(Builder.buildLog("ctrace", "xlog_bigMsg").putString("type", str).putString("subType", str2).putString("length", str3.length() + ""));
            return;
        }
        if (isCloseType(str)) {
            return;
        }
        inSyncLog(str3);
    }

    private static void inSyncLog(String str) {
        if (config.isSyncEnable()) {
            if (config.getUploadSyncLogHandler() != null) {
                if (notSend) {
                    return;
                }
                config.getUploadSyncLogHandler().uploadSyncLog(str);
                return;
            } else {
                if (config.isWritFileEnable()) {
                    asyncLog(str);
                    return;
                }
                return;
            }
        }
        if (config.isWritFileEnable()) {
            asyncLog(str);
        }
    }

    public static void enableLog(boolean z) {
        config.setWritFileEnable(z);
    }

    public static void enableSyncLog(boolean z) {
        config.setSyncEnable(z);
    }

    public static boolean enableAsyncLog() {
        return config.isWritFileEnable();
    }

    public static boolean enableSyncLog() {
        return config.isSyncEnable();
    }

    public static long getSessionId() {
        return sessionId;
    }

    public static void setUploadHandler(IUploadHandler iUploadHandler) {
        config.setUploadHandler(iUploadHandler);
    }

    public static void setUploadSyncLogHandler(IUploadSyncLogHandler iUploadSyncLogHandler) {
        config.setUploadSyncLogHandler(iUploadSyncLogHandler);
    }

    public static void destroy() {
        Log.appenderClose();
    }

    public static void flush(boolean z) {
        Log.appenderFlush(z);
    }

    public static void manualFlushFile() {
        LogFileObserver logFileObserver2 = logFileObserver;
        if (logFileObserver2 != null) {
            logFileObserver2.flushFile();
        }
    }

    public static class Builder {
        private Map<String, Object> content;
        private String contentStr;
        private String head;
        String subType;
        String type;

        String getType() {
            return this.type;
        }

        String getSubType() {
            return this.subType;
        }

        public static Builder buildLog(String str, String str2, Map<String, String> map) {
            return new Builder(str, str2, map);
        }

        public static Builder buildLog(String str, String str2) {
            return new Builder(str, str2, null);
        }

        private Builder(String str, String str2, Map<String, String> map) {
            this.type = str;
            this.subType = str2;
            this.head = "time=" + System.currentTimeMillis() + "&&type=" + str + "&&subType=" + str2;
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    this.head += "&&" + entry.getKey() + "=" + entry.getValue();
                }
            }
            this.head += "&&sId=" + XmLogger.sessionId;
            this.head += "&&logStr=";
            this.content = new HashMap();
        }

        private void putObj(String str, Object obj) {
            if (str == null) {
                return;
            }
            this.content.put(str, obj);
        }

        public Builder setContent(String str) {
            if (!TextUtils.isEmpty(str) && ((str.startsWith("{") && (str.endsWith("}") || str.endsWith("}\n"))) || (str.startsWith("[") && (str.endsWith("]") || str.endsWith("]\n"))))) {
                this.contentStr = str;
            }
            return this;
        }

        public Builder put(String str, String str2) {
            putObj(str, str2);
            return this;
        }

        public Builder putString(String str, String str2) {
            putObj(str, str2);
            return this;
        }

        public Builder putInt(String str, int i) {
            putObj(str, Integer.valueOf(i));
            return this;
        }

        public Builder putLong(String str, long j) {
            putObj(str, Long.valueOf(j));
            return this;
        }

        public Builder putFloat(String str, float f) {
            putObj(str, Float.valueOf(f));
            return this;
        }

        public Builder putDouble(String str, double d) {
            putObj(str, Double.valueOf(d));
            return this;
        }

        public Builder putBoolean(String str, boolean z) {
            putObj(str, Boolean.valueOf(z));
            return this;
        }

        public Builder putShort(String str, short s) {
            putObj(str, Short.valueOf(s));
            return this;
        }

        public Builder putByte(String str, byte b2) {
            putObj(str, Byte.valueOf(b2));
            return this;
        }

        public Builder putChar(String str, char c) {
            putObj(str, Character.valueOf(c));
            return this;
        }

        public Builder putObject(Map<String, Object> map) {
            if (map == null) {
                return this;
            }
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    if (entry.getValue() == null) {
                        this.content.put(entry.getKey(), "");
                    } else {
                        Object value = entry.getValue();
                        if (!(value instanceof Integer) && !(value instanceof String) && !(value instanceof Long) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof Boolean) && !(value instanceof Short) && !(value instanceof Byte) && !(value instanceof Character)) {
                            this.content.put(entry.getKey(), value.toString());
                        } else {
                            this.content.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
            return this;
        }

        public Builder put(Map<String, String> map) {
            if (map == null) {
                return this;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    if (entry.getValue() == null) {
                        this.content.put(entry.getKey(), "");
                    } else {
                        this.content.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            return this;
        }

        public String build() {
            if (this.contentStr != null) {
                String str = this.head + this.contentStr + "\n";
                this.head = str;
                return str;
            }
            String str2 = this.head + new JSONObject(this.content).toString() + "\n";
            this.head = str2;
            return str2;
        }
    }
}
