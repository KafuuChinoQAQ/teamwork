package com.ximalaya.ting.android.downloadservice;

import android.content.ContentValues;
import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static String ac(Context context, String str) {
        String str2;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            str2 = Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context.getPackageName() + "/files/download";
        } else {
            str2 = context.getFilesDir().getPath() + "/download";
        }
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str2 + File.separator + str;
    }

    public static boolean b(Track track) {
        return (track.getAlbum() == null || track.getAnnouncer() == null || track.getAlbum().getAlbumId() == 0 || track.getAnnouncer().getAnnouncerId() == 0 || TextUtils.isEmpty(track.getAlbum().getAlbumTitle())) ? false : true;
    }

    public static int c(Track track) {
        Track trackAo = com.ximalaya.ting.android.downloadservice.a.c.ao(track.getDataId());
        if (trackAo != null) {
            if (!b(trackAo)) {
                return com.ximalaya.ting.android.downloadservice.a.c.i(track);
            }
            return com.ximalaya.ting.android.downloadservice.a.c.a(track, e(track));
        }
        return (int) com.ximalaya.ting.android.downloadservice.a.c.g(track);
    }

    public static int d(Track track) {
        return com.ximalaya.ting.android.downloadservice.a.c.a(track, e(track));
    }

    private static ContentValues e(Track track) {
        ContentValues contentValues = new ContentValues();
        com.ximalaya.ting.android.downloadservice.a.e.b(track, contentValues);
        return contentValues;
    }

    private static String g(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static String eD(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return g(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(str.hashCode());
        }
    }

    public static int b(List<a> list, long j) {
        for (int i = 0; i < list.size(); i++) {
            if (j == list.get(i).getAlbum().getAlbumId()) {
                return i;
            }
        }
        return -1;
    }

    public static void f(Track track) {
        if (track == null || TextUtils.isEmpty(track.getDownloadedSaveFilePath())) {
            return;
        }
        File file = new File(track.getDownloadedSaveFilePath());
        if (file.exists() && file.isFile()) {
            file.delete();
        }
    }
}
