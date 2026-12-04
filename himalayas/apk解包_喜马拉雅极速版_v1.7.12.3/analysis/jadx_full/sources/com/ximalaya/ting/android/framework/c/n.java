package com.ximalaya.ting.android.framework.c;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class n implements com.ximalaya.ting.android.routeservice.service.d.a {
    private static ArrayList<String> buD = new ArrayList<>();
    private static ArrayList<String> buE = new ArrayList<>();
    private static String buF;
    private static Context mContext;
    private BroadcastReceiver buG;
    private volatile boolean buI;
    private boolean buH = false;
    private List<a> buJ = new CopyOnWriteArrayList();
    private Lock buK = new ReentrantLock();
    private Condition buL = this.buK.newCondition();

    /* JADX INFO: loaded from: classes2.dex */
    interface a {
        void onFinish();
    }

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        mContext = context.getApplicationContext();
        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.framework.c.n.1
            @Override // java.lang.Runnable
            public void run() {
                n.this.cf(n.mContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce(Context context) {
        init(context);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public ArrayList<String> JK() {
        this.buK.lock();
        while (!this.buI) {
            try {
                try {
                    this.buL.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    ArrayList<String> arrayList = buD;
                    this.buK.unlock();
                    return arrayList;
                }
            } catch (Throwable th) {
                this.buK.unlock();
                throw th;
            }
        }
        ArrayList<String> arrayList2 = buD;
        this.buK.unlock();
        return arrayList2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public String JL() {
        this.buK.lock();
        while (!this.buI) {
            try {
                try {
                    this.buL.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    String strJM = JM();
                    this.buK.unlock();
                    return strJM;
                }
            } catch (Throwable th) {
                this.buK.unlock();
                throw th;
            }
        }
        String strJM2 = JM();
        this.buK.unlock();
        return strJM2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String JM() {
        ci(mContext);
        return (buD.size() > 0 ? buD.get(0) : "").replace("download", "images");
    }

    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public void a(final com.ximalaya.ting.android.routeservice.service.d.a.InterfaceC0288a interfaceC0288a) {
        if (interfaceC0288a == null) {
            return;
        }
        if (this.buI) {
            interfaceC0288a.onSuccess(JM());
        } else {
            this.buJ.add(new a() { // from class: com.ximalaya.ting.android.framework.c.n.2
                @Override // com.ximalaya.ting.android.framework.c.n.a
                public void onFinish() {
                    interfaceC0288a.onSuccess(n.this.JM());
                }
            });
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public String JN() {
        this.buK.lock();
        while (!this.buI) {
            try {
                try {
                    this.buL.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    String strJO = JO();
                    this.buK.unlock();
                    return strJO;
                }
            } catch (Throwable th) {
                this.buK.unlock();
                throw th;
            }
        }
        String strJO2 = JO();
        this.buK.unlock();
        return strJO2;
    }

    private String JO() {
        ci(mContext);
        return buD.get(0).replace("download", "saveimgs");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public String JP() {
        this.buK.lock();
        while (!this.buI) {
            try {
                try {
                    this.buL.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    String strJQ = JQ();
                    this.buK.unlock();
                    return strJQ;
                }
            } catch (Throwable th) {
                this.buK.unlock();
                throw th;
            }
        }
        String strJQ2 = JQ();
        this.buK.unlock();
        return strJQ2;
    }

    private String JQ() {
        return buF;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public void fk(String str) {
        if (str == null) {
            return;
        }
        this.buK.lock();
        while (!this.buI) {
            try {
                try {
                    this.buL.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                this.buK.unlock();
                throw th;
            }
        }
        fl(str);
        this.buK.unlock();
    }

    private void fl(String str) {
        buF = str;
        com.ximalaya.ting.android.opensdk.util.m.fr(mContext).av("download_location", buF);
    }

    private boolean JR() {
        String externalStorageState;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
            externalStorageState = null;
        }
        return "mounted".equals(externalStorageState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void cf(Context context) {
        this.buK.lock();
        try {
            this.buI = false;
            buE.clear();
            buD.clear();
            cg(context);
            ch(mContext);
            this.buI = true;
            if (this.buJ != null && this.buJ.size() > 0) {
                Iterator<a> it = this.buJ.iterator();
                while (it.hasNext()) {
                    it.next().onFinish();
                }
            }
            this.buJ.clear();
            this.buL.signalAll();
        } finally {
            this.buK.unlock();
        }
    }

    @SuppressLint({"NewApi"})
    private void cg(Context context) {
        if (buD.size() > 0 || context == null) {
            return;
        }
        if (JR()) {
            if (Build.VERSION.SDK_INT >= 19) {
                File[] externalFilesDirs = context.getExternalFilesDirs("download");
                if (externalFilesDirs != null) {
                    for (File file : externalFilesDirs) {
                        if (file != null && !TextUtils.isEmpty(file.getPath())) {
                            String[] strArrSplit = file.getPath().split("/Android/");
                            if (!TextUtils.isEmpty(strArrSplit[0]) && !buE.contains(strArrSplit[0])) {
                                buD.add(file.getPath());
                                buE.add(strArrSplit[0]);
                            }
                        }
                    }
                }
            } else {
                String path = Environment.getExternalStorageDirectory().getPath();
                if (!buE.contains(path)) {
                    buE.add(path);
                }
                String str = path + "/Android/data/" + context.getPackageName() + "/files/download";
                if (!buD.contains(str)) {
                    buD.add(str);
                }
            }
            String[] strArr = null;
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            try {
                strArr = (String[]) storageManager.getClass().getMethod("getVolumePaths", new Class[0]).invoke(storageManager, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (str2 != null && !str2.contains("usb") && !buE.contains(str2)) {
                        buE.add(str2);
                        buD.add(str2 + "/Android/data/" + context.getPackageName() + "/files/download");
                    }
                }
            }
        }
        if (buD.size() == 0) {
            buD.add(context.getFilesDir().getPath() + "/download");
        }
        Iterator<String> it = buD.iterator();
        while (it.hasNext()) {
            File file2 = new File(it.next());
            if (!file2.exists()) {
                file2.mkdirs();
            }
        }
        Iterator<String> it2 = buD.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            File file3 = new File(next);
            if (!file3.exists() || !file3.isDirectory() || !file3.canWrite()) {
                it2.remove();
            } else {
                try {
                    File file4 = new File(next + File.separator + "temp");
                    file4.createNewFile();
                    if (file4.exists()) {
                        file4.delete();
                    }
                } catch (Exception unused) {
                    it2.remove();
                }
            }
        }
        Iterator<String> it3 = buE.iterator();
        while (it3.hasNext()) {
            String next2 = it3.next();
            File file5 = new File(next2);
            if (!file5.exists() || !file5.isDirectory() || !file5.canWrite()) {
                it3.remove();
            } else {
                try {
                    File file6 = new File(next2 + File.separator + "temp");
                    file6.createNewFile();
                    if (file6.exists()) {
                        file6.delete();
                    }
                } catch (Exception unused2) {
                    it3.remove();
                }
            }
        }
        if (buD.size() == 0 && context != null && context.getFilesDir() != null && !TextUtils.isEmpty(context.getFilesDir().getPath())) {
            String str3 = context.getFilesDir().getPath() + File.separator + "download";
            File file7 = new File(str3);
            if (!file7.exists()) {
                file7.mkdirs();
            }
            buD.add(str3);
        }
        if (buE.size() != 0 || context == null || context.getFilesDir() == null || TextUtils.isEmpty(context.getFilesDir().getPath())) {
            return;
        }
        buE.add(context.getFilesDir().getPath());
    }

    private void ch(Context context) {
        String string = com.ximalaya.ting.android.opensdk.util.m.fr(mContext).getString("download_location");
        String str = null;
        if (!TextUtils.isEmpty(string) && !string.contains(context.getPackageName())) {
            com.ximalaya.ting.android.opensdk.util.m.fr(mContext).av("download_location", "");
        } else if (TextUtils.isEmpty(string) || buD.size() <= 0 || buD.contains(string)) {
            str = string;
        } else {
            com.ximalaya.ting.android.opensdk.util.m.fr(mContext).av("download_location", "");
        }
        if (TextUtils.isEmpty(str) && buD.size() > 0) {
            buF = buD.get(0);
            fl(buF);
        } else {
            buF = str;
        }
    }

    private void ci(Context context) {
        if (context == null || context.getFilesDir() == null || context.getFilesDir().getPath() == null || buD.size() != 0) {
            return;
        }
        String str = context.getFilesDir().getPath() + "/download/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        buD.add(str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public void cj(Context context) {
        this.buK.lock();
        while (!this.buI) {
            try {
                try {
                    this.buL.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                this.buK.unlock();
                throw th;
            }
        }
        JU();
        for (String str : buD) {
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (file.exists()) {
                    com.ximalaya.ting.android.framework.g.k.A(file);
                }
            }
        }
        if (context != null) {
            File filesDir = context.getFilesDir();
            if (filesDir != null) {
                String path = filesDir.getPath();
                if (!TextUtils.isEmpty(path)) {
                    File file2 = new File(path + "/download");
                    if (file2.exists()) {
                        com.ximalaya.ting.android.framework.g.k.A(file2);
                    }
                }
            }
            File file3 = new File(com.ximalaya.ting.android.framework.g.k.cv(context));
            if (file3.exists()) {
                com.ximalaya.ting.android.framework.g.k.A(file3);
            }
        }
        this.buK.unlock();
    }

    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public void JS() {
        if (this.buG == null) {
            this.buG = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.framework.c.n.3
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (n.this.buH) {
                        return;
                    }
                    n.this.ce(context);
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
            intentFilter.addAction("android.intent.action.MEDIA_EJECT");
            intentFilter.addDataScheme("file");
            mContext.registerReceiver(this.buG, intentFilter);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public void JT() {
        BroadcastReceiver broadcastReceiver = this.buG;
        if (broadcastReceiver != null) {
            try {
                mContext.unregisterReceiver(broadcastReceiver);
                this.buG = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.d.a
    public void cS(boolean z) {
        this.buH = z;
    }

    private void JU() {
        Iterator<String> it = buE.iterator();
        while (it.hasNext()) {
            File file = new File(it.next() + "/ting");
            if (file.exists()) {
                x(file);
            }
        }
    }

    private void x(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        x(file2);
                    }
                }
                file.delete();
            }
        }
    }
}
