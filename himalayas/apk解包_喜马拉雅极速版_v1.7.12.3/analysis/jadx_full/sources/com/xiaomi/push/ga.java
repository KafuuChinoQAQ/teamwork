package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ga implements ge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4681a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<ga> f422a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String[] f423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4682b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String[] f424b;
    private String c;

    public ga(String str, String str2, String[] strArr, String[] strArr2) {
        this.f423a = null;
        this.f424b = null;
        this.f422a = null;
        this.f4681a = str;
        this.f4682b = str2;
        this.f423a = strArr;
        this.f424b = strArr2;
    }

    public ga(String str, String str2, String[] strArr, String[] strArr2, String str3, List<ga> list) {
        this.f423a = null;
        this.f424b = null;
        this.f422a = null;
        this.f4681a = str;
        this.f4682b = str2;
        this.f423a = strArr;
        this.f424b = strArr2;
        this.c = str3;
        this.f422a = list;
    }

    public static ga a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> setKeySet = bundle2.keySet();
        String[] strArr = new String[setKeySet.size()];
        String[] strArr2 = new String[setKeySet.size()];
        int i = 0;
        for (String str : setKeySet) {
            strArr[i] = str;
            strArr2[i] = bundle2.getString(str);
            i++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            ArrayList arrayList2 = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList2.add(a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new ga(string, string2, strArr, strArr2, string3, arrayList);
    }

    public static Parcelable[] a(List<ga> list) {
        return a((ga[]) list.toArray(new ga[list.size()]));
    }

    public static Parcelable[] a(ga[] gaVarArr) {
        if (gaVarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[gaVarArr.length];
        for (int i = 0; i < gaVarArr.length; i++) {
            parcelableArr[i] = gaVarArr[i].m326a();
        }
        return parcelableArr;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.f4681a);
        bundle.putString("ext_ns", this.f4682b);
        bundle.putString("ext_text", this.c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f423a;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f423a;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f424b[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<ga> list = this.f422a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", a(this.f422a));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Parcelable m326a() {
        return a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m327a() {
        return this.f4681a;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (this.f423a == null) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.f423a;
            if (i >= strArr.length) {
                return null;
            }
            if (str.equals(strArr[i])) {
                return this.f424b[i];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m328a(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = go.a(str);
        }
        this.c = str;
    }

    public String b() {
        return this.f4682b;
    }

    public String c() {
        return !TextUtils.isEmpty(this.c) ? go.b(this.c) : this.c;
    }

    @Override // com.xiaomi.push.ge
    public String d() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f4681a);
        if (!TextUtils.isEmpty(this.f4682b)) {
            sb.append(" ");
            sb.append("xmlns=");
            sb.append("\"");
            sb.append(this.f4682b);
            sb.append("\"");
        }
        String[] strArr = this.f423a;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f423a.length; i++) {
                if (!TextUtils.isEmpty(this.f424b[i])) {
                    sb.append(" ");
                    sb.append(this.f423a[i]);
                    sb.append("=\"");
                    sb.append(go.a(this.f424b[i]));
                    sb.append("\"");
                }
            }
        }
        if (TextUtils.isEmpty(this.c)) {
            List<ga> list = this.f422a;
            if (list == null || list.size() <= 0) {
                str = "/>";
            } else {
                sb.append(">");
                Iterator<ga> it = this.f422a.iterator();
                while (it.hasNext()) {
                    sb.append(it.next().d());
                }
            }
            sb.append(str);
            return sb.toString();
        }
        sb.append(">");
        sb.append(this.c);
        sb.append("</");
        sb.append(this.f4681a);
        str = ">";
        sb.append(str);
        return sb.toString();
    }

    public String toString() {
        return d();
    }
}
