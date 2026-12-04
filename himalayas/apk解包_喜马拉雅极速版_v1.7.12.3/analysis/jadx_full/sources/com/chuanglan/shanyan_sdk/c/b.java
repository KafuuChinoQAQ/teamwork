package com.chuanglan.shanyan_sdk.c;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static String a(String str) {
        if (f.a(str)) {
            return "";
        }
        try {
            String str2 = "";
            for (byte b2 : MessageDigest.getInstance("MD5").digest(str.getBytes())) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    hexString = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + hexString;
                }
                str2 = str2 + hexString;
            }
            return str2;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String a(String str, String str2) {
        String strA;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("UTF-8"), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            strA = h.a(mac.doFinal(str.getBytes("UTF-8")));
        } catch (Exception e) {
            e.printStackTrace();
            strA = null;
        }
        if (strA != null) {
            return new String(strA);
        }
        return null;
    }

    public static byte[] a(byte[] bArr, String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance(com.coloros.mcssdk.c.a.f2792a);
            cipher.init(1, new SecretKeySpec(str.getBytes(), com.coloros.mcssdk.c.a.f2793b), new IvParameterSpec(str2.getBytes()));
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static JSONArray b(List<com.chuanglan.shanyan_sdk.e.n> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            com.chuanglan.shanyan_sdk.e.n nVar = list.get(i);
            JSONArray jSONArray2 = new JSONArray();
            try {
                jSONArray2.put(nVar.f2461a);
                jSONArray2.put(nVar.f2462b);
                jSONArray2.put(nVar.c);
                jSONArray2.put(nVar.d);
                jSONArray2.put(nVar.e);
                jSONArray2.put(nVar.f);
                jSONArray2.put(nVar.g);
                jSONArray2.put(nVar.h);
                jSONArray.put(jSONArray2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0020 -> B:62:0x0036). Please report as a decompilation issue!!! */
    public static byte[] b(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? A = f.a(str);
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                if (A != 0) {
                    return null;
                }
                try {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                gZIPOutputStream.write(str.getBytes("utf-8"));
                                gZIPOutputStream.close();
                                A = byteArrayOutputStream;
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                A = byteArrayOutputStream;
                                if (gZIPOutputStream != null) {
                                    gZIPOutputStream.close();
                                    A = byteArrayOutputStream;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            gZIPOutputStream = null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        byteArrayOutputStream = null;
                        gZIPOutputStream = null;
                    }
                    try {
                        return A.toByteArray();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        return null;
                    } finally {
                        if (A != 0) {
                            try {
                                A.flush();
                                A.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (gZIPOutputStream2 != null) {
                        try {
                            gZIPOutputStream2.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e7) {
                e7.printStackTrace();
                A = A;
            }
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
        }
    }

    public static String c(Map<String, Object> map, String str) {
        TreeSet<String> treeSet = new TreeSet(map.keySet());
        StringBuilder sb = new StringBuilder();
        for (String str2 : treeSet) {
            if (!str2.equals("sign")) {
                sb.append(str2);
                sb.append(map.get(str2));
            }
        }
        return a(sb.toString(), str);
    }

    public static String d(Map<String, Object> map, String str) {
        TreeSet<String> treeSet = new TreeSet(map.keySet());
        StringBuilder sb = new StringBuilder();
        for (String str2 : treeSet) {
            if (!str2.equals("sign")) {
                sb.append(map.get(str2));
            }
        }
        return a(sb.toString(), str);
    }

    public static JSONArray s(List<com.chuanglan.shanyan_sdk.e.m> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            com.chuanglan.shanyan_sdk.e.m mVar = list.get(i);
            JSONArray jSONArray2 = new JSONArray();
            try {
                jSONArray2.put(mVar.f2459a);
                jSONArray2.put(mVar.f2460b);
                jSONArray2.put(mVar.c);
                jSONArray2.put(mVar.d);
                jSONArray2.put(mVar.e);
                jSONArray2.put(mVar.f);
                jSONArray2.put(mVar.g);
                jSONArray2.put(mVar.h);
                jSONArray2.put(mVar.i);
                jSONArray2.put(mVar.j);
                jSONArray2.put(mVar.k);
                jSONArray2.put(mVar.l);
                jSONArray2.put(mVar.m);
                jSONArray2.put(mVar.n);
                jSONArray2.put(String.valueOf(mVar.o));
                jSONArray2.put(String.valueOf(mVar.p));
                jSONArray2.put(mVar.q);
                jSONArray2.put(mVar.r);
                jSONArray2.put(mVar.s);
                jSONArray2.put(mVar.t);
                jSONArray2.put(mVar.u);
                jSONArray2.put(String.valueOf(mVar.v));
                jSONArray2.put(mVar.w);
                jSONArray.put(jSONArray2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONArray;
    }
}
