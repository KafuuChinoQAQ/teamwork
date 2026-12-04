package com.sina.util.dnscache;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.model.album.r;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static final byte[] aVI = "8c551bee2bfc37b3".getBytes();

    public static String cl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strTrim = str.trim();
        String lowerCase = strTrim.toLowerCase();
        if (lowerCase.startsWith("http://")) {
            int iIndexOf = strTrim.indexOf("/", 8);
            if (iIndexOf > 7) {
                return strTrim.substring(7, iIndexOf);
            }
            return strTrim.substring(7);
        }
        if (!lowerCase.startsWith("https://")) {
            return strTrim.indexOf("/", 1) > 1 ? strTrim.substring(0, strTrim.indexOf("/", 1)) : strTrim;
        }
        int iIndexOf2 = strTrim.indexOf("/", 9);
        if (iIndexOf2 > 8) {
            return strTrim.substring(8, iIndexOf2);
        }
        return strTrim.substring(8);
    }

    public static String f(String str, String str2, String str3) {
        if (str == null) {
            com.ximalaya.ting.android.xmutil.d.d(r.REC_REASON_TYPE_TAG, "URL NULL");
        }
        if (str2 == null) {
            com.ximalaya.ting.android.xmutil.d.d(r.REC_REASON_TYPE_TAG, "host NULL");
        }
        if (str3 == null) {
            com.ximalaya.ting.android.xmutil.d.d(r.REC_REASON_TYPE_TAG, "ip NULL");
        }
        return (str == null || str2 == null || str3 == null) ? str : str.replaceFirst(str2, str3);
    }

    @SuppressLint({"SimpleDateFormat"})
    public static String E(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j));
    }

    public static String cm(String str) {
        return E(Long.valueOf(str).longValue());
    }

    public static void f(ArrayList<com.sina.util.dnscache.c.g> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        int size = arrayList2.size();
        com.sina.util.dnscache.c.g[] gVarArr = new com.sina.util.dnscache.c.g[size];
        Random random = new Random();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            gVarArr[i2] = (com.sina.util.dnscache.c.g) arrayList2.remove(random.nextInt(size - i2));
        }
        ListIterator<com.sina.util.dnscache.c.g> listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            listIterator.next();
            listIterator.set(gVarArr[i]);
            i++;
        }
    }

    public static boolean cn(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 7 || str.length() > 15) {
            return false;
        }
        return Pattern.compile("^((\\d|\\d\\d|[0-1]\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|[0-1]\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|[0-1]\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|[0-1]\\d\\d|2[0-4]\\d|25[0-5]))$").matcher(str).find();
    }

    public static String co(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return InetAddress.getByName(cp(str)).getHostAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String cp(String str) {
        if (str == null || str.trim().equals("")) {
            return "";
        }
        Matcher matcher = Pattern.compile("(?<=//|)((\\w)+\\.)+\\w+").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    private static Cipher f(byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, com.coloros.mcssdk.c.a.f2793b);
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, secretKeySpec);
            return cipher;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String cq(String str) throws Exception {
        byte[] bArr = new byte[0];
        try {
            return new String(f(aVI).doFinal(Base64.decode(str.getBytes(), 0)));
        } catch (Exception e) {
            throw e;
        }
    }

    public static List<String> cr(String str) {
        String[] strArrSplit;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }
}
