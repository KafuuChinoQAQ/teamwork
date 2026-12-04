package com.d.a;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class o extends g {
    private static final String[] bam = {"orientation"};

    o(Context context) {
        super(context);
    }

    @Override // com.d.a.g, com.d.a.z
    public boolean a(x xVar) {
        Uri uri = xVar.uri;
        return "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // com.d.a.g, com.d.a.z
    public z.a a(x xVar, int i) throws IOException {
        Bitmap thumbnail;
        ContentResolver contentResolver = this.context.getContentResolver();
        int iB = b(contentResolver, xVar.uri);
        String type = contentResolver.getType(xVar.uri);
        boolean z = type != null && type.startsWith("video/");
        if (xVar.BG()) {
            a aVarBe = be(xVar.bbn, xVar.bbo);
            if (!z && aVarBe == a.FULL) {
                return new z.a(null, d(xVar), u.d.DISK, iB);
            }
            long id = ContentUris.parseId(xVar.uri);
            BitmapFactory.Options optionsF = f(xVar);
            optionsF.inJustDecodeBounds = true;
            a(xVar.bbn, xVar.bbo, aVarBe.width, aVarBe.height, optionsF, xVar);
            if (z) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, aVarBe == a.FULL ? 1 : aVarBe.baq, optionsF);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, aVarBe.baq, optionsF);
            }
            if (thumbnail != null) {
                return new z.a(thumbnail, null, u.d.DISK, iB);
            }
        }
        return new z.a(null, d(xVar), u.d.DISK, iB);
    }

    static a be(int i, int i2) {
        if (i <= a.MICRO.width && i2 <= a.MICRO.height) {
            return a.MICRO;
        }
        if (i <= a.MINI.width && i2 <= a.MINI.height) {
            return a.MINI;
        }
        return a.FULL;
    }

    static int b(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, bam, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                return cursorQuery.getInt(0);
            }
            return 0;
        } catch (RuntimeException unused) {
            return 0;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    enum a {
        MICRO(3, 96, 96),
        MINI(1, WXMediaMessage.TITLE_LENGTH_LIMIT, 384),
        FULL(2, -1, -1);

        final int baq;
        final int height;
        final int width;

        a(int i, int i2, int i3) {
            this.baq = i;
            this.width = i2;
            this.height = i3;
        }
    }
}
