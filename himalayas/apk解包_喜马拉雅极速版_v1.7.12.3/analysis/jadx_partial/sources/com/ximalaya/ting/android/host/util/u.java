package com.ximalaya.ting.android.host.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class u {
    private static final String TAG = "u";
    private static TextToSpeech.OnInitListener cmF;
    public static Uri cmG;

    public static void t(Uri uri) {
        if (uri != null) {
            File file = new File(URI.create(uri.toString()));
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    @SuppressLint({"NewApi"})
    public static Uri h(Context context, Uri uri) {
        String string;
        Cursor cursor = null;
        if ((Build.VERSION.SDK_INT >= 19) && DocumentsContract.isDocumentUri(context, uri)) {
            String[] strArr = {"_data"};
            try {
                Cursor cursorQuery = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "_id=?", new String[]{DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR)[1]}, null);
                if (cursorQuery != null) {
                    try {
                        int columnIndex = cursorQuery.getColumnIndex(strArr[0]);
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(columnIndex);
                        } else {
                            string = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } else {
                    string = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            Cursor cursorQuery2 = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery2 == null) {
                return uri;
            }
            int columnIndexOrThrow = cursorQuery2.getColumnIndexOrThrow("_data");
            cursorQuery2.moveToFirst();
            string = cursorQuery2.getString(columnIndexOrThrow);
            cursorQuery2.close();
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return Uri.fromFile(new File(string));
    }

    public static void a(BaseFragment2 baseFragment2, int i) {
        cmG = null;
        File file = new File(Environment.getExternalStorageDirectory() + "/ting/images" + File.separator + System.currentTimeMillis() + ".jpg");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        } else if (file.exists()) {
            file.delete();
        }
        Uri uriFromFile = com.ximalaya.ting.android.framework.g.j.fromFile(file);
        cmG = uriFromFile;
        com.ximalaya.ting.android.host.util.a.c.a(baseFragment2.eY(), uriFromFile, i == 1 ? 10 : 0);
    }

    public static void b(BaseFragment2 baseFragment2, int i) {
        Intent intent = new Intent("android.intent.action.PICK", (Uri) null);
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        if (i == 1) {
            baseFragment2.startActivityForResult(intent, 11);
        }
    }

    public static String m(String str, String str2, String str3) {
        Uri uri;
        int iLastIndexOf = str.lastIndexOf("#");
        try {
            String strEncode = URLEncoder.encode(str2, "UTF-8");
            String strEncode2 = URLEncoder.encode(str3, "UTF-8");
            String strSubstring = "";
            if (iLastIndexOf > 0) {
                strSubstring = str.substring(iLastIndexOf, str.length());
                str = str.substring(0, iLastIndexOf);
            }
            if (!str.contains("?")) {
                str = str + "?" + strEncode + "=" + strEncode2;
            } else {
                try {
                    uri = Uri.parse(str);
                } catch (Exception unused) {
                    uri = null;
                }
                Map<String, String> mapJL = uri != null ? com.ximalaya.ting.android.host.util.a.l.jL(uri.getQuery()) : null;
                if (mapJL != null && !mapJL.containsKey(strEncode)) {
                    str = str + "&" + strEncode + "=" + strEncode2;
                }
            }
            return str + strSubstring;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return str;
        }
    }

    public static boolean jE(String str) {
        File[] fileArrListFiles = new File(((p.ZA().JK() == null || p.ZA().JK().size() <= 0) ? null : p.ZA().JK().get(0)) + "/files/update").listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return false;
        }
        int length = fileArrListFiles.length;
        boolean z = false;
        for (File file : fileArrListFiles) {
            if (str.equals(file.getName())) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(Context context, boolean z) {
        if (Build.VERSION.SDK_INT != 17 || context == null) {
            return;
        }
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            Method declaredMethod = accessibilityManager.getClass().getDeclaredMethod("setState", Integer.TYPE);
            StringBuilder sb = new StringBuilder();
            sb.append("WebUtil_switchAccessibility ");
            sb.append(z ? "开" : "关");
            com.ximalaya.ting.android.xmutil.d.log(sb.toString());
            declaredMethod.setAccessible(true);
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(z ? 1 : 0);
            declaredMethod.invoke(accessibilityManager, objArr);
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.log("WebUtil_Exception" + e.getMessage());
        }
    }

    public static void ed(final Context context) {
        com.ximalaya.ting.android.xmutil.d.log("WebUtil_checkTTSEngine ");
        cmF = new TextToSpeech.OnInitListener() { // from class: com.ximalaya.ting.android.host.util.u.1
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public void onInit(int i) {
                StringBuilder sb = new StringBuilder();
                sb.append("WebUtil_checkTTSEngine是否成功 ");
                sb.append(-1 != i);
                com.ximalaya.ting.android.xmutil.d.log(sb.toString());
                if (-1 == i) {
                    u.m(context, false);
                } else {
                    TextToSpeech.OnInitListener unused = u.cmF = null;
                }
            }
        };
        new TextToSpeech(context, cmF);
    }

    public static void aA(Context context, String str) {
        if (str.contains("test.") && com.ximalaya.ting.android.host.util.b.c.environmentId == 1 && com.ximalaya.ting.android.opensdk.a.b.isDebug && com.ximalaya.ting.android.opensdk.util.m.fr(MainApplication.getMyApplicationContext()).getBoolean(com.ximalaya.ting.android.host.a.a.bGh, true)) {
            throw new RuntimeException("线上环境url中含有test字段,url = " + str);
        }
    }
}
