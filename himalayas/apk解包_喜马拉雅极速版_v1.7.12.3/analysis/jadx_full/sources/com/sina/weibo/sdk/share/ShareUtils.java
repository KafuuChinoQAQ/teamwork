package com.sina.weibo.sdk.share;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.sina.weibo.sdk.b;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class ShareUtils {
    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x014a A[Catch: all -> 0x014e, Exception -> 0x0151, TRY_ENTER, TryCatch #12 {Exception -> 0x0151, all -> 0x014e, blocks: (B:3:0x0001, B:6:0x0011, B:23:0x00a2, B:33:0x00bb, B:35:0x00c1, B:39:0x00d8, B:40:0x00df, B:62:0x014a, B:63:0x014d, B:31:0x00b7), top: B:87:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0164 A[Catch: Exception -> 0x0167, TRY_LEAVE, TryCatch #12 {Exception -> 0x0167, blocks: (B:70:0x015f, B:72:0x0164), top: B:94:0x015f }] */
    /* JADX WARN: Code duplicated, block: B:78:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0171 A[Catch: Exception -> 0x0174, TRY_LEAVE, TryCatch #5 {Exception -> 0x0174, blocks: (B:77:0x016c, B:79:0x0171), top: B:88:0x016c }] */
    /* JADX WARN: Code duplicated, block: B:88:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.io.BufferedInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v0, types: [int] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected static String copyFileToWeiboTem(Context context, Uri uri, int i) throws Throwable {
        ?? r13;
        FileOutputStream fileOutputStream;
        Cursor cursorQuery;
        Cursor cursor;
        String string;
        File file;
        byte[] bArr;
        ?? r0 = 0;
        try {
            try {
                String packageName = b.aS(context).getPackageName();
                if (TextUtils.isEmpty(packageName)) {
                    packageName = "com.sina.weibo";
                }
                String str = "/Android/data/" + packageName + "/files/.composerTem/";
                new File(Environment.getExternalStorageDirectory().getAbsolutePath() + str).mkdirs();
                Calendar calendar = Calendar.getInstance();
                try {
                    try {
                        try {
                            if (uri.getScheme().equals("file")) {
                                string = calendar.getTimeInMillis() + uri.getLastPathSegment();
                                cursorQuery = null;
                            } else {
                                cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                                if (cursorQuery != null) {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                                        } else {
                                            string = null;
                                        }
                                    } catch (Exception e) {
                                        cursor = cursorQuery;
                                        e = e;
                                        try {
                                            Log.v("weibo sdk rename", e.toString());
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            string = null;
                                        } catch (Throwable th) {
                                            th = th;
                                            cursorQuery = cursor;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    string = null;
                                }
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            while (true) {
                                int i2 = uri.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            cursor = null;
                        } catch (Throwable th3) {
                            th = th3;
                            cursorQuery = null;
                        }
                        bArr = new byte[1444];
                        String path = file.getPath();
                        try {
                            uri.close();
                            fileOutputStream.close();
                        } catch (Exception unused) {
                        }
                        return path;
                    } catch (Exception e3) {
                        e = e3;
                        Log.v("weibo sdk copy", e.toString());
                        if (uri != 0) {
                            try {
                                uri.close();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } catch (Exception unused2) {
                                return null;
                            }
                        } else if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        return null;
                    }
                    file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + str + string);
                    if (file.exists()) {
                        file.delete();
                    }
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e4) {
                    e = e4;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    i = 0;
                    r0 = uri;
                    r13 = i;
                    if (r0 != 0) {
                        try {
                            r0.close();
                            if (r13 != 0) {
                                r13.close();
                            }
                        } catch (Exception unused3) {
                            throw th;
                        }
                    } else if (r13 != 0) {
                        r13.close();
                    }
                    throw th;
                }
                if (TextUtils.isEmpty(string)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Calendar.getInstance().getTimeInMillis());
                    sb.append(i == 0 ? "_sdk_temp.mp4" : "_sdk_temp.jpg");
                    string = sb.toString();
                }
                uri = new BufferedInputStream(new FileInputStream(context.getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor()));
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e5) {
            e = e5;
            uri = 0;
            fileOutputStream = null;
        } catch (Throwable th6) {
            th = th6;
            r13 = 0;
            if (r0 != 0) {
                r0.close();
                if (r13 != 0) {
                    r13.close();
                }
            } else if (r13 != 0) {
                r13.close();
            }
            throw th;
        }
    }
}
