package com.bytedance.sdk.openadsdk.h;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<b> f2184b;
    public final a c;

    public i(c cVar, List<b> list, a aVar) {
        this.f2183a = cVar;
        this.f2184b = list;
        this.c = aVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static i a(InputStream inputStream) throws IOException, d {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, com.bytedance.sdk.openadsdk.h.g.d.f2179a));
        ArrayList arrayList = new ArrayList();
        c cVarA = null;
        while (true) {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                break;
            }
            String strTrim = line.trim();
            if (cVarA == null) {
                cVarA = c.a(strTrim);
            } else {
                arrayList.add(b.a(strTrim));
            }
        }
        if (cVarA == null) {
            throw new d("request line is null");
        }
        return new i(cVarA, arrayList, a.a(cVarA, arrayList));
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f2189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f2190b;
        final String c;

        private c(String str, String str2, String str3) {
            this.f2189a = str;
            this.f2190b = str2;
            this.c = str3;
        }

        static c a(String str) throws d {
            int iIndexOf = str.indexOf(32);
            if (iIndexOf == -1) {
                throw new d("request line format error, line: " + str);
            }
            int iLastIndexOf = str.lastIndexOf(32);
            if (iLastIndexOf <= iIndexOf) {
                throw new d("request line format error, line: " + str);
            }
            String strTrim = str.substring(0, iIndexOf).trim();
            String strTrim2 = str.substring(iIndexOf + 1, iLastIndexOf).trim();
            String strTrim3 = str.substring(iLastIndexOf + 1).trim();
            if (strTrim.length() == 0 || strTrim2.length() == 0 || strTrim3.length() == 0) {
                throw new d("request line format error, line: " + str);
            }
            return new c(strTrim, strTrim2, strTrim3);
        }

        public String toString() {
            return "RequestLine{method='" + this.f2189a + "', path='" + this.f2190b + "', version='" + this.c + "'}";
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2188b;

        public b(String str, String str2) {
            this.f2187a = str;
            this.f2188b = str2;
        }

        static b a(String str) throws d {
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
            if (iIndexOf == -1) {
                throw new d("request header format error, header: " + str);
            }
            String strTrim = str.substring(0, iIndexOf).trim();
            String strTrim2 = str.substring(iIndexOf + 1).trim();
            if (strTrim.length() == 0 || strTrim2.length() == 0) {
                throw new d("request header format error, header: " + str);
            }
            return new b(strTrim, strTrim2);
        }

        public String toString() {
            return "Header{name='" + this.f2187a + "', value='" + this.f2188b + "'}";
        }
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f2185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f2186b;
        final String c;
        final int d;
        final int e;
        final String f;
        final List<String> g;

        private a(int i, String str, String str2, int i2, int i3, String str3, List<String> list) {
            this.f2185a = i;
            this.f2186b = str;
            this.c = str2;
            this.d = i2;
            this.e = i3;
            this.f = str3;
            this.g = list;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        static a a(c cVar, List<b> list) throws d {
            String str;
            int i;
            int i2;
            int iIndexOf = cVar.f2190b.indexOf("?");
            if (iIndexOf == -1) {
                throw new d("path format error, path: " + cVar.f2190b);
            }
            ArrayList arrayList = new ArrayList();
            String str2 = null;
            String strDecode = null;
            String strDecode2 = null;
            int i3 = 0;
            for (String str3 : cVar.f2190b.substring(iIndexOf + 1).split("&")) {
                String[] strArrSplit = str3.split("=");
                if (strArrSplit.length == 2) {
                    if ("rk".equals(strArrSplit[0])) {
                        strDecode = Uri.decode(strArrSplit[1]);
                    } else if ("k".equals(strArrSplit[0])) {
                        strDecode2 = Uri.decode(strArrSplit[1]);
                    } else if (strArrSplit[0].startsWith("u")) {
                        arrayList.add(Uri.decode(strArrSplit[1]));
                    } else if ("f".equals(strArrSplit[0]) && com.bytedance.sdk.openadsdk.h.g.d.b(strArrSplit[1]) == 1) {
                        i3 = 1;
                    }
                }
            }
            if (TextUtils.isEmpty(strDecode) || TextUtils.isEmpty(strDecode2)) {
                throw new d("rawKey or key is empty, path: " + cVar.f2190b);
            }
            if (list != null) {
                int i4 = 0;
                int i5 = 0;
                for (b bVar : list) {
                    if (bVar != null && "Range".equalsIgnoreCase(bVar.f2187a)) {
                        int iIndexOf2 = bVar.f2188b.indexOf("=");
                        if (iIndexOf2 == -1) {
                            throw new d("Range format error, Range: " + bVar.f2188b);
                        }
                        if (!"bytes".equalsIgnoreCase(bVar.f2188b.substring(0, iIndexOf2).trim())) {
                            throw new d("Range format error, Range: " + bVar.f2188b);
                        }
                        String strSubstring = bVar.f2188b.substring(iIndexOf2 + 1);
                        if (strSubstring.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                            throw new d("Range format error, Range: " + bVar.f2188b);
                        }
                        int iIndexOf3 = strSubstring.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        if (iIndexOf3 == -1) {
                            throw new d("Range format error, Range: " + bVar.f2188b);
                        }
                        String strTrim = strSubstring.substring(0, iIndexOf3).trim();
                        String strTrim2 = strSubstring.substring(iIndexOf3 + 1).trim();
                        try {
                            if (strTrim.length() > 0) {
                                i4 = Integer.parseInt(strTrim);
                            }
                            if (strTrim2.length() > 0 && i4 > (i5 = Integer.parseInt(strTrim2))) {
                                throw new d("Range format error, Range: " + bVar.f2188b);
                            }
                            str2 = bVar.f2188b;
                        } catch (NumberFormatException unused) {
                            throw new d("Range format error, Range: " + bVar.f2188b);
                        }
                    }
                }
                i2 = i4;
                i = i5;
                str = str2;
            } else {
                str = null;
                i = 0;
                i2 = 0;
            }
            if (arrayList.isEmpty()) {
                throw new d("no url found: path: " + cVar.f2190b);
            }
            return new a(i3, strDecode, strDecode2, i2, i, str, arrayList);
        }

        public String toString() {
            return "Extra{flag=" + this.f2185a + ", rawKey='" + this.f2186b + "', key='" + this.c + "', from=" + this.d + ", to=" + this.e + ", urls=" + this.g + '}';
        }
    }

    static String a(String str, String str2, List<String> list) {
        StringBuilder sb = new StringBuilder(WXMediaMessage.TITLE_LENGTH_LIMIT);
        String strA = null;
        do {
            if (strA != null) {
                if (list.size() == 1) {
                    return null;
                }
                list.remove(list.size() - 1);
            }
            strA = a(sb, str, str2, list);
        } while (strA.length() > 3072);
        return strA;
    }

    private static String a(StringBuilder sb, String str, String str2, List<String> list) {
        sb.delete(0, sb.length());
        sb.append("rk");
        sb.append("=");
        sb.append(Uri.encode(str));
        sb.append("&");
        sb.append("k");
        sb.append("=");
        sb.append(Uri.encode(str2));
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append("&");
            sb.append("u");
            sb.append(i);
            sb.append("=");
            sb.append(Uri.encode(list.get(i)));
        }
        return sb.toString();
    }

    public String toString() {
        return "Request{requestLine=" + this.f2183a + ", headers=" + this.f2184b + ", extra=" + this.c + '}';
    }

    static final class d extends Exception {
        d(String str) {
            super(str);
        }
    }
}
