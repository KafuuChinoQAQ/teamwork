package com.a.a.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f1032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1033b;
    private JSONObject c;

    public d(Context context, JSONObject jSONObject, boolean z) {
        this.f1033b = context;
        this.c = jSONObject;
        this.f1032a = z;
    }

    private String a(byte[] bArr) {
        String str = String.format("%016d", Long.valueOf(Math.abs(new SecureRandom().nextLong() % 10000000000000000L)));
        try {
            byte[] bArrA = com.a.a.b.a.b.a(str, bArr);
            byte[] bytes = str.getBytes("UTF-8");
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger("24907259431961377209480304447420314675278854956424737688244507998454379688588314890162679979323703303509240796245532111474023047392580178709435281576624542294613207523485034492914828565153172773053351891188090398210811384185501117117991603774176386409127476628856566065613009756131651597266262540467980974946876675842468600552312158771248419700603327630677244315755445967726919102965015263135288381740211593751262078285738436597133664401598420056690274760726854877181978220226448211936820860496708860964018593025172845041095854180953040116559241637133730839837036910305932797451786785855051024967644159284784940216337"), new BigInteger("65537")));
            if (rSAPublicKey == null) {
                throw new UnsupportedEncodingException();
            }
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWITHSHA-1ANDMGF1PADDING");
            cipher.init(1, rSAPublicKey);
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            return "{\"vs\":\"" + com.a.a.b.a.a.e(this.f1033b) + "\",\"ed\":\"" + com.a.a.b.a.a.b(bArrA) + "\",\"ek\":\"" + com.a.a.b.a.a.b(bArrDoFinal) + "\"}";
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private boolean c(JSONObject jSONObject, String str) throws Throwable {
        StringBuilder sb;
        String strA;
        String lowerCase = str.toLowerCase();
        try {
            byte[] bArrA = com.a.a.b.a.a.a(jSONObject.toString().getBytes("UTF-8"));
            if (bArrA == null || (strA = a(bArrA)) == null) {
                return false;
            }
            try {
                byte[] bytes = strA.getBytes("UTF-8");
                if (lowerCase.indexOf("https") >= 0) {
                    return false;
                }
                com.a.a.b.a.a.h();
                return c.c(str, bytes);
            } catch (UnsupportedEncodingException e) {
                e = e;
                sb = new StringBuilder("UnsupportedEncodingException:");
                sb.append(e.getMessage());
                com.a.a.b.a.a.h();
                return false;
            }
        } catch (UnsupportedEncodingException e2) {
            e = e2;
            sb = new StringBuilder("UnsupportedEncodingException:");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063 A[Catch: JSONException -> 0x0170, Exception -> 0x017a, TryCatch #1 {JSONException -> 0x0170, blocks: (B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d), top: B:73:0x0028, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0079 A[Catch: JSONException -> 0x0170, Exception -> 0x017a, TryCatch #1 {JSONException -> 0x0170, blocks: (B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d), top: B:73:0x0028, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007d A[Catch: JSONException -> 0x0170, Exception -> 0x017a, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0170, blocks: (B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d), top: B:73:0x0028, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:3:0x0002, B:6:0x000d, B:8:0x0019, B:10:0x001d, B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:36:0x008d, B:38:0x00a8, B:40:0x00b4, B:41:0x00c2, B:43:0x00cb, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d, B:67:0x0171), top: B:72:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:3:0x0002, B:6:0x000d, B:8:0x0019, B:10:0x001d, B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:36:0x008d, B:38:0x00a8, B:40:0x00b4, B:41:0x00c2, B:43:0x00cb, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d, B:67:0x0171), top: B:72:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb A[Catch: Exception -> 0x017a, TRY_LEAVE, TryCatch #0 {Exception -> 0x017a, blocks: (B:3:0x0002, B:6:0x000d, B:8:0x0019, B:10:0x001d, B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:36:0x008d, B:38:0x00a8, B:40:0x00b4, B:41:0x00c2, B:43:0x00cb, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d, B:67:0x0171), top: B:72:0x0002, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4 A[Catch: JSONException -> 0x0170, Exception -> 0x017a, TRY_ENTER, TryCatch #1 {JSONException -> 0x0170, blocks: (B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d), top: B:73:0x0028, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2 A[Catch: JSONException -> 0x0170, Exception -> 0x017a, TryCatch #1 {JSONException -> 0x0170, blocks: (B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d), top: B:73:0x0028, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0123 A[Catch: JSONException -> 0x0170, Exception -> 0x017a, TryCatch #1 {JSONException -> 0x0170, blocks: (B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d), top: B:73:0x0028, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0127 A[Catch: JSONException -> 0x0170, Exception -> 0x017a, TryCatch #1 {JSONException -> 0x0170, blocks: (B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d), top: B:73:0x0028, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x012b A[Catch: JSONException -> 0x0170, Exception -> 0x017a, TryCatch #1 {JSONException -> 0x0170, blocks: (B:11:0x0028, B:14:0x0031, B:16:0x003a, B:18:0x0040, B:24:0x005d, B:27:0x0063, B:28:0x0066, B:29:0x006f, B:31:0x0073, B:33:0x0079, B:35:0x007d, B:45:0x00d4, B:47:0x00e2, B:49:0x00ea, B:51:0x00f0, B:53:0x0123, B:54:0x0127, B:55:0x012b, B:57:0x0133, B:59:0x013b, B:61:0x0141, B:19:0x0046, B:20:0x004d), top: B:73:0x0028, outer: #0 }] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        JSONArray jSONArray;
        JSONObject jSONObject;
        boolean z;
        JSONArray jSONArray2;
        int length;
        SharedPreferences sharedPreferencesC;
        JSONObject jSONObject2;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        try {
            if (this.c.getString("type") == null) {
                return;
            }
            Context context = this.f1033b;
            JSONObject jSONObject3 = this.c;
            boolean z2 = this.f1032a;
            Object objA = com.a.a.a.a.a.a(context);
            if (objA == null) {
                com.a.a.b.a.a.h();
                return;
            }
            JSONObject jSONObjectD = com.a.a.b.a.c.D(context, "cached");
            JSONObject jSONObject4 = new JSONObject();
            try {
                String string = jSONObject3.getString("type");
                if (string == null) {
                    return;
                }
                jSONObject3.remove("type");
                if (jSONObjectD != null) {
                    if (jSONObjectD.isNull(string)) {
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = jSONObjectD.getJSONArray(string);
                        jSONObject = jSONObjectD;
                        z = false;
                    }
                    if (!z2 && z) {
                        com.a.a.b.a.a.h();
                        return;
                    }
                    if (!z2) {
                        jSONArray.put(jSONObject3);
                    }
                    jSONArray2 = new JSONArray();
                    length = jSONArray.length();
                    for (int i = 0; i <= length - 1; i++) {
                        jSONObject2 = jSONArray.getJSONObject(i);
                        if (jSONObject2.has(com.ximalaya.ting.android.host.manager.a.b.TAG)) {
                            jSONArray4 = jSONObject2.getJSONArray(com.ximalaya.ting.android.host.manager.a.b.TAG);
                            if (jSONArray4 == null && jSONArray4.length() > 0) {
                                String[] strArrSplit = jSONArray4.getString(jSONArray4.length() - 1).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                if (((System.currentTimeMillis() / 1000) - com.a.a.b.a.a.a(strArrSplit[1])) - Long.parseLong(strArrSplit[2]) < com.a.a.b.a.a.Ac().longValue()) {
                                    jSONArray2.put(jSONObject2);
                                } else {
                                    com.a.a.b.a.a.h();
                                }
                            }
                        } else if (!jSONObject2.has("e") && (jSONArray3 = jSONObject2.getJSONArray("e")) != null && jSONArray3.length() > 0) {
                            if ((System.currentTimeMillis() / 1000) - com.a.a.b.a.a.a(jSONArray3.getString(jSONArray3.length() - 1).split(Constants.ACCEPT_TIME_SEPARATOR_SP)[2]) < com.a.a.b.a.a.Ac().longValue()) {
                                jSONArray2.put(jSONObject2);
                            } else {
                                com.a.a.b.a.a.h();
                            }
                        }
                    }
                    if (jSONArray2.length() <= 0) {
                        com.a.a.b.a.a.h();
                        return;
                    }
                    jSONObject.remove(string);
                    jSONObject.put(string, jSONArray2);
                    jSONObject4.put("g", objA);
                    jSONObject4.put(com.umeng.commonsdk.proguard.e.ap, jSONArray2);
                    new StringBuilder("message=").append(jSONObject4.toString());
                    com.a.a.b.a.a.h();
                    if (c(jSONObject4, com.a.a.b.a.a.i())) {
                        com.a.a.b.a.c.a(context, jSONObject, "cached");
                        com.a.a.b.a.a.h();
                        return;
                    }
                    sharedPreferencesC = com.a.a.b.a.c.C(context, "flag");
                    if (com.a.a.b.a.a.f(context)) {
                        SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
                        editorEdit.putString("rom_version", Build.DISPLAY);
                        editorEdit.commit();
                    }
                    com.a.a.b.a.c.c(context, "cached");
                    com.a.a.b.a.a.h();
                }
                jSONObjectD = new JSONObject();
                jSONArray = new JSONArray();
                jSONObject = jSONObjectD;
                z = true;
                if (!z2) {
                }
                if (!z2) {
                    jSONArray.put(jSONObject3);
                }
                jSONArray2 = new JSONArray();
                length = jSONArray.length();
                while (i <= length - 1) {
                    jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2.has(com.ximalaya.ting.android.host.manager.a.b.TAG)) {
                        jSONArray4 = jSONObject2.getJSONArray(com.ximalaya.ting.android.host.manager.a.b.TAG);
                        if (jSONArray4 == null) {
                        }
                    } else if (!jSONObject2.has("e")) {
                    }
                }
                if (jSONArray2.length() <= 0) {
                    com.a.a.b.a.a.h();
                    return;
                }
                jSONObject.remove(string);
                jSONObject.put(string, jSONArray2);
                jSONObject4.put("g", objA);
                jSONObject4.put(com.umeng.commonsdk.proguard.e.ap, jSONArray2);
                new StringBuilder("message=").append(jSONObject4.toString());
                com.a.a.b.a.a.h();
                if (c(jSONObject4, com.a.a.b.a.a.i())) {
                    com.a.a.b.a.c.a(context, jSONObject, "cached");
                    com.a.a.b.a.a.h();
                    return;
                }
                sharedPreferencesC = com.a.a.b.a.c.C(context, "flag");
                if (com.a.a.b.a.a.f(context)) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferencesC.edit();
                    editorEdit2.putString("rom_version", Build.DISPLAY);
                    editorEdit2.commit();
                }
                com.a.a.b.a.c.c(context, "cached");
                com.a.a.b.a.a.h();
            } catch (JSONException e) {
                e.printStackTrace();
                com.a.a.b.a.c.c(context, "cached");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            com.a.a.b.a.c.c(this.f1033b, "cached");
        }
    }
}
