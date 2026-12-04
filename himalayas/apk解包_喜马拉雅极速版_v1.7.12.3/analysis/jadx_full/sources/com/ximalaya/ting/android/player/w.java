package com.ximalaya.ting.android.player;

import android.content.Context;
import android.text.TextUtils;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class w implements x {
    private boolean cNI;
    private u.c cOt;
    private u.h cOu;
    private u.i cOv;
    private u.d cOw;
    private u.e cOx;
    private u.b cOy;
    private u.g cOz;
    public x cVA;
    private Context cVB;
    private boolean cVC;
    private String cfi;

    private void t(Context context, boolean z) throws Throwable {
        v.fw(context);
        this.cNI = false;
        String strAqC = p.aqC();
        String property = System.getProperty("os.arch");
        if (!TextUtils.isEmpty(strAqC) && !TextUtils.isEmpty(property)) {
            if (strAqC.contains("Marvell") && property.contains("armv5tel")) {
                this.cNI = true;
            }
            m.f(XMediaplayerJNI.ckV, "cpuinfo:" + strAqC + "cpuArch:" + property);
        } else {
            m.f(XMediaplayerJNI.ckV, "cpuinfo null:" + strAqC + "cpuArch:" + property);
        }
        this.cVA = u(context, z);
    }

    public w(Context context, boolean z, boolean z2) throws Throwable {
        this.cNI = false;
        if (context == null) {
            throw new RuntimeException("context cannot be null!!!!!!");
        }
        this.cVB = context.getApplicationContext();
        v.fw(this.cVB);
        if (z2) {
            this.cNI = true;
            this.cVA = u(this.cVB, z);
        } else {
            t(this.cVB, z);
        }
    }

    private x u(Context context, boolean z) {
        if (this.cNI) {
            this.cVA = new s();
        } else {
            m.log("jniHandler newXMediaplayer XMediaPlayer");
            this.cVA = new u(context, z);
        }
        return this.cVA;
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getPlayState() {
        return this.cVA.getPlayState();
    }

    @Override // com.ximalaya.ting.android.player.x
    public XMediaplayerJNI.a aqE() {
        return this.cVA.aqE();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(FileDescriptor fileDescriptor, String str) {
        this.cfi = str;
        this.cVA.a(fileDescriptor, str);
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getCurrentPosition() {
        return this.cVA.getCurrentPosition();
    }

    @Override // com.ximalaya.ting.android.player.x
    public int getDuration() {
        return this.cVA.getDuration();
    }

    @Override // com.ximalaya.ting.android.player.x
    public boolean isPlaying() {
        return this.cVA.isPlaying();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void pause() {
        this.cVA.pause();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void prepareAsync() {
        this.cVA.prepareAsync();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void release() {
        this.cVA.release();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void reset() {
        this.cVA.reset();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void seekTo(int i) {
        this.cVA.seekTo(i);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void setDataSource(String str) {
        this.cfi = str;
        this.cVA.setDataSource(str);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.b bVar) {
        this.cOy = bVar;
        this.cVA.a(this.cOy);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.c cVar) {
        this.cOt = cVar;
        this.cVA.a(this.cOt);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.d dVar) {
        this.cOw = dVar;
        this.cVA.a(new u.d() { // from class: com.ximalaya.ting.android.player.w.1
            @Override // com.ximalaya.ting.android.player.u.d
            public boolean a(x xVar, int i, int i2, String str) throws Throwable {
                if (i2 != -1011) {
                    if (w.this.cOw != null) {
                        return w.this.cOw.a(w.this.cVA, i, i2, str);
                    }
                    return false;
                }
                w wVar = w.this;
                wVar.v(wVar.cVB, w.this.cVC);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(Context context, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        this.cNI = true;
        this.cVA.a((u.b) null);
        this.cVA.a((u.c) null);
        this.cVA.a((u.d) null);
        this.cVA.a((u.e) null);
        this.cVA.a((u.h) null);
        this.cVA.a((u.i) null);
        this.cVA.a((u.g) null);
        this.cVA = u(context, z);
        this.cVA.a(this.cOy);
        this.cVA.a(this.cOt);
        this.cVA.a(this.cOw);
        this.cVA.a(this.cOx);
        this.cVA.a(this.cOu);
        this.cVA.a(this.cOv);
        this.cVA.a(this.cOz);
        if (TextUtils.isEmpty(this.cfi)) {
            return;
        }
        if (this.cfi.startsWith("http")) {
            this.cVA.setDataSource(this.cfi);
        } else {
            try {
                fileInputStream = new FileInputStream(this.cfi);
                try {
                    this.cVA.a(fileInputStream.getFD(), this.cfi);
                } catch (Exception unused) {
                    if (fileInputStream != null) {
                    }
                    this.cVA.prepareAsync();
                } catch (Throwable th) {
                    th = th;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            try {
                fileInputStream.close();
            } catch (IOException unused4) {
            }
        }
        this.cVA.prepareAsync();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.e eVar) {
        this.cOx = eVar;
        this.cVA.a(this.cOx);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.h hVar) {
        this.cOu = hVar;
        this.cVA.a(this.cOu);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.i iVar) {
        this.cOv = iVar;
        this.cVA.a(this.cOv);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.g gVar) {
        this.cOz = gVar;
        this.cVA.a(this.cOz);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void setVolume(float f, float f2) {
        this.cVA.setVolume(f, f2);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void start() {
        this.cVA.start();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void stop() {
        this.cVA.stop();
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(com.ximalaya.ting.android.player.model.a aVar) {
        t.b(aVar);
    }

    @Override // com.ximalaya.ting.android.player.x
    public void k(float f, float f2, float f3) {
        x xVar = this.cVA;
        if (xVar != null) {
            xVar.k(f, f2, f3);
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void lZ(String str) {
        x xVar = this.cVA;
        if (xVar != null) {
            xVar.lZ(str);
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void fz(boolean z) {
        x xVar = this.cVA;
        if (xVar != null) {
            xVar.fz(z);
        }
    }

    @Override // com.ximalaya.ting.android.player.x
    public void a(u.f fVar) {
        x xVar = this.cVA;
        if (xVar != null) {
            xVar.a(fVar);
        }
    }
}
