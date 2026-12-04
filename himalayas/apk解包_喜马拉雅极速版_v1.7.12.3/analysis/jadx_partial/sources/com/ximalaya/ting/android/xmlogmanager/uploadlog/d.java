package com.ximalaya.ting.android.xmlogmanager.uploadlog;

import android.content.Context;
import com.ximalaya.ting.android.xmlog.XmLogger;
import com.ximalaya.ting.android.xmlog.action.IUploadSyncLogHandler;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.ac;
import okhttp3.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends e implements IUploadSyncLogHandler {
    private com.ximalaya.ting.android.xmlogmanager.uploadlog.b cYU;
    private int cYV;
    private ThreadPoolExecutor cZa;
    private Context context;
    private String url;
    private ExecutorService aXL = Executors.newCachedThreadPool();
    private BlockingQueue<String> cYZ = new LinkedBlockingQueue(150);

    public d(Context context, String str, com.ximalaya.ting.android.xmlogmanager.uploadlog.b bVar) {
        this.cYU = bVar;
        this.url = str;
        this.context = context;
    }

    @Override // com.ximalaya.ting.android.xmlog.action.IUploadSyncLogHandler
    public void uploadSyncLog(String str) {
        mF(str);
    }

    private void mF(String str) {
        if (XmLogger.enableSyncLog() && !this.aXL.isShutdown()) {
            this.aXL.submit(new b(this.cYZ, str));
        } else {
            this.aXL.shutdown();
        }
    }

    private class b implements Callable {
        private BlockingQueue<String> cZc;
        private String cZd;

        public b(BlockingQueue<String> blockingQueue, String str) {
            this.cZc = blockingQueue;
            this.cZd = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: asb, reason: merged with bridge method [inline-methods] */
        public Void call() {
            while (XmLogger.enableSyncLog()) {
                try {
                    this.cZc.put(this.cZd);
                    d.this.apg();
                    return null;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (Exception unused2) {
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void apg() {
        if (this.cZa == null) {
            synchronized (this) {
                if (this.cZa == null) {
                    this.cZa = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.ximalaya.ting.android.xmlogmanager.uploadlog.d.1
                        @Override // java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            return new Thread(runnable, "xmlog 同步线程");
                        }
                    });
                }
            }
        }
        this.cZa.execute(new a());
    }

    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Global globalYI;
            String str;
            while (d.this.cYZ.size() > 0) {
                try {
                    try {
                        if (!d.this.asa()) {
                            String str2 = (String) d.this.cYZ.take();
                            if (XmLogger.enableAsyncLog()) {
                                XmLogger.log(str2);
                                return;
                            }
                            return;
                        }
                        String str3 = (String) d.this.cYZ.take();
                        String strCreateJsonStr = null;
                        try {
                            globalYI = d.this.cYU.YI();
                        } catch (Exception e) {
                            e.printStackTrace();
                            globalYI = null;
                        }
                        short length = 0;
                        if (globalYI != null) {
                            strCreateJsonStr = globalYI.createJsonStr();
                            try {
                                length = (short) strCreateJsonStr.getBytes("UTF-8").length;
                            } catch (UnsupportedEncodingException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (strCreateJsonStr != null) {
                            str = strCreateJsonStr + str3;
                        } else {
                            str = str3;
                        }
                        byte[] bArrA = f.a(str, length, "UTF-8");
                        if (bArrA == null) {
                            return;
                        }
                        d.this.e(str3, com.ximalaya.ting.android.xmlogmanager.uploadlog.a.d(bArrA, "shfkdlkjf&sdf#13"));
                    } catch (Exception unused) {
                    }
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean asa() {
        if (this.cZe <= 0 || this.cYV <= 0) {
            return canUpload();
        }
        return (this.cZe + ((long) (this.cYV * 1000))) - System.currentTimeMillis() <= 0;
    }

    private void HZ() {
        com.ximalaya.ting.android.xmlogmanager.uploadlog.b bVar = this.cYU;
        x xVarLF = bVar != null ? bVar.LF() : null;
        if (xVarLF == null) {
            com.ximalaya.ting.httpclient.d.atu().a(com.ximalaya.ting.httpclient.e.fQ(this.context));
        } else {
            com.ximalaya.ting.httpclient.d.atu().a(new com.ximalaya.ting.httpclient.e.a(this.context).b(xVarLF).atw());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str, byte[] bArr) {
        try {
            HZ();
            this.cZe = System.currentTimeMillis();
            ase();
            ac acVarAtx = com.ximalaya.ting.httpclient.d.atu().mU(this.url).c("log", null, bArr).atx();
            if (acVarAtx != null && acVarAtx.isSuccessful()) {
                this.cZf = 0;
                this.cYV = new JSONObject(acVarAtx.aDE().string()).optInt("nextDelay", 0);
            } else {
                if (XmLogger.enableAsyncLog()) {
                    XmLogger.log(str);
                }
                this.cZf++;
            }
        } catch (IOException e) {
            this.cZf++;
            e.printStackTrace();
        } catch (Exception unused) {
            this.cZf++;
        }
    }
}
