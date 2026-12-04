package com.ximalaya.ting.android.xmtrace;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.xmtrace.model.ConfigInfo;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static String dao = null;
    public static String dav = "8nSQaeM9lzicRKV5sq4Ek7vN";
    private String appVersion;
    private String channel;
    private ConfigInfo.VersionInfo configVersion;
    private int dap;
    private int daq;
    private boolean dar;
    private ConfigInfo.VersionInfo das;
    private String dat;
    private int dau;
    private int daw;
    private boolean dax;
    private com.ximalaya.ting.android.xmtrace.b day;
    private String deviceToken;
    private boolean isNewUser;
    private long userId;

    public boolean nf(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    private f(Context context, String str, String str2, boolean z, com.ximalaya.ting.android.xmtrace.b bVar, long j, String str3, int i, int i2) {
        this.dap = 30;
        this.daq = 500;
        this.dau = 0;
        this.daw = 2;
        this.dax = false;
        this.isNewUser = false;
        if (context.getExternalCacheDir() == null) {
            if (context.getExternalFilesDir("") != null) {
                dao = context.getExternalFilesDir("").getAbsolutePath();
            }
        } else {
            dao = context.getExternalCacheDir().getAbsolutePath();
        }
        if (dao == null) {
            dao = context.getFilesDir().getAbsolutePath();
        }
        this.appVersion = com.ximalaya.ting.android.xmtrace.c.e.getVersion(context);
        if (nf(i)) {
            this.daw = i;
        } else {
            this.daw = 2;
        }
        this.dat = str2;
        this.deviceToken = str;
        this.day = bVar;
        if (bVar == null) {
            this.day = new a();
        }
        this.userId = j;
        this.channel = str3;
        if (i2 != 0 && i2 != 1) {
            this.dau = 0;
        } else {
            this.dau = i2;
        }
        if (fC(context)) {
            int iFF = fF(context);
            if (nf(iFF)) {
                if (iFF != this.daw) {
                    this.daw = iFF;
                }
            } else {
                N(context, this.daw);
            }
        }
        this.configVersion = fE(context);
        this.dax = z;
        if (z) {
            com.ximalaya.ting.android.xmtrace.c.f.setLevel(2);
        } else {
            com.ximalaya.ting.android.xmtrace.c.f.setLevel(Integer.MAX_VALUE);
        }
    }

    public static boolean fC(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean isNewUser() {
        return this.isNewUser;
    }

    public boolean aso() {
        return this.dau == 0;
    }

    public String getDownloadUrl() {
        StringBuilder sb = new StringBuilder(asy());
        asx();
        String strAsw = asw();
        if (TextUtils.isEmpty(strAsw)) {
            return null;
        }
        sb.append(strAsw);
        return sb.toString();
    }

    public String asp() {
        return asx() == 2 ? "http://cms.9nali.com/mermaid/config/debug/trackName" : "http://test.9nali.com/mermaid/config/debug/trackName";
    }

    public String asq() {
        if (asx() == 2) {
            return "http://cms.9nali.com/mermaid/config/debug/tracks/" + this.dat + "/android/" + this.appVersion;
        }
        return "http://test.9nali.com/mermaid/config/debug/tracks/" + this.dat + "/android/" + this.appVersion;
    }

    public String aaI() {
        StringBuilder sb = new StringBuilder();
        switch (asx()) {
            case 2:
                sb.append("http://mermaid.ximalaya.com/config/ts/v2/tracks/cdn/");
                break;
            case 3:
                sb.append("http://test.9nali.com/mermaid/ts/v2/tracks/cdn/");
                break;
            default:
                sb.append("http://cms.uat.9nali.com/mermaid/ts/v2/tracks/cdn/");
                break;
        }
        sb.append(this.dat);
        sb.append("/");
        sb.append("android");
        return sb.toString();
    }

    public static void w(Context context, boolean z) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = fG(context).edit();
        editorEdit.putBoolean("saveAutoTraceSwitch", z);
        editorEdit.apply();
    }

    public static boolean fD(Context context) {
        return fG(context).getBoolean("saveAutoTraceSwitch", true);
    }

    public int asr() {
        return this.configVersion.cid;
    }

    public void a(Context context, ConfigInfo.VersionInfo versionInfo) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = fG(context).edit();
        editorEdit.putString(ass(), new Gson().toJson(versionInfo));
        editorEdit.apply();
    }

    private ConfigInfo.VersionInfo fE(Context context) {
        String string = fG(context).getString(ass(), null);
        ConfigInfo.VersionInfo versionInfo = new ConfigInfo.VersionInfo();
        if (string == null) {
            this.isNewUser = true;
            return versionInfo;
        }
        if (string.endsWith("}") && string.startsWith("{")) {
            try {
                return (ConfigInfo.VersionInfo) new Gson().fromJson(string, ConfigInfo.VersionInfo.class);
            } catch (Exception unused) {
            }
        } else {
            versionInfo.versionValue = string;
            versionInfo.cid = 0;
        }
        return versionInfo;
    }

    public void N(Context context, int i) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = fG(context).edit();
        editorEdit.putInt("serviceType", i);
        editorEdit.apply();
    }

    public void Y(Context context, String str) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = fG(context).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    private int fF(Context context) {
        return fG(context).getInt("serviceType", 0);
    }

    public void clearCache(Context context) {
        Y(context, "configVersion");
        Y(context, "configVersion_test");
        Y(context, "configVersion_uat");
        File file = new File(dao, "trace.cfg");
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(dao, "trace_test.cfg");
        if (file2.exists()) {
            file2.delete();
        }
        File file3 = new File(dao, "trace_uat.cfg");
        if (file3.exists()) {
            file3.delete();
        }
    }

    private String ass() {
        switch (asx()) {
            case 2:
                return "configVersion";
            case 3:
                return "configVersion_test";
            default:
                return "configVersion_uat";
        }
    }

    public String getChannel() {
        return this.channel;
    }

    public boolean ast() {
        if (this.daw != 2) {
            return true;
        }
        return this.dar;
    }

    public void fF(boolean z) {
        this.dar = z;
    }

    public int asu() {
        return this.daq;
    }

    public int asv() {
        return this.dap;
    }

    public void ng(int i) {
        this.dap = i;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String asw() {
        ConfigInfo.VersionInfo versionInfo = this.das;
        return ((versionInfo == null || TextUtils.isEmpty(versionInfo.versionValue) || this.das.versionValue.equals(this.configVersion.versionValue)) ? this.configVersion : this.das).versionValue;
    }

    public void setConfigVersion(ConfigInfo.VersionInfo versionInfo) {
        if (versionInfo == null) {
            return;
        }
        this.configVersion = versionInfo;
    }

    public ConfigInfo.VersionInfo getConfigVersion() {
        ConfigInfo.VersionInfo versionInfo = this.das;
        if (versionInfo != null && !versionInfo.equals(this.configVersion)) {
            return this.das;
        }
        return this.configVersion;
    }

    public void c(ConfigInfo.VersionInfo versionInfo) {
        this.das = versionInfo;
    }

    public String getDeviceToken() {
        return this.deviceToken;
    }

    public int asx() {
        return this.daw;
    }

    private static SharedPreferences fG(Context context) {
        return context.getSharedPreferences("trace_config", 0);
    }

    public static void e(Context context, String str, boolean z) {
        if (context == null) {
            return;
        }
        fG(context).edit().putBoolean(str, z).apply();
    }

    public static boolean f(Context context, String str, boolean z) {
        return context != null && fG(context).getBoolean(str, z);
    }

    public String getConfigFileName() {
        switch (asx()) {
            case 2:
                return "trace.cfg";
            case 3:
                return "trace_test.cfg";
            default:
                return "trace_uat.cfg";
        }
    }

    public String asy() {
        switch (asx()) {
            case 2:
                return "http://fdfs.xmcdn.com/";
            case 3:
                return "http://fdfs.test.ximalaya.com/";
            default:
                return "http://fdfs.uat.xmcdn.com/";
        }
    }

    public String asz() {
        switch (asx()) {
            case 2:
                return "http://mermaid.ximalaya.com/collector/v1";
            case 3:
                return "http://test.9nali.com/mermaid/collector/v1";
            default:
                return "http://mermaid.uat.ximalaya.com/collector/v1";
        }
    }

    public String asA() {
        return this.dat;
    }

    public com.ximalaya.ting.android.xmtrace.b asB() {
        return this.day;
    }

    public static class b {
        private String channel;
        private Context context;
        private String dat;
        private int dau;
        private int daw;
        private boolean dax = false;
        private com.ximalaya.ting.android.xmtrace.b day;
        private String deviceToken;
        private long userId;

        public b(Context context, com.ximalaya.ting.android.xmtrace.b bVar) {
            this.context = context;
            this.day = bVar;
        }

        public b mJ(String str) {
            this.deviceToken = str;
            return this;
        }

        public b mK(String str) {
            this.dat = str;
            return this;
        }

        public b fG(boolean z) {
            this.dax = z;
            return this;
        }

        public b br(long j) {
            this.userId = j;
            return this;
        }

        public b mL(String str) {
            this.channel = str;
            return this;
        }

        public b nh(int i) {
            this.daw = i;
            return this;
        }

        public b ni(int i) {
            this.dau = i;
            return this;
        }

        public f asC() {
            return new f(this.context, this.deviceToken, this.dat, this.dax, this.day, this.userId, this.channel, this.daw, this.dau);
        }
    }

    public static class a implements com.ximalaya.ting.android.xmtrace.b {
        @Override // com.ximalaya.ting.android.xmtrace.b
        public String YO() {
            return null;
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public String YP() {
            return null;
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public boolean YQ() {
            return true;
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public boolean YR() {
            return true;
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public int YS() {
            return 30;
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public void d(String str, String str2, Map<String, Object> map) {
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public void e(long j, String str) {
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public long getUid() {
            return 0L;
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public x ju(String str) {
            return null;
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public void l(String str, String str2, String str3) {
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public Map<String, String> Il() {
            return new HashMap();
        }

        @Override // com.ximalaya.ting.android.xmtrace.b
        public Map<String, String> YU() {
            return new HashMap();
        }
    }
}
