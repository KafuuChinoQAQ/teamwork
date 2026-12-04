package com.ximalaya.ting.android.player;

import com.ximalaya.ting.android.player.model.JNIDataModel;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static int cTO = -2;
    public static int cTP = -1;
    private r cTI;
    private XMediaplayerJNI cTJ;
    private LinkedBlockingQueue<d> cTK;
    private String cTL;
    private volatile boolean cTM;
    private int cTN;
    private volatile int cTQ;

    public b(XMediaplayerJNI xMediaplayerJNI) {
        this.cTL = null;
        this.cTM = false;
        this.cTN = 1000;
        this.cTQ = 0;
        this.cTJ = xMediaplayerJNI;
        this.cTQ = 0;
    }

    public b(XMediaplayerJNI xMediaplayerJNI, String str) {
        this.cTL = null;
        this.cTM = false;
        this.cTN = 1000;
        this.cTQ = 0;
        this.cTJ = xMediaplayerJNI;
        this.cTQ = 0;
        this.cTL = str;
    }

    public void lZ(String str) {
        this.cTL = str;
        r rVar = this.cTI;
        if (rVar == null || rVar.isClosed()) {
            return;
        }
        this.cTI.lZ(this.cTL);
    }

    public void apZ() {
        a aVarAqD;
        r rVar = this.cTI;
        if (rVar == null || (aVarAqD = rVar.aqD()) == null) {
            return;
        }
        try {
            aVarAqD.clearCache();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int aqa() {
        if (p.md(this.cTJ.getPlayUrl())) {
            return 100;
        }
        r rVar = this.cTI;
        if (rVar == null) {
            return 0;
        }
        return rVar.aqa();
    }

    private boolean a(int i, JNIDataModel jNIDataModel) throws Throwable {
        a aVarAqD;
        a aVarAX;
        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT resetLoadDataPosition");
        this.cTK = new LinkedBlockingQueue<>(3);
        r rVar = this.cTI;
        if (rVar == null || rVar.isClosed()) {
            aVarAqD = null;
        } else {
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT resetLoadDataPosition1");
            aVarAqD = this.cTI.aqD();
            this.cTI.close();
        }
        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT resetLoadDataPosition0");
        if (aVarAqD == null) {
            try {
                aVarAX = a.aX(v.cVx, this.cTJ.getPlayUrl());
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return false;
            } catch (IOException e2) {
                e2.printStackTrace();
                return false;
            }
        } else {
            aVarAX = aVarAqD;
        }
        if (aVarAX == null || !aVarAX.apX().isValid()) {
            m.f(XMediaplayerJNI.ckV, "mFile.getFileInfo().inValid()");
            return false;
        }
        if (!aVarAX.apX().isValid()) {
            return false;
        }
        long jAqr = aVarAX.apX().aqr();
        jNIDataModel.fileSize = jAqr;
        this.cTJ.bn(jAqr);
        int i2 = i / 65536;
        String str = this.cTL;
        if (str == null) {
            this.cTI = new r(aVarAX, i2, this.cTK, this.cTJ);
        } else {
            this.cTI = new r(aVarAX, i2, this.cTK, this.cTJ, str);
        }
        m.f(XMediaplayerJNI.ckV, "ReadThread.start()");
        this.cTI.start();
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized int a(String str, int i, byte[] bArr) throws IOException {
        int i2;
        int i3;
        int i4;
        int i5;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        long length = randomAccessFile.length();
        int i6 = 0;
        if (str.endsWith(".xm")) {
            randomAccessFile.seek(12);
            int i7 = randomAccessFile.readInt();
            this.cTJ.bn(length - ((long) i7));
            randomAccessFile.seek(i + i7);
            do {
                i5 = randomAccessFile.read(bArr, i6, bArr.length - i6);
                i6 += i5;
            } while (i5 > 0);
            randomAccessFile.close();
            return i6;
        }
        if (str.endsWith(".x2m") && i < MediadataCrytoUtil.cUI && length >= MediadataCrytoUtil.cUI) {
            this.cTJ.bn(length);
            randomAccessFile.seek(0L);
            byte[] bArr2 = new byte[MediadataCrytoUtil.cUI];
            int i8 = 0;
            do {
                i3 = randomAccessFile.read(bArr2, i8, bArr2.length - i8);
                i8 += i3;
            } while (i3 > 0);
            byte[] bArrV = MediadataCrytoUtil.aqy().v(bArr2);
            int i9 = MediadataCrytoUtil.cUI - i;
            if (bArr.length > i9) {
                while (i6 < i9) {
                    bArr[i6] = bArrV[i + i6];
                    i6++;
                }
                randomAccessFile.seek(MediadataCrytoUtil.cUI);
                do {
                    i4 = randomAccessFile.read(bArr, i9, bArr.length - i9);
                    i9 += i4;
                } while (i4 > 0);
                randomAccessFile.close();
                return i9;
            }
            while (i6 < bArr.length) {
                bArr[i6] = bArrV[i + i6];
                i6++;
            }
            randomAccessFile.close();
            return bArr.length;
        }
        this.cTJ.bn(length);
        randomAccessFile.seek(i);
        do {
            i2 = randomAccessFile.read(bArr, i6, bArr.length - i6);
            i6 += i2;
        } while (i2 > 0);
        randomAccessFile.close();
        return i6;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0140 A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x014f A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0153 A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0186 A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01da A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x02ae A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0301 A[Catch: InterruptedException -> 0x032c, TryCatch #1 {InterruptedException -> 0x032c, blocks: (B:35:0x0090, B:37:0x0096, B:68:0x0321, B:38:0x00a9, B:40:0x00d6, B:42:0x00d9, B:44:0x0140, B:46:0x014f, B:48:0x0153, B:50:0x0186, B:52:0x01b0, B:56:0x01ba, B:58:0x01da, B:61:0x0207, B:62:0x0228, B:63:0x02ae, B:66:0x02ca, B:67:0x0301, B:69:0x0324), top: B:81:0x0090 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00a9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00d9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x0153, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0186, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x01da, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x02ae, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0301, please report this as an issue */
    public int a(JNIDataModel jNIDataModel, boolean z, int i) {
        d dVarPoll;
        int index;
        int i2;
        int length;
        if (i < 0) {
            return -2;
        }
        if (aqc()) {
            return this.cTQ;
        }
        if (p.md(jNIDataModel.filePath)) {
            jNIDataModel.buf = new byte[jNIDataModel.bufSize <= 65536 ? jNIDataModel.bufSize : 65536];
            try {
                a(jNIDataModel.filePath, i, jNIDataModel.buf);
                jNIDataModel.fileSize = this.cTJ.aqK();
                this.cTJ.mL(aqa());
                return jNIDataModel.buf.length;
            } catch (IOException unused) {
                return -1;
            }
        }
        if ((z || aqb()) && !a(i, jNIDataModel)) {
            release(this.cTQ);
            return this.cTQ;
        }
        long jAqK = this.cTJ.aqK();
        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 0 tCurFileSize:" + jAqK);
        if (jAqK <= 0) {
            release(this.cTQ);
            return this.cTQ;
        }
        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 1");
        if (!z) {
            try {
                if (this.cTJ.cVS != null) {
                    jNIDataModel.buf = this.cTJ.cVS;
                    this.cTJ.cVS = null;
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT read temp buf");
                } else {
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 2");
                    this.cTJ.cVS = null;
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 2 buffItemQueue.size():" + this.cTK.size());
                    if (aqc()) {
                        return this.cTQ;
                    }
                    this.cTM = true;
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 2 buffItemQueue.size():" + this.cTK.size() + " isPollData0:" + this.cTM);
                    dVarPoll = this.cTK.poll(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS);
                    this.cTM = false;
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 2 buffItemQueue.size():" + this.cTK.size() + " isPollData1:" + this.cTM);
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 3");
                    if (dVarPoll == null) {
                        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT timeout item null");
                        release(this.cTQ);
                        return this.cTQ;
                    }
                    if (dVarPoll.cUg) {
                        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT timeout item null index:" + dVarPoll.getIndex() + " bItem.errorCode:" + dVarPoll.errorCode);
                        release(this.cTQ);
                        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT timeout item null return -1");
                        return this.cTQ;
                    }
                    index = dVarPoll.getIndex();
                    i2 = (int) (jAqK / 65536);
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 4 index:" + index + "total index:" + i2);
                    if (index >= 0 && !dVarPoll.aqm() && index <= i2) {
                        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs index:" + index + "total index:" + i2);
                        if (z) {
                            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs 1");
                            int i3 = i % 65536;
                            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT offset:" + i3);
                            length = dVarPoll.getBuffer().array().length;
                            if (jAqK != 0 && index == i2) {
                                length = (int) (jAqK % 65536);
                                m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT lastChunkLength:" + length + " index:" + index);
                            }
                            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT offset:" + i3 + "length:" + length + " index:" + index);
                            ByteBuffer buffer = dVarPoll.getBuffer();
                            buffer.position(i3).limit(length);
                            ByteBuffer byteBufferSlice = buffer.slice();
                            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT slice remaining:" + byteBufferSlice.remaining() + " index:" + index);
                            jNIDataModel.buf = new byte[byteBufferSlice.remaining()];
                            byteBufferSlice.get(jNIDataModel.buf);
                            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT slice buf size:" + jNIDataModel.buf.length + " index:" + index);
                        } else {
                            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs 3 index:" + index);
                            if (jAqK == 0 && index == i2) {
                                ByteBuffer buffer2 = dVarPoll.getBuffer();
                                buffer2.position(0).limit((int) (jAqK % 65536));
                                ByteBuffer byteBufferSlice2 = buffer2.slice();
                                jNIDataModel.buf = new byte[byteBufferSlice2.remaining()];
                                byteBufferSlice2.get(jNIDataModel.buf);
                                m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs 4 index:" + index);
                            } else {
                                jNIDataModel.buf = dVarPoll.getBuffer().array();
                                m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs 5 index:" + index);
                            }
                        }
                    }
                    release(cTP);
                    return cTP;
                }
            } catch (InterruptedException e) {
                m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 19" + e.getMessage());
            }
        } else {
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 2");
            this.cTJ.cVS = null;
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 2 buffItemQueue.size():" + this.cTK.size());
            if (aqc()) {
                return this.cTQ;
            }
            this.cTM = true;
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 2 buffItemQueue.size():" + this.cTK.size() + " isPollData0:" + this.cTM);
            dVarPoll = this.cTK.poll(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS);
            this.cTM = false;
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 2 buffItemQueue.size():" + this.cTK.size() + " isPollData1:" + this.cTM);
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 3");
            if (dVarPoll == null) {
                m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT timeout item null");
                release(this.cTQ);
                return this.cTQ;
            }
            if (dVarPoll.cUg) {
                m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT timeout item null index:" + dVarPoll.getIndex() + " bItem.errorCode:" + dVarPoll.errorCode);
                release(this.cTQ);
                m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT timeout item null return -1");
                return this.cTQ;
            }
            index = dVarPoll.getIndex();
            i2 = (int) (jAqK / 65536);
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 4 index:" + index + "total index:" + i2);
            if (index >= 0) {
                m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs index:" + index + "total index:" + i2);
                if (z) {
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs 1");
                    int i4 = i % 65536;
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT offset:" + i4);
                    length = dVarPoll.getBuffer().array().length;
                    if (jAqK != 0) {
                        length = (int) (jAqK % 65536);
                        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT lastChunkLength:" + length + " index:" + index);
                    }
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT offset:" + i4 + "length:" + length + " index:" + index);
                    ByteBuffer buffer3 = dVarPoll.getBuffer();
                    buffer3.position(i4).limit(length);
                    ByteBuffer byteBufferSlice3 = buffer3.slice();
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT slice remaining:" + byteBufferSlice3.remaining() + " index:" + index);
                    jNIDataModel.buf = new byte[byteBufferSlice3.remaining()];
                    byteBufferSlice3.get(jNIDataModel.buf);
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT slice buf size:" + jNIDataModel.buf.length + " index:" + index);
                } else {
                    m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs 3 index:" + index);
                    if (jAqK == 0) {
                        jNIDataModel.buf = dVarPoll.getBuffer().array();
                        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs 5 index:" + index);
                    } else {
                        jNIDataModel.buf = dVarPoll.getBuffer().array();
                        m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs 5 index:" + index);
                    }
                }
            }
            release(cTP);
            return cTP;
        }
        jNIDataModel.fileSize = jAqK;
        if (jNIDataModel.buf == null) {
            release(cTP);
            return cTP;
        }
        return jNIDataModel.buf.length;
    }

    private boolean aqb() {
        r rVar;
        return this.cTK == null || ((rVar = this.cTI) != null && rVar.isClosed() && this.cTK.size() == 0);
    }

    public boolean aqc() {
        return this.cTQ < 0;
    }

    public void restart() {
        this.cTQ = 0;
    }

    public void release(int i) {
        if (i == 0) {
            i = cTP;
        }
        this.cTQ = i;
        m.f(XMediaplayerJNI.ckV, "AudioFileRequestHandler release mReadThread.close" + toString());
        r rVar = this.cTI;
        if (rVar != null) {
            rVar.close();
            m.f(XMediaplayerJNI.ckV, "AudioFileRequestHandler release mReadThread.close" + this.cTI.toString());
        }
        if (this.cTK != null) {
            m.f(XMediaplayerJNI.ckV, "AudioFileRequestHandler release buffItemQueue.size():" + this.cTK.size() + " isPollData:" + this.cTM);
            if (this.cTK.size() == 0 && this.cTM) {
                d dVar = new d();
                dVar.cUg = true;
                dVar.errorCode = this.cTN;
                this.cTK.add(dVar);
                m.f(XMediaplayerJNI.ckV, "AudioFileRequestHandler release normalReleaseCode:" + this.cTN);
                return;
            }
            this.cTK.clear();
            m.f(XMediaplayerJNI.ckV, "AudioFileRequestHandler release buffItemQueue.clear");
        }
    }
}
