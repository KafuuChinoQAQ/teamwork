package com.ximalaya.ting.android.xmtrace;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.n;
import com.google.gson.p;
import com.google.gson.t;
import com.ximalaya.ting.android.xmtrace.model.ConfigDataModel;
import com.ximalaya.ting.android.xmtrace.model.ConfigInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static ThreadPoolExecutor cZx = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.ximalaya.ting.android.xmtrace.a.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "埋点配置文件下载线程");
        }
    });

    public static void a(b bVar) {
        if (bVar == null) {
            return;
        }
        cZx.execute(new c(bVar));
    }

    public static void mI(String str) {
        cZx.execute(new RunnableC0293a(str));
    }

    static class c implements Runnable {
        b cZF;

        c(b bVar) {
            this.cZF = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.cZF.cZB) {
                a.b(this.cZF);
            } else {
                a.c(this.cZF);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.xmtrace.a$a, reason: collision with other inner class name */
    static class RunnableC0293a implements Runnable {
        public String downloadUrl;

        public RunnableC0293a(String str) {
            this.downloadUrl = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                byte[] bArrA = com.ximalaya.ting.android.xmtrace.c.d.a(this.downloadUrl, g.asD().asL().asB());
                if (bArrA == null) {
                    return;
                }
                ConfigDataModel configDataModel = (ConfigDataModel) new Gson().fromJson(new String(bArrA, "UTF-8"), ConfigDataModel.class);
                if (configDataModel == null || g.asD().asJ() == null) {
                    return;
                }
                g.asD().asJ().sendMessage(g.asD().asJ().obtainMessage(2, configDataModel));
            } catch (t | com.ximalaya.ting.android.xmtrace.b.a | com.ximalaya.ting.android.xmtrace.b.b | UnsupportedEncodingException | IOException | Exception unused) {
            }
        }
    }

    public static ConfigDataModel a(f fVar, Context context) {
        String str;
        byte[] bArrQ;
        try {
            File file = new File(f.dao, fVar.getConfigFileName());
            byte[] bArrQ2 = file.exists() ? com.ximalaya.ting.android.xmtrace.c.c.Q(file) : null;
            if (bArrQ2 != null) {
                byte[] bArrE = com.ximalaya.ting.android.xmtrace.c.b.e(bArrQ2, f.dav);
                if (com.ximalaya.ting.android.xmtrace.c.e.B(bArrE)) {
                    str = com.ximalaya.ting.android.xmtrace.c.e.f(bArrE, "UTF-8");
                } else {
                    str = new String(bArrE, "UTF-8");
                }
            } else {
                str = null;
            }
            if (str == null && (bArrQ = com.ximalaya.ting.android.xmtrace.c.c.q(context.getResources().getAssets().open("trace.cfg"))) != null && bArrQ.length > 0) {
                byte[] bArrE2 = com.ximalaya.ting.android.xmtrace.c.b.e(bArrQ, f.dav);
                if (com.ximalaya.ting.android.xmtrace.c.e.B(bArrE2)) {
                    str = com.ximalaya.ting.android.xmtrace.c.e.f(bArrE2, "UTF-8");
                } else {
                    str = new String(bArrE2, "UTF-8");
                }
            }
            if (str != null) {
                return (ConfigDataModel) new Gson().fromJson(str, ConfigDataModel.class);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.xmtrace.c.f.e("TraceConfigFileManager", "读取本地配置文件失败");
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ximalaya.ting.android.xmtrace.a$2] */
    public static void a(final String str, final String str2, final String str3, final List<ConfigInfo.OsInfo> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        new AsyncTask<Object, Void, Boolean>() { // from class: com.ximalaya.ting.android.xmtrace.a.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public Boolean doInBackground(Object... objArr) {
                if (g.asD().asL() == null) {
                    return false;
                }
                try {
                    n nVar = new n();
                    nVar.r(com.ximalaya.ting.android.hybridview.e.a.cHK, str);
                    nVar.r("deviceId", str2);
                    nVar.a("requests", new p().bX(new Gson().toJson(objArr[0])));
                    ConfigInfo.VersionInfos versionInfos = (ConfigInfo.VersionInfos) new Gson().fromJson(com.ximalaya.ting.android.xmtrace.c.d.b(str3, nVar.toString(), g.asD().asL().asB()), ConfigInfo.VersionInfos.class);
                    if (versionInfos != null && versionInfos.data != null) {
                        g.b bVarAsJ = g.asD().asJ();
                        if (bVarAsJ == null) {
                            return false;
                        }
                        bVarAsJ.sendMessage(bVarAsJ.obtainMessage(49, new Object[]{true, list.get(0), versionInfos}));
                        return true;
                    }
                    return false;
                } catch (com.ximalaya.ting.android.xmtrace.b.a unused) {
                    return false;
                } catch (com.ximalaya.ting.android.xmtrace.b.b e) {
                    a.bh(e.getMessage(), "un");
                    return false;
                } catch (IOException e2) {
                    a.bh(e2.getMessage(), "io");
                    return false;
                } catch (Exception e3) {
                    a.bh(e3.getMessage(), "ot");
                    return false;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Boolean bool) {
                if (bool.booleanValue()) {
                    return;
                }
                if (list.size() == 1 && ((ConfigInfo.OsInfo) list.get(0)).type == ConfigInfo.TYPE_RN && g.asD().asV() != null) {
                    ConfigInfo.OsInfo osInfo = (ConfigInfo.OsInfo) list.get(0);
                    g.asD().asV().a(osInfo.bundle, osInfo.version, null, 0);
                }
                g.b bVarAsJ = g.asD().asJ();
                if (bVarAsJ == null) {
                    return;
                }
                bVarAsJ.sendMessage(bVarAsJ.obtainMessage(49, new Object[]{false, list.get(0), null}));
            }
        }.execute(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bh(String str, String str2) {
        HashMap map = new HashMap();
        map.put("tag", str2);
        map.put("msg", str);
        g.asD().asL().asB().d("download", "checkV", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(b bVar) {
        g.b bVarAsJ;
        g gVarAsD = g.asD();
        if (gVarAsD == null || bVar == null || gVarAsD.asL() == null) {
            return;
        }
        try {
            com.ximalaya.ting.android.xmtrace.c.f.d("PollingThread", "download config file url: " + bVar.url);
            if (TextUtils.isEmpty(bVar.url)) {
                bVar.errorCode = 20;
                if (bVarAsJ != null) {
                    return;
                } else {
                    return;
                }
            }
            byte[] bArrA = com.ximalaya.ting.android.xmtrace.c.d.a(bVar.url, g.asD().asL().asB());
            if (bArrA == null) {
                bVar.errorCode = 25;
                if (bVarAsJ != null) {
                    return;
                } else {
                    return;
                }
            }
            if (bArrA.length > 4194304) {
                bVar.errorCode = 28;
                bVar.cZC = "" + bArrA.length;
                if (bVarAsJ != null) {
                    return;
                } else {
                    return;
                }
            }
            f(bVar.cZD, bArrA);
            byte[] bArrE = com.ximalaya.ting.android.xmtrace.c.b.e(bArrA, f.dav);
            String strF = com.ximalaya.ting.android.xmtrace.c.e.B(bArrE) ? com.ximalaya.ting.android.xmtrace.c.e.f(bArrE, "UTF-8") : new String(bArrE, "UTF-8");
            if (gVarAsD.asV() != null) {
                gVarAsD.asV().a(bVar.cZE.getBundle(), bVar.cZE.bundleVersion, strF, bVar.cZE.cid);
            }
            if (strF != null) {
                d.asl().t(bVar.cZE.getBundle(), bVar.cZE.bundleVersion, strF);
            }
        } catch (com.ximalaya.ting.android.xmtrace.b.b e) {
            bVar.errorCode = 23;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e.getMessage());
        } catch (IOException e2) {
            bVar.errorCode = 21;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e2.getMessage());
        } catch (UnsupportedEncodingException e3) {
            bVar.errorCode = 27;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e3.getMessage());
        } catch (Exception e4) {
            bVar.errorCode = 25;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e4.getMessage());
        } catch (t e5) {
            bVar.errorCode = 22;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e5.getMessage());
        } catch (com.ximalaya.ting.android.xmtrace.b.a e6) {
            bVar.errorCode = 25;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e6.getMessage());
        } finally {
            if (bVar.errorCode != 0 && gVarAsD.asV() != null) {
                gVarAsD.asV().a(bVar.cZE.getBundle(), bVar.cZE.bundleVersion, null, bVar.cZE.cid);
            }
            if (gVarAsD.asJ() != null) {
                gVarAsD.asJ().sendMessage(gVarAsD.asJ().obtainMessage(48, bVar));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(b bVar) {
        g.b bVarAsJ;
        g gVarAsD = g.asD();
        if (bVar == null || gVarAsD.asL() == null) {
            return;
        }
        try {
            com.ximalaya.ting.android.xmtrace.c.f.d("downLoadAppConfig", "download config file url: " + bVar.url);
            if (TextUtils.isEmpty(bVar.url)) {
                bVar.errorCode = 20;
                if (bVarAsJ != null) {
                    return;
                } else {
                    return;
                }
            }
            byte[] bArrA = com.ximalaya.ting.android.xmtrace.c.d.a(bVar.url, g.asD().asL().asB());
            if (bArrA == null) {
                if (bVarAsJ != null) {
                    return;
                } else {
                    return;
                }
            }
            f(bVar.cZD, bArrA);
            byte[] bArrE = com.ximalaya.ting.android.xmtrace.c.b.e(bArrA, f.dav);
            if (bArrE.length > 4194304) {
                bVar.errorCode = 28;
                bVar.cZC = "" + bArrE.length;
                if (bVarAsJ != null) {
                    return;
                } else {
                    return;
                }
            }
            String strF = com.ximalaya.ting.android.xmtrace.c.e.B(bArrE) ? com.ximalaya.ting.android.xmtrace.c.e.f(bArrE, "UTF-8") : new String(bArrE, "UTF-8");
            if (strF == null) {
                bVar.errorCode = 24;
                if (bVarAsJ != null) {
                    return;
                } else {
                    return;
                }
            }
            ConfigDataModel configDataModel = (ConfigDataModel) new Gson().fromJson(strF, ConfigDataModel.class);
            if (configDataModel == null) {
                bVar.errorCode = 26;
            } else if (gVarAsD.asJ() == null) {
            } else {
                gVarAsD.asJ().sendMessage(gVarAsD.asJ().obtainMessage(2, configDataModel));
            }
        } catch (Exception e) {
            bVar.errorCode = 25;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e.getMessage());
        } catch (UnsupportedEncodingException e2) {
            bVar.errorCode = 27;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e2.getMessage());
        } catch (com.ximalaya.ting.android.xmtrace.b.a e3) {
            bVar.errorCode = 25;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e3.getMessage());
        } catch (IOException e4) {
            bVar.errorCode = 21;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e4.getMessage());
        } catch (t e5) {
            bVar.errorCode = 22;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e5.getMessage());
        } catch (com.ximalaya.ting.android.xmtrace.b.b e6) {
            bVar.errorCode = 23;
            bVar.cZC = com.ximalaya.ting.android.xmtrace.c.e.mG(e6.getMessage());
        } finally {
            if (gVarAsD.asJ() != null) {
                gVarAsD.asJ().sendMessage(gVarAsD.asJ().obtainMessage(48, bVar));
            }
        }
    }

    private static void f(String str, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(new File(f.dao, str));
                    try {
                        fileOutputStream2.write(bArr);
                        fileOutputStream2.close();
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            } catch (IOException e5) {
                e = e5;
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static class b {
        boolean cZB;
        String cZC;
        String cZD;
        ConfigInfo.VersionInfo cZE;
        int errorCode = 0;
        String url;

        public b(ConfigInfo.VersionInfo versionInfo, String str, String str2, boolean z) {
            this.cZE = versionInfo;
            this.url = str;
            this.cZB = z;
            this.cZD = str2;
        }
    }
}
