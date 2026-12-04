package com.ximalaya.ting.android.player;

import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.player.model.JNIDataModel;
import com.ximalaya.ting.android.player.soundbalance.SoundBalance;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.nio.ByteBuffer;
import okhttp3.ac;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class XMediaplayerJNI implements x {
    public static String ckV = "XMPLAY";
    u.f cOA;
    private g cUw;
    private boolean cVC;
    private long cVH;
    private com.ximalaya.ting.android.player.b cVK;
    private c cVL;
    private com.ximalaya.ting.android.player.b.b cVM;
    private long cVN;
    private boolean cVO;
    private volatile boolean cVP;
    public byte[] cVS;
    public Context mContext;
    private int cVE = -1;
    private int cVF = 0;
    public String cfi;
    public String cVG = this.cfi;
    private boolean cVI = true;
    private boolean cUU = false;
    public volatile boolean cVJ = false;
    private a cUY = a.NORMAL_FILE;
    private volatile boolean cVQ = false;
    private boolean cVR = false;
    private int cVT = 0;
    private float cOP = 1.0f;
    private float cOQ = 0.0f;
    private float cOR = 1.0f;
    private boolean cVU = false;

    public native int MediaplayerComplete(long j);

    public native int MediaplayerDestroy(long j);

    public native int MediaplayerFrameworkInit(Context context, boolean z);

    public native int MediaplayerGetCurPlayingFileType(long j);

    public native long MediaplayerGetCurrentTime(long j);

    public native long MediaplayerGetMediaDuration(long j);

    public native int MediaplayerGetOutputData(byte[] bArr, int i, long j);

    public native long MediaplayerInit(Context context, boolean z, int i, int i2, int i3, int i4);

    public native int MediaplayerOutputDataAppointment(long j);

    public native int MediaplayerPause(long j);

    public native int MediaplayerPlay(long j);

    public native int MediaplayerPrepareAsync(long j);

    public native int MediaplayerReset(long j);

    public native int MediaplayerSeek(long j, long j2);

    public native int MediaplayerSetDataSourceInfo(String str, int i, long j, double d, double d2);

    public native int MediaplayerStop(long j);

    public abstract void aqG();

    public abstract void aqH();

    public abstract void mK(int i);

    public abstract void mL(int i);

    public XMediaplayerJNI(Context context, boolean z) throws Throwable {
        this.cVC = true;
        this.cVP = false;
        this.mContext = context.getApplicationContext();
        m.mContext = this.mContext;
        this.cVP = false;
        this.cVC = z;
        int iMediaplayerFrameworkInit = MediaplayerFrameworkInit(context, z);
        m.f(ckV, "MediaplayerFrameworkInit result:" + iMediaplayerFrameworkInit);
        if (iMediaplayerFrameworkInit < 0) {
            mM(b.ERR_ARCH_NOT_SUPPORT.value());
        }
    }

    public void aqJ() throws Throwable {
        this.cVP = false;
        m.f(ckV, "Mediaplayer Init 0000000000:" + this.cVN);
        this.cVN = MediaplayerInit(this.mContext, this.cVC, 524288, 65536, 1048576, 1048576);
        m.f(ckV, "Mediaplayer Init 1:" + this.cVN);
        m.f(ckV, "MediaplayerInit jniHandler:" + this.cVN);
        if (this.cVN == 0) {
            mM(b.ERR_ARCH_NOT_SUPPORT.value());
        }
        o.aqz().init();
    }

    @Override // com.ximalaya.ting.android.player.x
    public a aqE() {
        return this.cUY;
    }

    public void bn(long j) {
        this.cVH = j;
    }

    public long aqK() {
        return this.cVH;
    }

    public String getPlayUrl() {
        return this.cfi;
    }

    public boolean aqL() {
        return this.cUU;
    }

    public synchronized c aqM() {
        if (this.cVL != null && this.cVL.aqk()) {
            this.cVL = null;
        }
        if (this.cVL == null) {
            m.f(ckV, "dataStreamInputFuncCallBackT getAudioTrackPlayThread new");
            this.cVL = new c(this);
            this.cVL.k(this.cOP, this.cOQ, this.cOR);
            this.cVL.fz(this.cVU);
        }
        return this.cVL;
    }

    private String amT() {
        if (this.cUY == a.M3U8_STATIC_FILE || this.cUY == a.HLS_FILE || this.cUY == a.M3U8_FILE) {
            g gVar = this.cUw;
            if (gVar != null) {
                return gVar.getPlayUrl();
            }
            throw new RuntimeException("getCurPlayUrl 错误！");
        }
        return this.cfi;
    }

    public int d(byte[] bArr, int i) {
        if (this.cVL == null || this.cVP) {
            return -1;
        }
        return MediaplayerGetOutputData(bArr, i, this.cVN);
    }

    public int aqN() {
        return MediaplayerOutputDataAppointment(this.cVN);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void prepareAsync() throws Throwable {
        if (this.cVN == 0) {
            aqJ();
            if (this.cVN == 0) {
                return;
            }
        }
        com.ximalaya.ting.android.player.b bVar = this.cVK;
        if (bVar != null && bVar.aqc()) {
            this.cVK.restart();
        }
        m.f(ckV, "prepareAsync");
        if (!this.cVJ) {
            mK(701);
        }
        MediaplayerPrepareAsync(this.cVN);
        m.f(ckV, "prepareAsync2");
    }

    public void aqF() throws Throwable {
        if (this.cVJ) {
            mK(702);
        }
        if (MediaplayerGetCurPlayingFileType(this.cVN) >= 0) {
            m.f(ckV, "onPreparedInner mAudioType:" + this.cUY.value());
            return;
        }
        cw(8, 1);
        m.f(ckV, "onPreparedInner mAudioType error");
    }

    public void cw(int i, int i2) throws Throwable {
        m.f(ckV, "onErrorInner");
        if (this.cVK != null) {
            if (i2 == 1 || i2 == -1010) {
                this.cVK.apZ();
            }
        }
    }

    public void h(int i, int i2, String str) throws Throwable {
        m.f(ckV, "onErrorInner");
    }

    @Override // com.ximalaya.ting.android.player.x
    public void stop() throws Throwable {
        m.f(ckV, "dataStreamInputFuncCallBackT stop");
        aqM().amc();
        aqO();
        long j = this.cVN;
        if (j != 0) {
            MediaplayerStop(j);
        }
        aqP();
    }

    private void aqO() {
        com.ximalaya.ting.android.player.b bVar = this.cVK;
        if (bVar != null) {
            bVar.release(com.ximalaya.ting.android.player.b.cTO);
        }
        g gVar = this.cUw;
        if (gVar != null) {
            gVar.release();
        }
        com.ximalaya.ting.android.player.b.b bVar2 = this.cVM;
        if (bVar2 != null) {
            bVar2.release();
        }
    }

    public void aqP() throws Throwable {
        this.cVR = false;
        this.cVT = 0;
        this.cVI = true;
        this.cVS = null;
        this.cVE = -1;
        this.cVF = 0;
        this.cVH = 0L;
        com.ximalaya.ting.android.player.b bVar = this.cVK;
        if (bVar != null) {
            bVar.release(com.ximalaya.ting.android.player.b.cTO);
            m.f(ckV, "resetAllData mAudioFileRequestHandler.release()");
        } else {
            m.f(ckV, "resetAllData mAudioFileRequestHandler null");
        }
        g gVar = this.cUw;
        if (gVar != null) {
            gVar.release();
            m.f(ckV, "resetAllData mHlsAudioFile.release()");
        } else {
            m.f(ckV, "resetAllData mHlsAudioFile null");
        }
        com.ximalaya.ting.android.player.b.b bVar2 = this.cVM;
        if (bVar2 != null) {
            bVar2.release();
            m.f(ckV, "resetAllData mFlvLiveAudioFile.release()");
        } else {
            m.f(ckV, "resetAllData mFlvLiveAudioFile null");
        }
        m.f(ckV, "dataStreamInputFuncCallBackT initAllData 重置0");
    }

    @Override // com.ximalaya.ting.android.player.x
    public void pause() throws Throwable {
        m.f(ckV, "dataStreamInputFuncCallBackT pause");
        this.cVR = false;
        aqM().amb();
        long j = this.cVN;
        if (j != 0) {
            MediaplayerPause(j);
        }
        com.ximalaya.ting.android.player.b.b bVar = this.cVM;
        if (bVar != null) {
            bVar.release();
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void release() throws Throwable {
        this.cVP = true;
        aqO();
        if (this.cVN != 0) {
            while (MediaplayerReset(this.cVN) < 0) {
                try {
                    Thread.sleep(20000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        m.f(ckV, "dataStreamInputFuncCallBackT release");
        aqS();
        aqP();
        long j = this.cVN;
        if (j != 0) {
            MediaplayerDestroy(j);
        }
        this.cVN = 0L;
        this.cVS = null;
        this.cOP = 1.0f;
        this.cOQ = 0.0f;
        this.cOR = 1.0f;
        SoundBalance.release();
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getCurrentPosition() {
        long j = this.cVN;
        if (j == 0) {
            return 0;
        }
        return (int) MediaplayerGetCurrentTime(j);
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getDuration() {
        long j = this.cVN;
        if (j == 0) {
            return 0;
        }
        return (int) MediaplayerGetMediaDuration(j);
    }

    @Override // com.ximalaya.ting.android.player.x
    public boolean isPlaying() throws Throwable {
        m.f(ckV, "dataStreamInputFuncCallBackT isPlaying");
        return aqM().isPlaying();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void reset() throws Throwable {
        aqM().aqh();
        aqO();
        m.f(ckV, "reset start");
        this.cVQ = true;
        long j = this.cVN;
        if (j != 0) {
            MediaplayerReset(j);
        }
        this.cVQ = false;
        m.f(ckV, "reset end");
        aqP();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void seekTo(int i) throws Throwable {
        if (aqR()) {
            return;
        }
        m.f(ckV, "seekParaTimeStampMs msec:" + i);
        this.cUU = true;
        long j = this.cVN;
        if (j != 0) {
            MediaplayerSeek(i, j);
        }
        this.cUU = false;
        aqG();
        aqH();
        m.f(ckV, "ttseek2:" + System.currentTimeMillis());
    }

    @Override // com.ximalaya.ting.android.player.x
    public synchronized void start() {
        m.f(ckV, "dataStreamInputFuncCallBackT start mAudioType" + this.cUY);
        if (this.cUY == a.FLV_FILE && !this.cVR) {
            m.f(ckV, "FLV_FILE start reset");
            reset();
            setDataSource(this.cfi);
            prepareAsync();
        } else {
            if (this.cVK != null && this.cVK.aqc()) {
                this.cVK.restart();
            }
            aqM().ama();
            if (this.cVN != 0) {
                MediaplayerPlay(this.cVN);
            }
        }
        this.cVR = false;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void setDataSource(String str) throws Throwable {
        bc(str, null);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void lZ(String str) {
        com.ximalaya.ting.android.player.b bVar = this.cVK;
        if (bVar != null) {
            bVar.lZ(str);
        }
    }

    public void bc(String str, String str2) throws Throwable {
        double d;
        if (this.cVN == 0) {
            aqJ();
            if (this.cVN == 0) {
                return;
            }
        }
        RandomAccessFile randomAccessFile = null;
        this.cVK = null;
        this.cUw = null;
        this.cVM = null;
        this.cVR = true;
        m.f(ckV, "flushAllDataInSoundTouch setDataSource src:" + str);
        this.cVT = 0;
        aqS();
        if (str.contains("totalLength")) {
            String queryParameter = Uri.parse(str).getQueryParameter("totalLength");
            if (!TextUtils.isEmpty(queryParameter)) {
                this.cVT = Integer.parseInt(queryParameter);
                m.f(ckV, "chargeDataRealLength:" + this.cVT);
            }
        }
        this.cfi = str;
        if (this.cfi.contains(".flv")) {
            this.cVM = new com.ximalaya.ting.android.player.b.b(this);
            this.cUY = a.FLV_FILE;
            MediaplayerSetDataSourceInfo(this.cfi, this.cUY.value(), this.cVN, 0.0d, 0.0d);
        } else if (this.cfi.contains("m3u8")) {
            this.cUw = new g(this.cfi, this);
            this.cUY = a.M3U8_FILE;
            MediaplayerSetDataSourceInfo(this.cfi, this.cUY.value(), this.cVN, 0.0d, 0.0d);
        } else if (this.cfi.endsWith(".xm")) {
            this.cVK = new com.ximalaya.ting.android.player.b(this);
            this.cUY = a.XMLY_FORMAT;
            double d2 = 0.0d;
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.cfi, "r");
                try {
                    try {
                        randomAccessFile2.seek(24);
                        d = randomAccessFile2.readDouble();
                        try {
                            d2 = randomAccessFile2.readDouble();
                            try {
                                randomAccessFile2.close();
                            } catch (IOException e) {
                                e = e;
                                e.printStackTrace();
                            }
                        } catch (IOException unused) {
                            randomAccessFile = randomAccessFile2;
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e2) {
                                    e = e2;
                                    e.printStackTrace();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                    d = 0.0d;
                }
            } catch (IOException unused3) {
                d = 0.0d;
            } catch (Throwable th2) {
                th = th2;
            }
            MediaplayerSetDataSourceInfo(this.cfi, this.cUY.value(), this.cVN, d, d2);
        } else {
            if (str2 == null) {
                this.cVK = new com.ximalaya.ting.android.player.b(this);
            } else {
                this.cVK = new com.ximalaya.ting.android.player.b(this, str2);
            }
            this.cUY = a.NORMAL_FILE;
            MediaplayerSetDataSourceInfo(this.cfi, this.cUY.value(), this.cVN, 0.0d, 0.0d);
        }
        m.f(ckV, "setDataSource mAudioType:" + this.cUY.value());
        o.aqz().mb(this.cfi);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void setVolume(float f, float f2) {
        c cVarAqM = aqM();
        if (cVarAqM != null) {
            cVarAqM.setVolume(f);
        }
    }

    public boolean aqQ() {
        return this.cUY.value() > 0 && this.cUY.value() < 4;
    }

    public boolean aqR() {
        return this.cUY == a.FLV_FILE;
    }

    static {
        if (p.aqB()) {
            return;
        }
        System.loadLibrary("xmediaplayerv7");
    }

    public void mM(int i) throws Throwable {
        b bVarMO = b.mO(i);
        m.f(ckV, "handlePlayerStatus status:" + i + "error stack:" + Log.getStackTraceString(new Throwable()));
        if (bVarMO == null) {
        }
        switch (bVarMO) {
            case ERR_DECODEDATA_FILLIO_FAIL:
                cw(8, -1004);
                break;
            case ERR_DECODE_NOT_SUPPORT:
                cw(8, -1010);
                break;
            case ERR_FILE_MANAGER_INNER_ERR:
                cw(8, 100);
                break;
            case ERR_M3U8STREAM_FILLIO_FAIL:
                cw(8, -1004);
                break;
            case ERR_M3U8_FILE_CONTENT_INVALID:
                cw(8, -1004);
                break;
            case ERR_NOTOK:
                cw(8, 1);
                break;
            case NO_ERR:
            case ERR_FLV_DEC_ERR:
                break;
            case ERR_ARCH_NOT_SUPPORT:
                cw(8, -1011);
                break;
            default:
                cw(8, -1004);
                break;
        }
    }

    public void aqI() throws Throwable {
        aqP();
        long j = this.cVN;
        if (j != 0) {
            MediaplayerComplete(j);
        }
        m.f(ckV, "flushAllDataInSoundTouch dataStreamInputFuncCallBackT onCompletionInner");
        aqS();
    }

    private synchronized void aqS() {
        if (this.cVL != null) {
            this.cVL.aqi();
            this.cVL = null;
        }
        m.f(ckV, "releaseAudioTrackPlayThread releasePlay");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x026e A[Catch: IOException -> 0x0271, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x0271, blocks: (B:78:0x01be, B:116:0x026e), top: B:151:0x01be }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public int m3u8FileStreamInputFuncCallBackT(JNIDataModel jNIDataModel) throws Throwable {
        ac acVarA;
        int i;
        if (!b.NO_ERR.equals(b.mO(jNIDataModel.status))) {
            if (!this.cVO) {
                mM(jNIDataModel.status);
            }
            this.cVO = false;
            return -1;
        }
        this.cVO = false;
        if (jNIDataModel == null || jNIDataModel.bufSize <= 0) {
            m.f(ckV, "m3u8FileStreamInputFuncCallBackT tJNIDataModel null");
            return -1;
        }
        m.f(ckV, "HlsReadThread downUrl0  m3u8FileStreamInputFuncCallBackT");
        int i2 = 1;
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                break;
            }
            InputStream inputStream = null;
            InputStream inputStreamByteStream = null;
            inputStream = null;
            ac acVar = null;
            ac acVar2 = null;
            ac acVar3 = null;
            try {
                acVarA = p.a(new String[]{this.cfi}, null, 2, false, "GET");
                if (acVarA != null) {
                    try {
                        try {
                            int iADD = acVarA.aDD();
                            m.f(ckV, "m3u8FileStreamInputFuncCallBackT 0 responseCode:" + iADD);
                            if (iADD == 200 || iADD == 206) {
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT 1");
                                inputStreamByteStream = acVarA.aDE() != null ? acVarA.aDE().byteStream() : null;
                                if (inputStreamByteStream == null) {
                                    m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                                    if (acVarA != null) {
                                        acVarA.close();
                                    }
                                    m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                                    if (inputStreamByteStream != null) {
                                        try {
                                            inputStreamByteStream.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 2");
                                    return -1;
                                }
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
                                while (true) {
                                    i = inputStreamByteStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                    m.f(ckV, "m3u8FileStreamInputFuncCallBackT len:" + i);
                                }
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT len000:" + i);
                                jNIDataModel.buf = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                            } else if (iADD >= 400) {
                                if (iADD == 404) {
                                    try {
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(acVarA.aDE().byteStream(), "utf-8"));
                                        StringBuilder sb = new StringBuilder();
                                        while (true) {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            sb.append(line);
                                        }
                                        if (sb.length() > 0) {
                                            JSONObject jSONObject = new JSONObject(sb.toString());
                                            h(jSONObject.optInt("ret"), -1004, jSONObject.optString("msg"));
                                            this.cVO = true;
                                            int i4 = b.ERR_FLV_EXPIRED_ERR.value;
                                            m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                            m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                                            m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 2");
                                            return i4;
                                        }
                                        bufferedReader.close();
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT HTTP_BAD_REQUEST responseCode:" + iADD);
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                                if (acVarA != null) {
                                    acVarA.close();
                                }
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 2");
                                return -1;
                            }
                            m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                            if (acVarA != null) {
                                acVarA.close();
                            }
                            m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                            if (inputStreamByteStream != null) {
                                try {
                                    inputStreamByteStream.close();
                                } catch (IOException unused2) {
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            acVar3 = acVarA;
                            try {
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT Exception:" + e.toString());
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                                if (acVar3 != null) {
                                    acVar3.close();
                                }
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                                if (inputStream != 0) {
                                    inputStream.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                acVarA = acVar3;
                                inputStream = null;
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                                if (acVarA != null) {
                                    acVarA.close();
                                }
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 2");
                                throw th;
                            }
                        }
                    } catch (MalformedURLException e3) {
                        e = e3;
                        acVar = acVarA;
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT MalformedURLException:" + e.toString());
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                        if (acVar != null) {
                            acVar.close();
                        }
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                        if (inputStream != 0) {
                            inputStream.close();
                        }
                    } catch (IOException e4) {
                        e = e4;
                        acVar2 = acVarA;
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT IOException:" + e.toString());
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                        if (acVar2 != null) {
                            acVar2.close();
                        }
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                        if (inputStream != 0) {
                            inputStream.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                        if (acVarA != null) {
                            acVarA.close();
                        }
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 2");
                        throw th;
                    }
                    m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 2");
                    if (jNIDataModel.buf != null && jNIDataModel.buf.length > 0) {
                        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 3");
                        break;
                    }
                } else {
                    m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 0");
                    if (acVarA != null) {
                        acVarA.close();
                    }
                    m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 1");
                    m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 2");
                }
            } catch (MalformedURLException e5) {
                e = e5;
            } catch (IOException e6) {
                e = e6;
            } catch (Exception e7) {
                e = e7;
            } catch (Throwable th3) {
                th = th3;
                acVarA = null;
            }
            i2 = i3;
        }
        m.f(ckV, "m3u8FileStreamInputFuncCallBackT tt 4");
        if (jNIDataModel.buf == null || jNIDataModel.buf.length > jNIDataModel.bufSize || jNIDataModel.buf.length == 0) {
            m.f(ckV, "m3u8FileStreamInputFuncCallBackT null end 4");
            return 0;
        }
        m.f(ckV, "m3u8FileStreamInputFuncCallBackT contentLength 5:" + jNIDataModel.buf.length);
        m.f(ckV, "m3u8FileStreamInputFuncCallBackT buf:" + new String(jNIDataModel.buf));
        return jNIDataModel.buf.length;
    }

    public int m3u8ParsedNewMediaItemInfoFuncCallBackT(String[] strArr, int i, int i2) throws Throwable {
        if (!b.NO_ERR.equals(b.mO(i2))) {
            m.f(ckV, "m3u8ParsedNewMediaItemInfoFuncCallBackT onErrorInner");
            mM(i2);
            return -1;
        }
        if (this.cUw == null) {
            return -1;
        }
        m.f(ckV, "HlsReadThread downUrl0 m3u8ParsedNewMediaItemInfoFuncCallBackT length:" + strArr.length);
        int iMediaplayerGetCurPlayingFileType = MediaplayerGetCurPlayingFileType(this.cVN);
        if (iMediaplayerGetCurPlayingFileType >= 0) {
            this.cUY = a.mN(iMediaplayerGetCurPlayingFileType);
            m.f(ckV, "m3u8ParsedNewMediaItemInfoFuncCallBackT mAudioType0:" + this.cUY.value());
        } else {
            cw(8, 1);
            m.f(ckV, "m3u8ParsedNewMediaItemInfoFuncCallBackT mAudioType0 error");
        }
        this.cUw.i(strArr);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00bf  */
    public int dataStreamInputFunCallBackT(JNIDataModel jNIDataModel) throws Throwable {
        byte[] bArr;
        if (!b.NO_ERR.equals(b.mO(jNIDataModel.status))) {
            m.f(ckV, "dataStreamInputFuncCallBackT readData start error:");
            mM(jNIDataModel.status);
            return -1;
        }
        if (this.cVQ) {
            return -2;
        }
        Process.setThreadPriority(-19);
        long jCurrentTimeMillis = System.currentTimeMillis();
        m.f(ckV, "dataStreamInputFuncCallBackT 0 readData start:" + jCurrentTimeMillis);
        if (jNIDataModel.filePath == null) {
            throw new RuntimeException("dataStreamInputFuncCallBackT 1 tJNIDataModel.filePath==null 异常！！！");
        }
        m.f(ckV, "dataStreamInputFuncCallBackT 2 fill io start");
        if (!jNIDataModel.filePath.equals(amT())) {
            this.cVE = -1;
            this.cVH = 0L;
            this.cVF = 0;
            this.cVI = true;
            this.cVS = null;
            m.f(ckV, "dataStreamInputFuncCallBackT 重置");
        }
        m.f(ckV, "dataStreamInputFuncCallBackT 3 filePath:" + jNIDataModel.filePath + " mCurrentSeekPositionState:" + this.cVF + " mCurrentSeekPosition:" + this.cVE);
        if (this.cVI) {
            int i = this.cVE;
            int i2 = this.cVF;
            if (i != i2) {
                this.cVE = i2;
                m.f(ckV, "dataStreamInputFuncCallBackT 4 seekParaTimeStampMs true mCurrentSeekPosition:" + this.cVE);
            } else {
                this.cVI = false;
            }
        } else {
            this.cVI = false;
        }
        m.f(ckV, "dataStreamInputFuncCallBackT 5 mCurFileSize:" + this.cVH + "mCurrentSeekPosition:" + this.cVE);
        long j = this.cVH;
        if (j > 0 && this.cVE >= j && !aqR()) {
            m.f(ckV, "dataStreamInputFuncCallBackT xx return 0");
            return 0;
        }
        if (aqQ()) {
            if (this.cUw == null) {
                if (v.isDebug) {
                    throw new RuntimeException("mHlsAudioFile==null");
                }
                m.f(ckV, "dataStreamInputFuncCallBackT xx 21");
                return 0;
            }
            if (!this.cVI && (bArr = this.cVS) != null) {
                jNIDataModel.buf = bArr;
                this.cVS = null;
                jNIDataModel.fileSize = this.cVH;
                m.f(ckV, "dataStreamInputFuncCallBackT read temp buf");
            } else {
                this.cVS = null;
                m.f(ckV, "dataStreamInputFuncCallBackT M3U8_FILE");
                if (this.cUw.a(jNIDataModel) < 0) {
                    return -1;
                }
                this.cVH = jNIDataModel.fileSize;
            }
            this.cVI = false;
        } else if (aqR()) {
            com.ximalaya.ting.android.player.b.b bVar = this.cVM;
            if (bVar == null) {
                if (v.isDebug) {
                    throw new RuntimeException("mFlvLiveAudioFile==null");
                }
                return 0;
            }
            int iC = bVar.c(jNIDataModel);
            if (iC < 0) {
                m.f(ckV, "dataStreamInputFuncCallBackT mFlvLiveAudioFile result < 0");
                return iC;
            }
            if (iC == 0) {
                m.f(ckV, "dataStreamInputFuncCallBackT mFlvLiveAudioFile result == 0");
                return 0;
            }
        } else {
            m.f(ckV, "dataStreamInputFuncCallBackT NORMAL_FILE");
            com.ximalaya.ting.android.player.b bVar2 = this.cVK;
            if (bVar2 == null) {
                if (v.isDebug) {
                    throw new RuntimeException("mAudioFileRequestHandler==null");
                }
                m.f(ckV, "dataStreamInputFuncCallBackT xx 19 return 0 over");
                return 0;
            }
            int i3 = this.cVE;
            if (i3 < 0) {
                return -2;
            }
            int iA = bVar2.a(jNIDataModel, this.cVI, i3);
            if (iA > 0) {
                m.f(ckV, "dataStreamInputFuncCallBackT NORMAL_FILE result > 0");
                this.cVI = false;
            } else {
                m.f(ckV, "dataStreamInputFuncCallBackT NORMAL_FILE result == " + iA);
                return iA;
            }
        }
        if (jNIDataModel.buf == null) {
            m.f(ckV, "dataStreamInputFuncCallBackT xx tJNIDataModel.buf==null");
            return -1;
        }
        m.f(ckV, "dataStreamInputFuncCallBackT mCurFileSize:" + this.cVH + " buf.length:" + jNIDataModel.buf.length + " bufSize:" + jNIDataModel.bufSize);
        b(jNIDataModel);
        if (jNIDataModel.buf != null) {
            this.cVE += jNIDataModel.buf.length;
            m.f(ckV, "dataStreamInputFuncCallBackT tJNIDataModel.buf.length:" + jNIDataModel.buf.length);
        }
        m.f(ckV, "dataStreamInputFuncCallBackT mCurFileSize2:" + this.cVH + " filesize:" + jNIDataModel.fileSize + " readData end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return jNIDataModel.buf.length;
    }

    private void b(JNIDataModel jNIDataModel) throws Throwable {
        if (jNIDataModel.buf.length > jNIDataModel.bufSize) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(jNIDataModel.buf);
            byteBufferWrap.clear();
            byteBufferWrap.position(jNIDataModel.bufSize).limit(jNIDataModel.buf.length);
            ByteBuffer byteBufferSlice = byteBufferWrap.slice();
            this.cVS = new byte[byteBufferSlice.remaining()];
            byteBufferSlice.get(this.cVS);
            m.f(ckV, "dataStreamInputFuncCallBackT length diff tJNIDataModel.bufSize:" + jNIDataModel.bufSize + " tJNIDataModel.buf:" + jNIDataModel.buf.length);
            if (this.cVS != null) {
                m.f(ckV, "dataStreamInputFuncCallBackT length diff tmepBuf:" + this.cVS.length);
            }
            byteBufferWrap.clear();
            byteBufferWrap.position(0).limit(jNIDataModel.bufSize);
            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
            jNIDataModel.buf = new byte[byteBufferSlice2.remaining()];
            byteBufferSlice2.get(jNIDataModel.buf);
            m.f(ckV, "dataStreamInputFuncCallBackT length diff tJNIDataModel.buf:" + jNIDataModel.buf.length);
            if (this.cVS != null) {
                m.f(ckV, "dataStreamInputFuncCallBackT length diff all1:" + (jNIDataModel.buf.length + this.cVS.length));
            }
        }
    }

    public int dataStreamSeekFuncCallBackT(String str, long j, int i) throws Throwable {
        m.f(ckV, "dataStreamSeekFuncCallBackT 0 offset:" + j);
        if (!b.NO_ERR.equals(b.mO(i))) {
            mM(i);
            return -1;
        }
        if (!TextUtils.isEmpty(str)) {
            this.cVG = str;
        }
        this.cVI = true;
        this.cVF = (int) j;
        m.f(ckV, "dataStreamInputFuncCallBackT seekParaTimeStampMs true offset:" + j);
        return 0;
    }

    public int dataStreamOutReadyFuncCallBackT(int i, int i2) throws Throwable {
        m.f(ckV, "dataStreamOutReadyFuncCallBackT");
        if (!b.NO_ERR.equals(b.mO(i2))) {
            mM(i2);
            return -1;
        }
        aqF();
        return 0;
    }

    public int bufferedDataReachThresholdCallBackT(int i) throws Throwable {
        if (!b.NO_ERR.equals(b.mO(i))) {
            mM(i);
            return -1;
        }
        aqM().aqf();
        m.f(ckV, "dataStreamInputFuncCallBackT bufferedDataReachThresholdCallBackT");
        return 1;
    }

    public enum a {
        NORMAL_FILE(0),
        M3U8_STATIC_FILE(1),
        HLS_FILE(2),
        M3U8_FILE(3),
        XMLY_FORMAT(4),
        FLV_FILE(5);

        private int value;

        a(int i) {
            this.value = 0;
            this.value = i;
        }

        public static a mN(int i) {
            switch (i) {
                case 0:
                    return NORMAL_FILE;
                case 1:
                    return M3U8_STATIC_FILE;
                case 2:
                    return HLS_FILE;
                case 3:
                    return M3U8_FILE;
                case 4:
                    return XMLY_FORMAT;
                case 5:
                    return FLV_FILE;
                default:
                    return null;
            }
        }

        public int value() {
            return this.value;
        }
    }

    public enum b {
        NO_ERR(0),
        ERR_NOTOK(-1),
        ERR_DECODE_NOT_SUPPORT(-2),
        ERR_M3U8_FILE_CONTENT_INVALID(-3),
        ERR_FILE_MANAGER_INNER_ERR(-4),
        ERR_DECODEDATA_FILLIO_FAIL(-5),
        ERR_M3U8STREAM_FILLIO_FAIL(-6),
        ERR_ARCH_NOT_SUPPORT(-7),
        ERR_LIB_NOT_LOADED(-8),
        ERR_XMLY_DEC_ERR(-9),
        ERR_FLV_DEC_ERR(-10),
        ERR_FLV_EXPIRED_ERR(-11);

        private int value;

        b(int i) {
            this.value = 0;
            this.value = i;
        }

        public static b mO(int i) {
            switch (i) {
                case -11:
                    return ERR_FLV_EXPIRED_ERR;
                case -10:
                    return ERR_FLV_DEC_ERR;
                case -9:
                    return ERR_XMLY_DEC_ERR;
                case -8:
                    return ERR_LIB_NOT_LOADED;
                case -7:
                    return ERR_ARCH_NOT_SUPPORT;
                case -6:
                    return ERR_M3U8STREAM_FILLIO_FAIL;
                case -5:
                    return ERR_DECODEDATA_FILLIO_FAIL;
                case -4:
                    return ERR_FILE_MANAGER_INNER_ERR;
                case -3:
                    return ERR_M3U8_FILE_CONTENT_INVALID;
                case -2:
                    return ERR_DECODE_NOT_SUPPORT;
                case -1:
                    return ERR_NOTOK;
                case 0:
                    return NO_ERR;
                default:
                    return ERR_NOTOK;
            }
        }

        public int value() {
            return this.value;
        }
    }

    public int aqT() {
        return this.cVT;
    }

    @Override // com.ximalaya.ting.android.player.x
    public void k(float f, float f2, float f3) {
        this.cOP = f;
        this.cOQ = f2;
        this.cOR = f3;
        c cVar = this.cVL;
        if (cVar != null) {
            cVar.k(f, f2, f3);
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void fz(boolean z) {
        this.cVU = z;
        c cVar = this.cVL;
        if (cVar != null) {
            cVar.fz(z);
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.f fVar) {
        this.cOA = fVar;
    }
}
