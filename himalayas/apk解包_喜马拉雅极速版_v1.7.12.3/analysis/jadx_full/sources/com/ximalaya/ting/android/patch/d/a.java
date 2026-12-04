package com.ximalaya.ting.android.patch.d;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void a(InputStream inputStream, long j, File file, File file2) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
        dataInputStream.readLong();
        long j2 = dataInputStream.readLong();
        long j3 = dataInputStream.readLong();
        int i = (int) dataInputStream.readLong();
        FileInputStream fileInputStream = new FileInputStream(file2);
        fileInputStream.skip(j2 + 32);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(fileInputStream);
        FileInputStream fileInputStream2 = new FileInputStream(file2);
        fileInputStream2.skip(j3 + j2 + 32);
        GZIPInputStream gZIPInputStream2 = new GZIPInputStream(fileInputStream2);
        int i2 = (int) j;
        byte[] bArr = new byte[i2 + 1];
        b.b(inputStream, bArr, 0, i2);
        inputStream.close();
        byte[] bArr2 = new byte[i + 1];
        int[] iArr = new int[3];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            for (int i5 = 0; i5 <= 2; i5++) {
                iArr[i5] = dataInputStream.readInt();
            }
            if (iArr[0] + i3 > i) {
                System.err.println("Corrupt patch\n");
                return;
            }
            if (!b.b(gZIPInputStream, bArr2, i3, iArr[0])) {
                System.err.println("error reading from extraIn");
                return;
            }
            for (int i6 = 0; i6 < iArr[0]; i6++) {
                int i7 = i4 + i6;
                if (i7 >= 0 && i7 < i2) {
                    int i8 = i3 + i6;
                    bArr2[i8] = (byte) (bArr2[i8] + bArr[i7]);
                }
            }
            int i9 = i3 + iArr[0];
            int i10 = i4 + iArr[0];
            if (iArr[1] + i9 > i) {
                System.err.println("Corrupt patch");
                return;
            } else if (!b.b(gZIPInputStream2, bArr2, i9, iArr[1])) {
                System.err.println("error reading from extraIn");
                return;
            } else {
                i3 = i9 + iArr[1];
                i4 = i10 + iArr[2];
            }
        }
        gZIPInputStream.close();
        gZIPInputStream2.close();
        dataInputStream.close();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(bArr2, 0, bArr2.length - 1);
        fileOutputStream.close();
    }

    public static void a(File file, File file2, File file3) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file3));
        dataInputStream.readLong();
        long j = dataInputStream.readLong();
        long j2 = dataInputStream.readLong();
        int i = (int) dataInputStream.readLong();
        FileInputStream fileInputStream = new FileInputStream(file3);
        fileInputStream.skip(j + 32);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(fileInputStream);
        FileInputStream fileInputStream2 = new FileInputStream(file3);
        fileInputStream2.skip(j2 + j + 32);
        GZIPInputStream gZIPInputStream2 = new GZIPInputStream(fileInputStream2);
        int length = (int) file.length();
        byte[] bArr = new byte[length + 1];
        FileInputStream fileInputStream3 = new FileInputStream(file);
        b.b(fileInputStream3, bArr, 0, length);
        fileInputStream3.close();
        byte[] bArr2 = new byte[i + 1];
        int[] iArr = new int[3];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            for (int i4 = 0; i4 <= 2; i4++) {
                iArr[i4] = dataInputStream.readInt();
            }
            if (iArr[0] + i2 > i) {
                System.err.println("Corrupt patch\n");
                return;
            }
            if (!b.b(gZIPInputStream, bArr2, i2, iArr[0])) {
                System.err.println("error reading from extraIn");
                return;
            }
            for (int i5 = 0; i5 < iArr[0]; i5++) {
                int i6 = i3 + i5;
                if (i6 >= 0 && i6 < length) {
                    int i7 = i2 + i5;
                    bArr2[i7] = (byte) (bArr2[i7] + bArr[i6]);
                }
            }
            int i8 = i2 + iArr[0];
            int i9 = i3 + iArr[0];
            if (iArr[1] + i8 > i) {
                System.err.println("Corrupt patch");
                return;
            } else if (!b.b(gZIPInputStream2, bArr2, i8, iArr[1])) {
                System.err.println("error reading from extraIn");
                return;
            } else {
                i2 = i8 + iArr[1];
                i3 = i9 + iArr[2];
            }
        }
        gZIPInputStream.close();
        gZIPInputStream2.close();
        dataInputStream.close();
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        fileOutputStream.write(bArr2, 0, bArr2.length - 1);
        fileOutputStream.close();
    }
}
