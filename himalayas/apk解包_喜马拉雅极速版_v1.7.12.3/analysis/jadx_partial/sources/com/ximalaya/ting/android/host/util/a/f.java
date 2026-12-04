package com.ximalaya.ting.android.host.util.a;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static int cnc;

    public interface a {
        void c(int i, int i2, Intent intent);
    }

    public interface b {
        void h(String str, boolean z);

        void hi(String str);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface c {
        void a(Integer num, a aVar);

        void d(Integer num);
    }

    public static void a(final Activity activity, final Fragment fragment, final Uri uri, final c cVar, final b bVar, e eVar) {
        final File fileJR = l.jR(System.currentTimeMillis() + "_temp.jpg");
        final int iZS = ZS();
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().a(new android.support.v4.app.j.b() { // from class: com.ximalaya.ting.android.host.util.a.f.1
                @Override // android.support.v4.app.j.b
                public void onFragmentDestroyed(android.support.v4.app.j jVar, Fragment fragment2) {
                    if (fragment2 == fragment) {
                        cVar.d(Integer.valueOf(iZS));
                        ((FragmentActivity) activity).getSupportFragmentManager().a(this);
                    }
                }
            }, true);
        }
        cVar.a(Integer.valueOf(iZS), new a() { // from class: com.ximalaya.ting.android.host.util.a.f.2
            @Override // com.ximalaya.ting.android.host.util.a.f.a
            public void c(int i, int i2, Intent intent) {
                cVar.d(Integer.valueOf(i));
                if (i == iZS) {
                    if (i2 == -1) {
                        b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.h(fileJR.getAbsolutePath(), true);
                            return;
                        }
                        return;
                    }
                    b bVar3 = bVar;
                    if (bVar3 != null) {
                        bVar3.hi("获取图片失败");
                    }
                }
            }
        });
        Intent intent = new Intent("com.android.camera.action.CROP");
        try {
            intent.setDataAndType(uri, "image/*");
            intent.putExtra("crop", "true");
            intent.putExtra("aspectX", eVar.ZK());
            intent.putExtra("aspectY", eVar.ZL());
            intent.putExtra("outputX", eVar.ZM());
            intent.putExtra("outputY", eVar.ZN());
            intent.putExtra("scale", eVar.ZO());
            intent.putExtra("scaleUpIfNeeded", eVar.ZP());
            intent.putExtra("output", com.ximalaya.ting.android.framework.g.j.fromFile(fileJR));
            intent.putExtra("return-data", false);
            intent.putExtra("outputFormat", eVar.ZQ());
            com.ximalaya.ting.android.framework.g.j.l(intent);
            activity.startActivityForResult(intent, iZS);
        } catch (Exception e) {
            e.printStackTrace();
            com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.util.a.f.3
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    try {
                        String strN = com.ximalaya.ting.android.framework.g.j.n(uri);
                        if (strN == null) {
                            f.a(activity, bVar);
                        } else {
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strN);
                            if (fileJR == null) {
                                f.a(activity, bVar);
                            } else {
                                com.ximalaya.ting.android.framework.g.c.b(bitmapDecodeFile, fileJR.getAbsolutePath(), fileJR.getName());
                                activity.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.util.a.f.3.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (bVar != null) {
                                            bVar.h(fileJR.getAbsolutePath(), false);
                                        }
                                    }
                                });
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Activity activity, final b bVar) {
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.util.a.f.4
                @Override // java.lang.Runnable
                public void run() {
                    b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.hi("获取图片失败");
                    }
                }
            });
        }
    }

    private static int ZS() {
        if ((cnc & (-65536)) != 0) {
            cnc = 0;
        }
        int i = cnc + 1;
        cnc = i;
        return i;
    }
}
