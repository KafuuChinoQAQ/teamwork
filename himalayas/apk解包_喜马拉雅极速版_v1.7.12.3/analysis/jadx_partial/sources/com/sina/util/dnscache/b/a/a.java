package com.sina.util.dnscache.b.a;

import android.text.TextUtils;
import com.sina.util.dnscache.c.e;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.sina.util.dnscache.b.d {
    public int FE;
    public String aWe;

    @Override // com.sina.util.dnscache.b.d
    public e cw(String str) {
        try {
            String strA = com.sina.util.dnscache.net.c.Aw().a(com.sina.util.dnscache.b.a.aVT + C0118a.cx(str), null, null);
            if (strA != null && !strA.equals("")) {
                String strCy = C0118a.cy(strA);
                e eVar = new e();
                String[] strArrSplit = strCy.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String[] strArrSplit2 = strArrSplit[0].split(";");
                String str2 = strArrSplit[1];
                eVar.aWU = strCy;
                eVar.domain = str;
                eVar.aWP = com.sina.util.dnscache.net.networktype.b.a.Az();
                eVar.aWQ = com.sina.util.dnscache.net.networktype.b.Ax().Ay();
                eVar.aWQ.replaceAll("\"", "");
                eVar.aWR = new e.a[0];
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < strArrSplit2.length; i++) {
                    if (com.sina.util.dnscache.net.a.Av().g(strArrSplit2[i], str, this.aWe)) {
                        e.a aVar = new e.a();
                        aVar.ip = strArrSplit2[i];
                        aVar.aWM = str2;
                        aVar.aWV = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        arrayList.add(aVar);
                    }
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                eVar.aWR = new e.a[arrayList.size()];
                arrayList.toArray(eVar.aWR);
                return eVar;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.sina.util.dnscache.b.d
    public boolean Au() {
        return com.sina.util.dnscache.b.a.aVQ;
    }

    /* JADX INFO: renamed from: com.sina.util.dnscache.b.a.a$a, reason: collision with other inner class name */
    static class C0118a {
        public static String cx(String str) {
            if (TextUtils.isEmpty(com.sina.util.dnscache.b.aVy) || TextUtils.isEmpty(com.sina.util.dnscache.b.aVz)) {
                return str;
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(com.sina.util.dnscache.b.aVz.getBytes("utf-8"), "DES");
                Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
                cipher.init(1, secretKeySpec);
                byte[] bArrDoFinal = cipher.doFinal(str.getBytes("utf-8"));
                com.ximalaya.ting.android.xmutil.d.i("TAG_NET", g(bArrDoFinal));
                return g(bArrDoFinal) + "&id=" + com.sina.util.dnscache.b.aVy;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }

        public static String cy(String str) {
            if (TextUtils.isEmpty(com.sina.util.dnscache.b.aVy) || TextUtils.isEmpty(com.sina.util.dnscache.b.aVz)) {
                return str;
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(com.sina.util.dnscache.b.aVz.getBytes("utf-8"), "DES");
                Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
                cipher.init(2, secretKeySpec);
                byte[] bArrDoFinal = cipher.doFinal(cz(str));
                com.ximalaya.ting.android.xmutil.d.i("TAG_NET", new String(bArrDoFinal));
                return new String(bArrDoFinal);
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }

        public static String g(byte[] bArr) {
            StringBuilder sb = new StringBuilder("");
            if (bArr == null || bArr.length <= 0) {
                return null;
            }
            for (byte b2 : bArr) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            return sb.toString();
        }

        public static byte[] cz(String str) {
            if (str == null || str.equals("")) {
                return null;
            }
            String upperCase = str.toUpperCase();
            int length = upperCase.length() / 2;
            char[] charArray = upperCase.toCharArray();
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (g(charArray[i2 + 1]) | (g(charArray[i2]) << 4));
            }
            return bArr;
        }

        private static byte g(char c) {
            return (byte) com.coloros.mcssdk.c.a.f.indexOf(c);
        }
    }

    @Override // com.sina.util.dnscache.b.d
    public int getPriority() {
        return this.FE;
    }
}
