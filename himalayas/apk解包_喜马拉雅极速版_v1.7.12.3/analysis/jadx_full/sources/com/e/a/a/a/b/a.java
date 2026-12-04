package com.e.a.a.a.b;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<E> {
    private boolean cID;
    private final Context context;
    private final int dGh;
    private final b dGi;
    private int dGj;
    private c<E> dGk;
    final Thread dGl;
    private long dGm;
    private AtomicBoolean dGn;
    private final Handler handler;
    private String url;

    /* JADX INFO: renamed from: com.e.a.a.a.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0107a {
        void cL(int i, int i2);
    }

    protected abstract void a(String str, InterfaceC0107a interfaceC0107a);

    public a(Context context, String str) {
        this(context, str, 30, 60, 30000);
    }

    public a(Context context, String str, int i, int i2, int i3) {
        this.dGi = new b();
        this.dGl = new Thread("Record-Statistics-thread") { // from class: com.e.a.a.a.b.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws Throwable {
                while (!a.this.cID) {
                    BufferedReader bufferedReader = null;
                    try {
                        try {
                            int iABu = a.this.dGi.aBu();
                            if (iABu != -1) {
                                int iABv = a.this.dGk.aBv();
                                if (iABu != 1 || iABv != 0) {
                                    File fileABw = a.this.dGk.aBw();
                                    if (fileABw != null) {
                                        FileInputStream fileInputStream = new FileInputStream(fileABw);
                                        if (fileInputStream.available() > 1048576) {
                                            fileInputStream.close();
                                            a.this.dGk.T(fileABw);
                                            Log.i("statistics", "delete statistics cache file beacause it's too large");
                                        } else {
                                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream));
                                            try {
                                                StringBuilder sb = new StringBuilder();
                                                while (true) {
                                                    String line = bufferedReader2.readLine();
                                                    if (line == null) {
                                                        break;
                                                    } else {
                                                        sb.append(line);
                                                    }
                                                }
                                                d(sb.toString(), fileABw);
                                                if (iABu == 3 && a.this.cID) {
                                                    Log.i("statistics", "statistics service closed");
                                                }
                                                try {
                                                    bufferedReader2.close();
                                                } catch (Exception unused) {
                                                }
                                            } catch (InterruptedException unused2) {
                                                bufferedReader = bufferedReader2;
                                                if (bufferedReader != null) {
                                                    bufferedReader.close();
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                bufferedReader = bufferedReader2;
                                                Log.i("statistics", "", e);
                                                if (bufferedReader != null) {
                                                    bufferedReader.close();
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                bufferedReader = bufferedReader2;
                                                if (bufferedReader != null) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Exception unused3) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (InterruptedException unused4) {
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
            }

            private void d(String str2, final File file) {
                a.this.a(str2, new InterfaceC0107a() { // from class: com.e.a.a.a.b.a.1.1
                    @Override // com.e.a.a.a.b.a.InterfaceC0107a
                    public void cL(int i4, int i5) {
                        if (i4 == 200 && i5 == 0) {
                            a.this.dGk.T(file);
                            return;
                        }
                        Log.i("statistics", "upload failed with " + i4);
                    }
                });
            }
        };
        this.dGm = System.currentTimeMillis();
        this.dGn = new AtomicBoolean(true);
        this.handler = new Handler() { // from class: com.e.a.a.a.b.a.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (a.this.cID) {
                }
                switch (message.what) {
                    case CommonCode.StatusCode.API_CLIENT_EXPIRED /* 1001 */:
                        a.this.flush();
                        a.this.dGm = System.currentTimeMillis();
                        break;
                    case 1002:
                        if (a.this.dGn.compareAndSet(true, false)) {
                            a.this.dGm = System.currentTimeMillis();
                        }
                        Object obj = message.obj;
                        if (a.this.dGk.count() < a.this.dGh) {
                            if (a.this.dGk.bG(obj) >= 0) {
                                a.this.dGi.op(1);
                                long jCurrentTimeMillis = System.currentTimeMillis() - a.this.dGm;
                                removeMessages(CommonCode.StatusCode.API_CLIENT_EXPIRED);
                                double d = jCurrentTimeMillis;
                                double d2 = a.this.dGj;
                                Double.isNaN(d2);
                                if (d <= d2 * 1.3d) {
                                    sendEmptyMessageDelayed(CommonCode.StatusCode.API_CLIENT_EXPIRED, a.this.dGj);
                                } else {
                                    sendEmptyMessage(CommonCode.StatusCode.API_CLIENT_EXPIRED);
                                }
                            }
                        }
                        break;
                    case 1003:
                        a.this.dGi.op(3);
                        break;
                }
            }
        };
        this.context = context;
        this.url = str;
        this.dGh = i2;
        this.dGj = i3;
        this.dGk = O(context, i);
        this.dGl.start();
        this.dGi.op(1);
    }

    protected c<E> O(Context context, int i) {
        return new c<>(context, i);
    }

    protected String getUrl() {
        return this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void push(E e) {
        if (this.cID) {
            return;
        }
        if (e != 0 && (e instanceof com.e.a.a.a.a.c)) {
            ((com.e.a.a.a.a.c) e).ts = System.currentTimeMillis();
        }
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(1002, e));
    }

    public void flush() {
        if (this.cID) {
            return;
        }
        this.dGi.op(2);
    }
}
