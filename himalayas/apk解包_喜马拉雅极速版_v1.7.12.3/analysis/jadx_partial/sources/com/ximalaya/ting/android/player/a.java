package com.ximalaya.ting.android.player;

import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String cTF;
    private f cTG;
    private ByteBuffer cTH;
    private String fileName;
    private String mUrl;

    public static a aX(String str, String str2) throws IOException {
        return new a(str, str2);
    }

    private a(String str, String str2) throws Throwable {
        this.mUrl = null;
        m.f("dl_mp3", "======================AudioFile Constructor()");
        this.cTF = str;
        this.cTG = new f(str, str2);
        this.fileName = n.ma(this.cTG.getUrl());
        this.mUrl = this.cTG.getUrl();
    }

    private synchronized int a(int i, byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.cTF + "/" + this.fileName + ".chunk", "r");
        m.f("dl_mp3", "======================readChunkData0(" + i + Constants.COLON_SEPARATOR + randomAccessFile.length() + ")");
        randomAccessFile.seek((long) i);
        i4 = randomAccessFile.read(bArr, i2, i3);
        randomAccessFile.close();
        return i4;
    }

    public synchronized int a(int i, int i2, byte[] bArr, int i3) throws IOException {
        if (!this.cTG.cUo.get(i)) {
            m.f("dl_mp3", "fileInfo.chunkExist.get(" + i + ")false");
            return -1;
        }
        int iA = a(this.cTG.cUp.get(i).intValue() * i2, bArr, i3, i2);
        m.f("dl_mp3", "======================readChunkData(" + i + Constants.COLON_SEPARATOR + iA + ")");
        return iA;
    }

    private synchronized int f(byte[] bArr, int i, int i2) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.cTF + "/" + this.fileName + ".chunk", "rw");
            randomAccessFile.seek((long) (this.cTG.aqs() * 65536));
            randomAccessFile.write(bArr, i, i2);
            randomAccessFile.close();
        } catch (IOException unused) {
            return -1;
        }
        return i2;
    }

    public synchronized void b(int i, byte[] bArr, int i2, int i3) {
        if (this.cTG.mH(i)) {
            return;
        }
        if (f(bArr, i2, i3) > 0) {
            this.cTG.update(i);
        }
    }

    public synchronized f apX() {
        return this.cTG;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public ByteBuffer apY() {
        return this.cTH;
    }

    public void h(ByteBuffer byteBuffer) {
        this.cTH = byteBuffer;
    }

    public void clearCache() throws IOException {
        String strMa = n.ma(this.mUrl);
        File file = new File(this.cTF + "/" + strMa + ".index");
        File file2 = new File(this.cTF + "/" + strMa + ".chunk");
        if (file.exists()) {
            file.delete();
        }
        if (file2.exists()) {
            file2.delete();
        }
        this.cTG = new f(this.cTF, this.mUrl);
        this.fileName = n.ma(this.cTG.getUrl());
        this.mUrl = this.cTG.getUrl();
    }
}
