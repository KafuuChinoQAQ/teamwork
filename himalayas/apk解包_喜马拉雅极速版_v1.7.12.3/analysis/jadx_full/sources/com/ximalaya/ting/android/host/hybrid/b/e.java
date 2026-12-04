package com.ximalaya.ting.android.host.hybrid.b;

import com.coloros.mcssdk.mode.Message;
import com.umeng.commonsdk.proguard.ap;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.lite.main.model.album.h;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static String D(File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[Message.MESSAGE_BASE];
            while (true) {
                int i = fileInputStream.read(bArr, 0, bArr.length);
                if (i != -1) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    return m(messageDigest.digest());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String m(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            sb.append(k(b2));
        }
        return sb.toString();
    }

    private static String k(byte b2) {
        String[] strArr = {com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "1", "2", Event.VALUE_TYPE_SOURCE_MODULE, "4", "5", "6", "7", "8", "9", com.umeng.commonsdk.proguard.e.al, com.ximalaya.ting.android.host.manager.a.b.TAG, h.HAS_NEW_FOCUS_AB, com.umeng.commonsdk.proguard.e.am, "e", "f"};
        int i = b2;
        if (b2 < 0) {
            i = b2 + ap.f4087a;
        }
        return strArr[i >> 4] + strArr[i & 15];
    }
}
