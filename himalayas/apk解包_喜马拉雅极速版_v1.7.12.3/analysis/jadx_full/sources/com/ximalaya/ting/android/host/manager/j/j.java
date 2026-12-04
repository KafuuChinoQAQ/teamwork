package com.ximalaya.ting.android.host.manager.j;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.service.DownloadXmlyFullService;
import com.ximalaya.ting.android.host.util.a.l;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static int cbD = 0;
    public static int cbE = 1;
    public static int cbF = 2;
    public static int cbG = 3;
    private static volatile j cbH;
    private int cbI = 0;

    private String VK() {
        return "喜马拉雅完整版";
    }

    private String VL() {
        return "https://m.ximalaya.com/down";
    }

    public static j VG() {
        if (cbH == null) {
            synchronized (j.class) {
                if (cbH == null) {
                    cbH = new j();
                }
            }
        }
        return cbH;
    }

    public void VH() {
        Activity mainActivity = BaseApplication.getMainActivity();
        if (!(mainActivity instanceof MainActivity)) {
            com.ximalaya.ting.android.framework.g.g.fz("下载失败");
            return;
        }
        int i = this.cbI;
        if (i == cbG) {
            com.ximalaya.ting.android.framework.g.g.fz("正在下载" + VK());
            return;
        }
        if (i == cbE) {
            if (hK(DownloadXmlyFullService.jx(VK()))) {
                return;
            } else {
                this.cbI = cbD;
            }
        }
        if (!com.ximalaya.ting.android.host.util.c.c.eB(mainActivity)) {
            com.ximalaya.ting.android.framework.g.g.fz("目前网络差，请稍后操作～");
            return;
        }
        com.ximalaya.ting.android.xmutil.f.a aVarFM = com.ximalaya.ting.android.xmutil.f.fM(MainApplication.getMyApplicationContext());
        if (aVarFM != com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID && aVarFM != com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_WIFI) {
            VI();
        } else {
            VJ();
        }
    }

    private void VI() {
        Activity mainActivity = BaseApplication.getMainActivity();
        if (!(mainActivity instanceof MainActivity)) {
            com.ximalaya.ting.android.framework.g.g.fz("下载失败");
        } else {
            new com.ximalaya.ting.android.host.view.other.a(mainActivity).J("未连WIFI，是否允许流量下载？").d("允许", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.manager.j.j.1
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    j.this.VJ();
                }
            }).e("取消", null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void VJ() {
        Activity mainActivity = BaseApplication.getMainActivity();
        if (!(mainActivity instanceof MainActivity)) {
            com.ximalaya.ting.android.framework.g.g.fz("下载失败");
            return;
        }
        String strVL = VL();
        String strVK = VK();
        MainActivity mainActivity2 = (MainActivity) mainActivity;
        Intent intent = new Intent(mainActivity2, (Class<?>) DownloadXmlyFullService.class);
        intent.putExtra("apk_name", strVK);
        intent.putExtra("download_url", strVL);
        intent.putExtra(DownloadXmlyFullService.clb, false);
        mainActivity2.startService(intent);
        com.ximalaya.ting.android.framework.g.g.fz("开始下载" + strVK);
    }

    public void ks(int i) {
        this.cbI = i;
    }

    private boolean hK(String str) {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return false;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            com.ximalaya.ting.android.framework.g.j.a(myApplicationContext, intent, "application/vnd.android.package-archive", file, true);
            if (Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            l.j(myApplicationContext, intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
