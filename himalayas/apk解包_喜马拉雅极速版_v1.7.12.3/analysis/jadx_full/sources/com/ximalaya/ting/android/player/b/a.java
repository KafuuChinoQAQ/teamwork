package com.ximalaya.ting.android.player.b;

import com.ximalaya.ting.android.player.t;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private DataInputStream cWJ;
    private int cWK;
    private int cWL;
    private int cWM;
    private int cWN = 9;
    private int cWO = 4;
    private int cWP = 11;
    private int cWQ = 7;
    private int cWR = 7;
    private int cWS = 2;
    private int TYPE_AUDIO = 8;
    private byte cWT = 1;
    private byte cWU = 4;
    private String TAG = "FLVPARSER";
    private boolean cWV = true;
    int cWW = 0;

    private int cx(int i, int i2) {
        return i >> (32 - i2);
    }

    public long a(long j, int i, int i2) {
        return (j << i) | (((long) i2) & (4294967295 >> (32 - i)));
    }

    public a(InputStream inputStream) throws IOException {
        this.cWJ = null;
        this.cWJ = new DataInputStream(inputStream);
        if (((char) this.cWJ.readByte()) != 'F' || ((char) this.cWJ.readByte()) != 'L' || ((char) this.cWJ.readByte()) != 'V') {
            throw new IOException("The file is not a FLV file.");
        }
        this.cWJ.readUnsignedByte();
        int unsignedByte = this.cWJ.readUnsignedByte();
        int i = this.cWT & unsignedByte;
        if (!((unsignedByte & this.cWU) != 0)) {
            throw new IOException("No Audio Stream");
        }
        int i2 = this.cWJ.readInt();
        if (i2 == this.cWN) {
            return;
        }
        throw new IOException("Unpexpected FLV header length: " + i2);
    }

    public void fC(boolean z) {
        this.cWV = z;
    }

    public byte[] mP(int i) throws IOException {
        int i2 = this.cWJ.readInt();
        if (i != 0 && i2 != (i - this.cWQ) + this.cWS + this.cWP) {
            throw new IOException("previousTagSize not equal previousReadBytes");
        }
        int unsignedByte = this.cWJ.readUnsignedByte();
        while (unsignedByte != this.TYPE_AUDIO) {
            int iAri = ari();
            if (iAri != 0) {
                byte[] bArr = new byte[iAri + 7];
                this.cWJ.readFully(bArr);
                if (this.cWV && t.cVh != null) {
                    t.cVh.d(unsignedByte, bArr);
                }
            } else {
                this.cWJ.skipBytes(3);
                this.cWJ.skipBytes(1);
                this.cWJ.skipBytes(3);
            }
            int i3 = this.cWJ.readInt();
            if (i3 != 0 && i3 != this.cWP + iAri) {
                throw new IOException("previousOtherTagSize not equal nextDataSize previousOtherTagSize:" + i3 + " nextDataSize:" + iAri);
            }
            unsignedByte = this.cWJ.readUnsignedByte();
        }
        int iAri2 = ari();
        this.cWJ.readInt();
        ari();
        if (iAri2 == 0) {
            return mP(0);
        }
        byte[] bArrMR = mR(iAri2);
        return bArrMR == null ? mP(0) : bArrMR;
    }

    private boolean mQ(int i) throws IOException {
        this.cWJ.readUnsignedByte();
        if (this.cWJ.readUnsignedByte() != 0) {
            return false;
        }
        int i2 = (((this.cWJ.readByte() & 255) * 256) + (this.cWJ.readByte() & 255)) << 16;
        if (i > 4) {
            this.cWJ.skipBytes(i - 4);
        }
        this.cWK = cx(i2, 5);
        int i3 = i2 << 5;
        this.cWL = cx(i3, 4);
        this.cWM = cx(i3 << 4, 4);
        int i4 = this.cWK;
        if (i4 < 0 || i4 > 3) {
            throw new IOException("Unsupported AAC profile.");
        }
        if (this.cWL > 12) {
            throw new IOException("Invalid AAC sample rate index.");
        }
        if (this.cWM <= 6) {
            return true;
        }
        throw new IOException("Invalid AAC channel configuration.");
    }

    private byte[] mR(int i) throws IOException {
        if (mQ(i)) {
            return null;
        }
        int i2 = i - this.cWS;
        byte[] bArr = new byte[this.cWR + i2];
        long jA = a(a(a(0L, 12, 4095), 3, 0), 1, 1);
        bArr[0] = (byte) (jA >> 8);
        bArr[1] = (byte) jA;
        int i3 = i2 + 7;
        long jA2 = a(a(a(a(a(a(0L, 2, this.cWK - 1), 4, this.cWL), 1, 0), 3, this.cWM), 4, 0), 2, i3 & 6144);
        bArr[2] = (byte) (jA2 >> 8);
        bArr[3] = (byte) jA2;
        long jA3 = a(a(a(0L, 11, i3 & 2047), 11, 2047), 2, 0);
        bArr[4] = (byte) (jA3 >> 16);
        bArr[5] = (byte) (jA3 >> 8);
        bArr[6] = (byte) jA3;
        this.cWJ.readFully(bArr, this.cWR, i2);
        return bArr;
    }

    private int ari() throws IOException {
        return (this.cWJ.read() << 16) + (this.cWJ.read() << 8) + this.cWJ.read();
    }
}
