package com.ximalaya.ting.android.player;

import com.ximalaya.ting.android.player.model.JNIDataModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private XMediaplayerJNI cTJ;
    private LinkedBlockingQueue<d> cTK;
    private String cUr;
    private j cUt;
    private String cfi;
    private List<String> cUs = new ArrayList();
    private volatile boolean cTM = false;
    private boolean isRunning = false;
    private int lastIndex = -1;

    public int aqa() throws Throwable {
        if (this.cUt == null || aqt() == 0) {
            return 0;
        }
        m.f(XMediaplayerJNI.ckV, "DownloadThread hls mHlsReadThread.getCacheIndex():" + this.cUt.aqw() + "getPlayUrlsLength():" + aqt());
        int iAqw = (int) ((((float) (this.cUt.aqw() + (-1))) / ((float) aqt())) * 100.0f);
        if (iAqw < 0) {
            return 0;
        }
        return iAqw;
    }

    public g(String str, XMediaplayerJNI xMediaplayerJNI) {
        this.cUr = str;
        this.cTJ = xMediaplayerJNI;
    }

    public String getPlayUrl() {
        return this.cfi;
    }

    public void i(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.cUs.addAll(Arrays.asList(strArr));
        aqu();
    }

    public String mI(int i) {
        if (i < this.cUs.size()) {
            return this.cUs.get(i);
        }
        return null;
    }

    public int aqt() {
        return this.cUs.size();
    }

    public int getPlayIndex() {
        String str = this.cfi;
        if (str == null) {
            return -1;
        }
        return this.cUs.indexOf(str);
    }

    public long a(JNIDataModel jNIDataModel) throws Throwable {
        boolean z;
        m.f(XMediaplayerJNI.ckV, "hls readData callback:" + System.currentTimeMillis());
        this.cfi = jNIDataModel.filePath;
        if (this.cTJ.aqE().equals(XMediaplayerJNI.a.HLS_FILE)) {
            z = false;
        } else {
            int playIndex = getPlayIndex();
            m.f(XMediaplayerJNI.ckV, "HlsReadThread notify555 curIndex:" + playIndex + "lastIndex:" + this.lastIndex);
            z = this.lastIndex + 1 != playIndex;
            this.lastIndex = playIndex;
        }
        aqu();
        if (z) {
            this.cTK = new LinkedBlockingQueue<>(3);
            this.cUt.a(this.cTK);
        }
        try {
            this.cTM = true;
            d dVarPoll = this.cTK.poll(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS);
            this.cTM = false;
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT 3");
            if (dVarPoll != null && !dVarPoll.cUg) {
                jNIDataModel.buf = dVarPoll.getBuffer().array();
                jNIDataModel.fileSize = jNIDataModel.buf.length;
                return jNIDataModel.fileSize;
            }
            m.f(XMediaplayerJNI.ckV, "dataStreamInputFuncCallBackT timeout item null");
            release();
            return -1L;
        } catch (InterruptedException unused) {
            release();
            return -1L;
        }
    }

    private void aqu() {
        j jVar = this.cUt;
        if (jVar == null || jVar.aqx()) {
            this.cTK = new LinkedBlockingQueue<>(3);
            this.cUt = new j(this, this.cTJ, this.cUr, this.cTK);
            this.isRunning = false;
        }
        if (!this.cUt.isAlive() && !this.isRunning && getPlayIndex() >= 0) {
            this.isRunning = true;
            this.cUt.start();
        }
        this.cUt.aqv();
    }

    public void release() {
        j jVar = this.cUt;
        if (jVar != null) {
            jVar.close();
        }
        LinkedBlockingQueue<d> linkedBlockingQueue = this.cTK;
        if (linkedBlockingQueue != null) {
            if (linkedBlockingQueue.size() == 0 && this.cTM) {
                d dVar = new d();
                dVar.cUg = true;
                dVar.errorCode = 500;
                this.cTK.add(dVar);
                return;
            }
            this.cTK.clear();
        }
    }
}
