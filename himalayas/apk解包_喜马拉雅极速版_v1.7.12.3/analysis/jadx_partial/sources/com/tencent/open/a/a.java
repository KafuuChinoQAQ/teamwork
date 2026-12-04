package com.tencent.open.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class a extends i implements Handler.Callback {
    private Handler aDP;
    private HandlerThread aGj;
    private b bjU;
    private FileWriter bjV;
    private volatile g bjW;
    private volatile g bjX;
    private volatile g bjY;
    private volatile g bjZ;
    private File c;
    private char[] d;
    private volatile boolean i;

    public a(b bVar) {
        this(c.f3536b, true, h.bkf, bVar);
    }

    public a(int i, boolean z, h hVar, b bVar) {
        super(i, z, hVar);
        this.i = false;
        a(bVar);
        this.bjW = new g();
        this.bjX = new g();
        this.bjY = this.bjW;
        this.bjZ = this.bjX;
        this.d = new char[bVar.d()];
        FP();
        this.aGj = new HandlerThread(bVar.c(), bVar.f());
        HandlerThread handlerThread = this.aGj;
        if (handlerThread != null) {
            handlerThread.start();
        }
        if (!this.aGj.isAlive() || this.aGj.getLooper() == null) {
            return;
        }
        this.aDP = new Handler(this.aGj.getLooper(), this);
    }

    public void a() {
        if (this.aDP.hasMessages(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT)) {
            this.aDP.removeMessages(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        }
        this.aDP.sendEmptyMessage(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    @Override // com.tencent.open.a.i
    protected void a(int i, Thread thread, long j, String str, String str2, Throwable th) {
        a(FU().b(i, thread, j, str, str2, th));
    }

    protected void a(String str) {
        this.bjY.a(str);
        if (this.bjY.a() >= FQ().d()) {
            a();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1024) {
            return true;
        }
        f();
        return true;
    }

    private void f() {
        if (Thread.currentThread() == this.aGj && !this.i) {
            this.i = true;
            i();
            try {
                this.bjZ.a(FP(), this.d);
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.bjZ.b();
                throw th;
            }
            this.bjZ.b();
            this.i = false;
        }
    }

    private Writer FP() {
        File fileA = FQ().a();
        if ((fileA != null && !fileA.equals(this.c)) || (this.bjV == null && fileA != null)) {
            this.c = fileA;
            h();
            try {
                this.bjV = new FileWriter(this.c, true);
            } catch (IOException unused) {
                return null;
            }
        }
        return this.bjV;
    }

    private void h() {
        try {
            if (this.bjV != null) {
                this.bjV.flush();
                this.bjV.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void i() {
        synchronized (this) {
            if (this.bjY == this.bjW) {
                this.bjY = this.bjX;
                this.bjZ = this.bjW;
            } else {
                this.bjY = this.bjW;
                this.bjZ = this.bjX;
            }
        }
    }

    public b FQ() {
        return this.bjU;
    }

    public void a(b bVar) {
        this.bjU = bVar;
    }
}
