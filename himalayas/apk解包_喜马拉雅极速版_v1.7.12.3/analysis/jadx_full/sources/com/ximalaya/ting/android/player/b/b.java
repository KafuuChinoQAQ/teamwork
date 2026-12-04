package com.ximalaya.ting.android.player.b;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.ximalaya.ting.android.player.XMediaplayerJNI;
import com.ximalaya.ting.android.player.m;
import com.ximalaya.ting.android.player.model.JNIDataModel;
import com.ximalaya.ting.android.player.p;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private XMediaplayerJNI cTJ;
    private c cWX;
    private int cWY = TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_BAD_INTERLEAVING;
    private volatile boolean cTM = false;
    private volatile boolean isFirst = true;
    private int cWZ = 100;
    private Object cXa = new Object();
    private boolean isRunning = false;
    private LinkedBlockingQueue<com.ximalaya.ting.android.player.d> cTK = new LinkedBlockingQueue<>(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);

    public b(XMediaplayerJNI xMediaplayerJNI) {
        this.cTJ = xMediaplayerJNI;
    }

    public int c(JNIDataModel jNIDataModel) {
        m.f(XMediaplayerJNI.ckV, "FlvLiveAudioFile readData start time:" + System.currentTimeMillis());
        aqu();
        com.ximalaya.ting.android.player.d dVarPoll = null;
        try {
            if (this.cTK.size() > 0 || p.fv(this.cTJ.mContext)) {
                m.f(XMediaplayerJNI.ckV, "flv readDataT wait");
                this.cTM = true;
                dVarPoll = this.cTK.poll(20000L, TimeUnit.MILLISECONDS);
                this.cTM = false;
                m.f(XMediaplayerJNI.ckV, "flv readDataT wait end");
            }
            if (dVarPoll != null && dVarPoll.errorCode == this.cWY) {
                m.f(XMediaplayerJNI.ckV, "flv dataStreamInputFuncCallBackT releae last data");
                release();
                return -2;
            }
            m.f(XMediaplayerJNI.ckV, "flv dataStreamInputFuncCallBackT 3");
            if (dVarPoll != null && !dVarPoll.cUg) {
                if (dVarPoll.aqm()) {
                    release();
                    return 0;
                }
                jNIDataModel.buf = dVarPoll.getBuffer().array();
                jNIDataModel.fileSize = jNIDataModel.buf.length;
                jNIDataModel.bufSize = jNIDataModel.buf.length;
                m.f(XMediaplayerJNI.ckV, "flv buf fileSize:" + jNIDataModel.fileSize);
                return jNIDataModel.buf.length;
            }
            m.f(XMediaplayerJNI.ckV, "flv dataStreamInputFuncCallBackT timeout item null");
            release();
            return -1;
        } catch (InterruptedException unused) {
            release();
            return -1;
        }
    }

    private void aqu() {
        c cVar = this.cWX;
        if (cVar == null || cVar.aqx()) {
            this.cTK = new LinkedBlockingQueue<>(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            c cVar2 = this.cWX;
            if (cVar2 != null) {
                cVar2.fC(false);
            }
            XMediaplayerJNI xMediaplayerJNI = this.cTJ;
            this.cWX = new c(xMediaplayerJNI, xMediaplayerJNI.getPlayUrl(), this.cTK);
            this.isRunning = false;
            this.isFirst = true;
        }
        if (this.cWX.isAlive() || this.isRunning) {
            return;
        }
        this.isRunning = true;
        this.cWX.start();
    }

    public void release() {
        m.f(XMediaplayerJNI.ckV, "flv FlvLiveFile relase readDataT");
        this.isRunning = false;
        c cVar = this.cWX;
        if (cVar != null) {
            cVar.close();
        }
        LinkedBlockingQueue<com.ximalaya.ting.android.player.d> linkedBlockingQueue = this.cTK;
        if (linkedBlockingQueue != null) {
            int size = linkedBlockingQueue.size();
            m.f(XMediaplayerJNI.ckV, "flv readDataT relase isPollData:" + this.cTM + " size:" + size);
            if (size == 0 && this.cTM) {
                m.f(XMediaplayerJNI.ckV, "flv readDataT relase put last buf item start");
                com.ximalaya.ting.android.player.d dVar = new com.ximalaya.ting.android.player.d();
                dVar.cUg = true;
                dVar.errorCode = this.cWY;
                this.cTK.add(dVar);
                m.f(XMediaplayerJNI.ckV, "flv readDataT relase put last buf item end");
                return;
            }
            m.f(XMediaplayerJNI.ckV, "flv readDataT relase clear item start");
            this.cTK.clear();
            m.f(XMediaplayerJNI.ckV, "flv readDataT relase clear item end");
        }
    }
}
