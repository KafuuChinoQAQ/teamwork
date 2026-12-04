package com.ximalaya.ting.android.opensdk.player.e;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements Handler.Callback, com.ximalaya.ting.android.opensdk.b.c<Object>, d {

    @com.google.gson.a.c("uploaderType")
    private int cRb;
    private transient c cRc;
    protected transient long cRe;
    private transient Handler mHandler;
    protected Map<String, String> mParams;
    protected transient Queue<String> cRd = new LinkedList();
    private transient boolean cRf = false;

    @com.google.gson.a.c("xmPlayRecord")
    protected com.ximalaya.ting.android.opensdk.model.history.a cRa = new com.ximalaya.ting.android.opensdk.model.history.a();

    protected void B(Map<String, String> map) {
    }

    protected void C(Map<String, String> map) {
    }

    protected abstract String Yj();

    protected String Yk() {
        return null;
    }

    protected void Yl() {
    }

    protected abstract boolean Ym();

    protected boolean Yn() {
        return false;
    }

    protected abstract void Yo();

    protected abstract <T> void a(String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar);

    public abstract Map<String, String> getParams();

    public void onError(int i, String str) {
    }

    @Override // com.ximalaya.ting.android.opensdk.b.c
    public void onSuccess(Object obj) {
    }

    public a(Looper looper) {
        this.mHandler = new Handler(looper, this);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.d
    public void j(int i, Object obj) {
        Message.obtain(this.mHandler, i, obj).sendToTarget();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.d
    public void apg() {
        c cVar = this.cRc;
        if (cVar != null) {
            cVar.a(this);
        }
        this.mHandler.sendEmptyMessage(3);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.d
    public void a(c cVar) {
        this.cRc = cVar;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.d
    public void mF(int i) {
        this.cRb = i;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 0:
                this.cRa.setScreenPlay(true);
                return true;
            case 1:
                this.cRa.setPlayBackProgress(true);
                return true;
            case 2:
                com.ximalaya.ting.android.opensdk.model.history.a aVar = this.cRa;
                aVar.setBlockCount(aVar.getBlockCount() + 1);
                return true;
            case 3:
                api();
                return true;
            case 4:
                this.cRa.setStartTime(System.currentTimeMillis());
                return true;
            case 5:
                if (message.obj != null && (message.obj instanceof Long)) {
                    this.cRa.setDuration((int) ((Long) message.obj).longValue());
                }
                this.cRa.setEndTime(System.currentTimeMillis());
                return true;
            case 6:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setStartedPosition(((Integer) message.obj).intValue());
                }
                return true;
            case 7:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setBreakSecond(((Integer) message.obj).intValue());
                }
                return true;
            case 8:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setDuration(((Integer) message.obj).intValue());
                }
                return true;
            case 9:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setPlayType(((Integer) message.obj).intValue());
                }
                return true;
            case 10:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setPlaySource(((Integer) message.obj).intValue());
                }
                return true;
            case 11:
                if (message.obj != null && (message.obj instanceof String)) {
                    this.cRa.setPlayUrl((String) message.obj);
                }
                return true;
            case 12:
                if (message.obj != null && (message.obj instanceof Long)) {
                    this.cRa.setStartTime(((Long) message.obj).longValue());
                }
                return true;
            case 13:
                if (message.obj != null && (message.obj instanceof Long)) {
                    this.cRa.setLoadingMillisecond(((Long) message.obj).longValue());
                }
                return true;
            case 14:
                if (message.obj != null && (message.obj instanceof Long)) {
                    long jLongValue = ((Long) message.obj).longValue();
                    this.cRa.setBlockCount(this.cRa.getBlockCount() + 1);
                    this.cRa.setBlockDuration(this.cRa.getBlockDuration() + jLongValue);
                }
                return true;
            case 15:
                if (message.obj != null && (message.obj instanceof Long)) {
                    this.cRa.setScreenOffMillisecond(((Long) message.obj).longValue() + this.cRa.getScreenOffMillisecond());
                }
                return true;
            case 16:
            case 30:
            case 34:
            case 36:
            default:
                return false;
            case 17:
                if (message.obj != null && (message.obj instanceof Long)) {
                    this.cRa.setProgramId(((Long) message.obj).longValue());
                }
                return true;
            case 18:
                if (message.obj != null && (message.obj instanceof Long)) {
                    this.cRa.setProgramScheduleId(((Long) message.obj).longValue());
                }
                return true;
            case 19:
                if (message.obj != null && (message.obj instanceof Long)) {
                    this.cRa.setEndTime(((Long) message.obj).longValue());
                }
                return true;
            case 20:
                if (message.obj != null && (message.obj instanceof Long)) {
                    this.cRa.setClientTraffic(((Long) message.obj).longValue());
                }
                return true;
            case 21:
                if (message.obj != null && (message.obj instanceof String)) {
                    this.cRa.setRecSrc((String) message.obj);
                }
                return true;
            case 22:
                if (message.obj != null && (message.obj instanceof String)) {
                    this.cRa.setRecTrack((String) message.obj);
                }
                return true;
            case 23:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setConnectType(((Integer) message.obj).intValue());
                }
                return true;
            case 24:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setConnectDevice(((Integer) message.obj).intValue());
                }
                return true;
            case 25:
                if (message.obj != null && (message.obj instanceof String)) {
                    this.cRa.setConnectDeviceName((String) message.obj);
                }
                return true;
            case 26:
                if (message.obj != null && (message.obj instanceof String)) {
                    this.cRa.setXmUploadPlayResource((String) message.obj);
                }
                return true;
            case 27:
                if (message.obj != null && (message.obj instanceof String)) {
                    this.cRa.setTid((String) message.obj);
                }
                return true;
            case 28:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.getSwitchInSecs().add(Integer.valueOf(((Integer) message.obj).intValue()));
                }
                return true;
            case 29:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.getSwitchOutSecs().add(Integer.valueOf(((Integer) message.obj).intValue()));
                }
                return true;
            case 31:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setShowDurationSec(((Integer) message.obj).intValue());
                }
                return true;
            case 32:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setListenedDuration(((Integer) message.obj).intValue());
                }
                return true;
            case 33:
                if (message.obj != null && (message.obj instanceof Integer)) {
                    this.cRa.setShowType(((Integer) message.obj).intValue());
                }
                return true;
            case 35:
                if (message.obj != null && (message.obj instanceof Long)) {
                    long jLongValue2 = ((Long) message.obj).longValue();
                    com.ximalaya.ting.android.opensdk.model.history.a aVar2 = this.cRa;
                    aVar2.setPauseAllTime(aVar2.getPauseAllTime() + jLongValue2);
                }
                break;
            case 37:
                break;
        }
        if (message.obj != null && (message.obj instanceof Integer)) {
            this.cRa.setNextType(((Integer) message.obj).intValue());
        }
        return true;
    }

    private void aph() {
        if (System.currentTimeMillis() - this.cRe > 86400) {
            this.cRd.clear();
        }
    }

    private void api() {
        if (this.cRf) {
            return;
        }
        this.cRf = true;
        aph();
        if (this.cRd.size() == 0) {
            Yo();
        } else {
            apj();
        }
    }

    protected void apj() {
        String strYj;
        if (Yn()) {
            strYj = Yk();
        } else {
            strYj = Yj();
        }
        boolean z = this.cRd.size() > 0;
        this.mParams = getParams();
        B(this.mParams);
        if (Ym() && z) {
            Yl();
            a(strYj, this.mParams, this);
        } else {
            C(this.mParams);
        }
    }
}
