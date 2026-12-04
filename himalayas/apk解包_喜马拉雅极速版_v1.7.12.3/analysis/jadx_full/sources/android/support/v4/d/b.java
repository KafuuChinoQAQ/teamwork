package android.support.v4.d;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.support.v4.a.h;
import android.support.v4.f.g;
import android.support.v4.f.l;
import android.support.v4.f.m;
import com.tencent.smtt.sdk.TbsListener;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final g<String, Typeface> Ho = new g<>(16);
    private static final android.support.v4.d.c Kb = new android.support.v4.d.c("fonts", 10, VivoPushException.REASON_CODE_ACCESS);
    private static final Object vE = new Object();
    private static final m<String, ArrayList<android.support.v4.d.c.a<c>>> Kc = new m<>();
    private static final Comparator<byte[]> Kd = new Comparator<byte[]>() { // from class: android.support.v4.d.b.4
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            if (bArr.length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            for (int i = 0; i < bArr.length; i++) {
                if (bArr[i] != bArr2[i]) {
                    return bArr[i] - bArr2[i];
                }
            }
            return 0;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static c a(Context context, android.support.v4.d.a aVar, int i) {
        try {
            a aVarA = a(context, (CancellationSignal) null, aVar);
            if (aVarA.getStatusCode() == 0) {
                Typeface typefaceA = android.support.v4.a.c.a(context, null, aVarA.ho(), i);
                return new c(typefaceA, typefaceA != null ? 0 : -3);
            }
            return new c(null, aVarA.getStatusCode() == 1 ? -2 : -3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new c(null, -1);
        }
    }

    private static final class c {
        final int Kk;
        final Typeface sN;

        c(Typeface typeface, int i) {
            this.sN = typeface;
            this.Kk = i;
        }
    }

    public static Typeface a(final Context context, final android.support.v4.d.a aVar, final android.support.v4.content.a.b.a aVar2, final Handler handler, boolean z, int i, final int i2) {
        final String str = aVar.getIdentifier() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2;
        Typeface typeface = Ho.get(str);
        if (typeface != null) {
            if (aVar2 != null) {
                aVar2.d(typeface);
            }
            return typeface;
        }
        if (z && i == -1) {
            c cVarA = a(context, aVar, i2);
            if (aVar2 != null) {
                if (cVarA.Kk == 0) {
                    aVar2.a(cVarA.sN, handler);
                } else {
                    aVar2.a(cVarA.Kk, handler);
                }
            }
            return cVarA.sN;
        }
        Callable<c> callable = new Callable<c>() { // from class: android.support.v4.d.b.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: hn, reason: merged with bridge method [inline-methods] */
            public c call() throws Exception {
                c cVarA2 = b.a(context, aVar, i2);
                if (cVarA2.sN != null) {
                    b.Ho.put(str, cVarA2.sN);
                }
                return cVarA2;
            }
        };
        if (z) {
            try {
                return ((c) Kb.a(callable, i)).sN;
            } catch (InterruptedException unused) {
                return null;
            }
        }
        android.support.v4.d.c.a<c> aVar3 = aVar2 == null ? null : new android.support.v4.d.c.a<c>() { // from class: android.support.v4.d.b.2
            @Override // android.support.v4.d.c.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void ao(c cVar) {
                if (cVar == null) {
                    aVar2.a(1, handler);
                } else if (cVar.Kk == 0) {
                    aVar2.a(cVar.sN, handler);
                } else {
                    aVar2.a(cVar.Kk, handler);
                }
            }
        };
        synchronized (vE) {
            if (Kc.containsKey(str)) {
                if (aVar3 != null) {
                    Kc.get(str).add(aVar3);
                }
                return null;
            }
            if (aVar3 != null) {
                ArrayList<android.support.v4.d.c.a<c>> arrayList = new ArrayList<>();
                arrayList.add(aVar3);
                Kc.put(str, arrayList);
            }
            Kb.a(callable, new android.support.v4.d.c.a<c>() { // from class: android.support.v4.d.b.3
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // android.support.v4.d.c.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void ao(c cVar) {
                    synchronized (b.vE) {
                        ArrayList arrayList2 = (ArrayList) b.Kc.get(str);
                        if (arrayList2 == null) {
                            return;
                        }
                        b.Kc.remove(str);
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            ((android.support.v4.d.c.a) arrayList2.get(i3)).ao(cVar);
                        }
                    }
                }
            });
            return null;
        }
    }

    /* JADX INFO: renamed from: android.support.v4.d.b$b, reason: collision with other inner class name */
    public static class C0016b {
        private final int GZ;
        private final boolean Ha;
        private final int JU;
        private final Uri Ki;
        private final int Kj;

        public C0016b(Uri uri, int i, int i2, boolean z, int i3) {
            this.Ki = (Uri) l.as(uri);
            this.Kj = i;
            this.GZ = i2;
            this.Ha = z;
            this.JU = i3;
        }

        public Uri getUri() {
            return this.Ki;
        }

        public int getTtcIndex() {
            return this.Kj;
        }

        public int getWeight() {
            return this.GZ;
        }

        public boolean isItalic() {
            return this.Ha;
        }

        public int getResultCode() {
            return this.JU;
        }
    }

    public static class a {
        private final C0016b[] Kh;
        private final int mStatusCode;

        public a(int i, C0016b[] c0016bArr) {
            this.mStatusCode = i;
            this.Kh = c0016bArr;
        }

        public int getStatusCode() {
            return this.mStatusCode;
        }

        public C0016b[] ho() {
            return this.Kh;
        }
    }

    public static Map<Uri, ByteBuffer> a(Context context, C0016b[] c0016bArr, CancellationSignal cancellationSignal) {
        HashMap map = new HashMap();
        for (C0016b c0016b : c0016bArr) {
            if (c0016b.getResultCode() == 0) {
                Uri uri = c0016b.getUri();
                if (!map.containsKey(uri)) {
                    map.put(uri, h.a(context, cancellationSignal, uri));
                }
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public static a a(Context context, CancellationSignal cancellationSignal, android.support.v4.d.a aVar) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfoA = a(context.getPackageManager(), aVar, context.getResources());
        if (providerInfoA == null) {
            return new a(1, null);
        }
        return new a(0, a(context, aVar, providerInfoA.authority, cancellationSignal));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static ProviderInfo a(PackageManager packageManager, android.support.v4.d.a aVar, Resources resources) throws PackageManager.NameNotFoundException {
        String providerAuthority = aVar.getProviderAuthority();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(providerAuthority, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + providerAuthority);
        }
        if (!providerInfoResolveContentProvider.packageName.equals(aVar.getProviderPackage())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + providerAuthority + ", but package was not " + aVar.getProviderPackage());
        }
        List<byte[]> listA = a(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
        Collections.sort(listA, Kd);
        List<List<byte[]>> listA2 = a(aVar, resources);
        for (int i = 0; i < listA2.size(); i++) {
            ArrayList arrayList = new ArrayList(listA2.get(i));
            Collections.sort(arrayList, Kd);
            if (b(listA, arrayList)) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }

    private static List<List<byte[]>> a(android.support.v4.d.a aVar, Resources resources) {
        if (aVar.getCertificates() != null) {
            return aVar.getCertificates();
        }
        return android.support.v4.content.a.a.a(resources, aVar.hj());
    }

    private static boolean b(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static List<byte[]> a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static C0016b[] a(Context context, android.support.v4.d.a aVar, String str, CancellationSignal cancellationSignal) {
        Uri uriWithAppendedId;
        ArrayList arrayList = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        Cursor cursorQuery = null;
        try {
            if (Build.VERSION.SDK_INT > 16) {
                cursorQuery = context.getContentResolver().query(uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{aVar.getQuery()}, null, cancellationSignal);
            } else {
                cursorQuery = context.getContentResolver().query(uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{aVar.getQuery()}, null);
            }
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    int i = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                    int i2 = columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0;
                    if (columnIndex3 == -1) {
                        uriWithAppendedId = ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2));
                    } else {
                        uriWithAppendedId = ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3));
                    }
                    arrayList2.add(new C0016b(uriWithAppendedId, i2, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : TbsListener.ErrorCode.INFO_CODE_BASE, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            return (C0016b[]) arrayList.toArray(new C0016b[0]);
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }
}
