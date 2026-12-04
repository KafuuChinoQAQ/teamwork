package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.os.Environment;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class r extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4204a = "utdid";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4205b = "android.permission.WRITE_EXTERNAL_STORAGE";
    private static final Pattern c = Pattern.compile("UTDID\">([^<]+)");
    private Context d;

    public r(Context context) {
        super(f4204a);
        this.d = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            return (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, this.d);
        } catch (Exception unused) {
            return g();
        }
    }

    private String g() {
        File fileH = h();
        if (fileH == null || !fileH.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(fileH);
            try {
                return b(HelperUtils.readStreamToString(fileInputStream));
            } finally {
                HelperUtils.safeClose(fileInputStream);
            }
        } catch (Exception unused) {
            return null;
        }
    }

    private String b(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = c.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private File h() {
        if (DeviceConfig.checkPermission(this.d, f4205b) && Environment.getExternalStorageState().equals("mounted")) {
            try {
                return new File(Environment.getExternalStorageDirectory().getCanonicalPath(), ".UTSystemConfig/Global/Alvin2.xml");
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
