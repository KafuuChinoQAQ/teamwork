package com.ximalaya.ting.android.framework.g;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.v4.content.FileProvider;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static Uri fromFile(File file) {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (Build.VERSION.SDK_INT >= 24) {
            return e(myApplicationContext, file);
        }
        return Uri.fromFile(file);
    }

    public static Uri d(Context context, File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            return e(context, file);
        }
        return Uri.fromFile(file);
    }

    private static Uri e(Context context, File file) {
        return FileProvider.getUriForFile(context, "com.ximalaya.ting.lite.fileprovider", file);
    }

    public static void a(Context context, Intent intent, String str, File file, boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setDataAndType(d(context, file), str);
            intent.addFlags(1);
            if (z) {
                intent.addFlags(2);
                return;
            }
            return;
        }
        intent.setDataAndType(Uri.fromFile(file), str);
    }

    public static void l(Intent intent) {
        if (Build.VERSION.SDK_INT >= 24) {
            Uri uri = null;
            try {
                uri = (Uri) intent.getParcelableExtra("output");
            } catch (ClassCastException unused) {
            }
            if (uri != null) {
                intent.setClipData(ClipData.newRawUri("", uri));
                intent.addFlags(3);
            }
        }
    }

    public static Uri m(Uri uri) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                if (uri.getScheme() != null && uri.getScheme().contains("file") && uri.getPath() != null) {
                    return fromFile(new File(uri.getPath()));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return uri;
    }

    public static String n(Uri uri) {
        if (uri == null) {
            return null;
        }
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (uri.getScheme() != null && uri.getScheme().equalsIgnoreCase("content")) {
            if (Build.VERSION.SDK_INT >= 24 && uri.getHost().contains("com.ximalaya.ting.lite.fileprovider")) {
                return f.Ku().e(myApplicationContext, uri);
            }
            return f(myApplicationContext, uri);
        }
        return uri.getPath();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9, types: [android.database.Cursor] */
    @SuppressLint({"NewApi"})
    private static String f(Context context, Uri uri) throws Throwable {
        Cursor cursorQuery;
        String string;
        Cursor cursorQuery2;
        if ((Build.VERSION.SDK_INT >= 19) && DocumentsContract.isDocumentUri(context, uri)) {
            String[] strArr = {"_data"};
            try {
                try {
                    cursorQuery2 = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "_id=?", new String[]{DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR)[1]}, null);
                    if (cursorQuery2 != null) {
                        try {
                            int columnIndex = cursorQuery2.getColumnIndex(strArr[0]);
                            if (cursorQuery2.moveToFirst()) {
                                string = cursorQuery2.getString(columnIndex);
                            } else {
                                string = null;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                            }
                            string = null;
                        }
                    } else {
                        string = null;
                    }
                    if (cursorQuery2 != null) {
                        cursorQuery2.close();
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
                cursorQuery2 = null;
            } catch (Throwable th2) {
                th = th2;
                context = 0;
                if (context != 0) {
                    context.close();
                }
                throw th;
            }
        } else {
            try {
                try {
                    cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                    try {
                        if (cursorQuery == null) {
                            String path = uri.getPath();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return path;
                        }
                        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                        cursorQuery.moveToFirst();
                        string = cursorQuery.getString(columnIndexOrThrow);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        string = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (context != 0) {
                        context.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                cursorQuery = null;
            } catch (Throwable th4) {
                th = th4;
                context = 0;
                if (context != 0) {
                    context.close();
                }
                throw th;
            }
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }
}
