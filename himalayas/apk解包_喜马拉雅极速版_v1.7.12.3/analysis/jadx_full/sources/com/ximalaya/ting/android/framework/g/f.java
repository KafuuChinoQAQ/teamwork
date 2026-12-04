package com.ximalaya.ting.android.framework.g;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static final File DEVICE_ROOT = new File("/");
    private static HashMap<String, b> sCache = new HashMap<>();
    private b bwl;

    interface b {
        File e(Uri uri);
    }

    private f() {
    }

    public static f Ku() {
        return a.bwm;
    }

    private static class a {
        private static f bwm = new f();
    }

    public String e(Context context, Uri uri) {
        if (this.bwl == null) {
            this.bwl = af(context, "com.ximalaya.ting.lite.fileprovider");
        }
        b bVar = this.bwl;
        if (bVar != null) {
            return bVar.e(uri).getAbsolutePath();
        }
        return uri.getPath();
    }

    static class c implements b {
        private final String GF;
        private final HashMap<String, File> GG = new HashMap<>();

        c(String str) {
            this.GF = str;
        }

        void c(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.GG.put(str, file.getCanonicalFile());
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e);
            }
        }

        @Override // com.ximalaya.ting.android.framework.g.f.b
        public File e(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.GG.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }
    }

    private static b af(Context context, String str) {
        b bVarAg;
        synchronized (sCache) {
            b bVar = sCache.get(str);
            if (bVar == null) {
                try {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Log.e("ContentUriToFileManager", "parsePathStrategy start " + jCurrentTimeMillis);
                        bVarAg = ag(context, str);
                        Log.e("ContentUriToFileManager", "parsePathStrategy end " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        sCache.put(str, bVarAg);
                    } catch (XmlPullParserException e) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                    }
                } catch (IOException e2) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                }
            } else {
                bVarAg = bVar;
            }
        }
        return bVarAg;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static b ag(Context context, String str) throws XmlPullParserException, IOException {
        c cVar = new c(str);
        XmlResourceParser xmlResourceParserLoadXmlMetaData = context.getPackageManager().resolveContentProvider(str, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT).loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData == null) {
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        while (true) {
            int next = xmlResourceParserLoadXmlMetaData.next();
            if (next == 1) {
                return cVar;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                File externalStorageDirectory = null;
                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    externalStorageDirectory = DEVICE_ROOT;
                } else if ("files-path".equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] fileArrN = android.support.v4.content.a.n(context, null);
                    if (fileArrN.length > 0) {
                        externalStorageDirectory = fileArrN[0];
                    }
                } else if ("external-cache-path".equals(name)) {
                    File[] fileArrM = android.support.v4.content.a.M(context);
                    if (fileArrM.length > 0) {
                        externalStorageDirectory = fileArrM[0];
                    }
                } else if (Build.VERSION.SDK_INT >= 21 && "external-media-path".equals(name)) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    if (externalMediaDirs.length > 0) {
                        externalStorageDirectory = externalMediaDirs[0];
                    }
                }
                if (externalStorageDirectory != null) {
                    cVar.c(attributeValue, buildPath(externalStorageDirectory, attributeValue2));
                }
            }
        }
    }

    private static File buildPath(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }
}
