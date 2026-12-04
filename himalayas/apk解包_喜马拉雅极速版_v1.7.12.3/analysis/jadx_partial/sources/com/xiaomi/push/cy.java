package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class cy {

    public static class a extends cx {
        public a() {
            super(1);
        }

        @Override // com.xiaomi.push.cx
        public String a(Context context, String str, List<ar> list) {
            URL url;
            if (list == null) {
                url = new URL(str);
            } else {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (ar arVar : list) {
                    builderBuildUpon.appendQueryParameter(arVar.a(), arVar.b());
                }
                url = new URL(builderBuildUpon.toString());
            }
            return as.a(context, url);
        }
    }

    static int a(int i, int i2) {
        return (((i2 + 243) / 1448) * 132) + 1080 + i + i2;
    }

    static int a(int i, int i2, int i3) {
        return (((i2 + 200) / 1448) * 132) + Advertis.TYPE_VIDEO_AND_DANMU + i2 + i + i3;
    }

    private static int a(cx cxVar, String str, List<ar> list, String str2) {
        if (cxVar.a() == 1) {
            return a(str.length(), a(str2));
        }
        if (cxVar.a() != 2) {
            return -1;
        }
        return a(str.length(), a(list), a(str2));
    }

    static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    static int a(List<ar> list) {
        int length = 0;
        for (ar arVar : list) {
            if (!TextUtils.isEmpty(arVar.a())) {
                length += arVar.a().length();
            }
            if (!TextUtils.isEmpty(arVar.b())) {
                length += arVar.b().length();
            }
        }
        return length * 2;
    }

    public static String a(Context context, String str, List<ar> list) {
        return a(context, str, list, new a(), true);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009d A[Catch: MalformedURLException -> 0x00bc, TRY_ENTER, TryCatch #3 {MalformedURLException -> 0x00bc, blocks: (B:4:0x000f, B:6:0x0016, B:8:0x0020, B:11:0x0027, B:13:0x002d, B:14:0x0030, B:15:0x0035, B:17:0x003b, B:19:0x0044, B:21:0x004c, B:22:0x0050, B:25:0x0058, B:26:0x005c, B:29:0x0064, B:46:0x009d, B:48:0x00b3, B:34:0x0079, B:36:0x008a), top: B:61:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    public static String a(Context context, String str, List<ar> list, cx cxVar, boolean z) {
        cq cqVar;
        String strA;
        if (as.b(context)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                if (z) {
                    cq cqVarM178a = cu.a().m178a(str);
                    if (cqVarM178a != null) {
                        arrayList = cqVarM178a.a(str);
                    }
                    cqVar = cqVarM178a;
                } else {
                    cqVar = null;
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                String str2 = null;
                for (String str3 : arrayList) {
                    ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        if (!cxVar.m187a(context, str3, (List<ar>) arrayList2)) {
                            break;
                        }
                        strA = cxVar.a(context, str3, (List<ar>) arrayList2);
                        try {
                            if (TextUtils.isEmpty(strA)) {
                                if (cqVar != null) {
                                    strA = strA;
                                    try {
                                        cqVar.a(str3, System.currentTimeMillis() - jCurrentTimeMillis, a(cxVar, str3, arrayList2, strA), null);
                                    } catch (IOException e) {
                                        e = e;
                                        strA = strA;
                                        if (cqVar != null) {
                                            cqVar.a(str3, System.currentTimeMillis() - jCurrentTimeMillis, a(cxVar, str3, arrayList2, strA), e);
                                        }
                                        e.printStackTrace();
                                    }
                                } else {
                                    strA = strA;
                                }
                                str2 = strA;
                            } else {
                                if (cqVar == null) {
                                    return strA;
                                }
                                try {
                                    cqVar.a(str3, System.currentTimeMillis() - jCurrentTimeMillis, a(cxVar, str3, arrayList2, strA));
                                    return strA;
                                } catch (IOException e2) {
                                    e = e2;
                                }
                            }
                        } catch (IOException e3) {
                            e = e3;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        strA = str2;
                    }
                    if (cqVar != null) {
                        cqVar.a(str3, System.currentTimeMillis() - jCurrentTimeMillis, a(cxVar, str3, arrayList2, strA), e);
                    }
                    e.printStackTrace();
                    str2 = strA;
                }
                return str2;
            } catch (MalformedURLException e5) {
                e5.printStackTrace();
            }
        }
        return null;
    }
}
