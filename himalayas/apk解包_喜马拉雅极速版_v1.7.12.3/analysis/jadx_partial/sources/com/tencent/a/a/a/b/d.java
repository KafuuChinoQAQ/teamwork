package com.tencent.a.a.a.b;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static byte[] m(InputStream inputStream) throws IOException {
        return c(inputStream, WXMediaMessage.THUMB_LENGTH_LIMIT);
    }

    public static byte[] c(InputStream inputStream, int i) throws IOException {
        if (i <= 0) {
            i = WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 > 0) {
                byteArrayOutputStream.write(bArr, 0, i2);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
