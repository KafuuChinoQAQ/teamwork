package com.sina.weibo.sdk.b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class c {
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[PHI: r8
      0x004d: PHI (r8v8 android.database.Cursor) = (r8v7 android.database.Cursor), (r8v9 android.database.Cursor) binds: [B:26:0x004b, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.database.Cursor] */
    public static String b(Context context, Uri uri) throws Throwable {
        Cursor cursorQuery;
        if (uri == null || context == 0) {
            return null;
        }
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            try {
                try {
                    cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(columnIndexOrThrow);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return string;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (context != 0) {
                        context.close();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                context = 0;
                if (context != 0) {
                    context.close();
                }
                throw th;
            }
        } else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return null;
    }

    public static String t(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf < 0) {
            return "*/*";
        }
        String strSubstring = name.substring(iLastIndexOf, name.length());
        if (TextUtils.isEmpty(strSubstring) && strSubstring.length() < 2) {
            return "*/*";
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring.substring(1, strSubstring.length()).toLowerCase());
    }

    public static boolean c(Context context, Uri uri) {
        return t(new File(b(context, uri))).startsWith("image/");
    }

    public static boolean d(Context context, Uri uri) {
        return t(new File(b(context, uri))).startsWith("video/");
    }
}
