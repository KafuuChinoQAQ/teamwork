package com.ximalaya.ting.android.host.view;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.g.r;
import com.ximalaya.ting.android.framework.view.pageindicator.CirclePageIndicator;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.view.photoview.PhotoView;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes2.dex */
public class f implements ViewPager.e, View.OnClickListener, View.OnLongClickListener {
    private static final String TAG;
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static int bHG;
    private ProgressBar bzi;
    private ImageView crA;
    private TextView crB;
    private List<c> crC;
    private int crD;
    private boolean[] crE;
    private boolean[] crF;
    private ImageView[] crG;
    private boolean crH;
    private boolean crI;
    private a crJ;
    private PopupWindow crt;
    private RelativeLayout cru;
    private CirclePageIndicator crw;
    private b crx;
    private ImageView crz;
    private View eK;
    private Context mContext;
    private ViewPager rT;
    private boolean crv = false;
    private boolean cry = false;
    private boolean isFullScreen = true;

    public interface a {
        void agy();
    }

    public static class c {
        boolean crM;

        @com.google.gson.a.c("data-large")
        public String crN;

        @com.google.gson.a.c("data-origin")
        public String crO;
        public String thumbUrl;
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ImageViewer.java", f.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.ImageViewer", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "showAtLocation", "android.widget.PopupWindow", "android.view.View:int:int:int", "parent:gravity:x:y", "", "void"), 280);
        aJs = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.view.ImageViewer$4", "", "", "", "void"), 421);
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageScrolled(int i, float f, int i2) {
    }

    static {
        ajc$preClinit();
        TAG = f.class.getSimpleName();
        bHG = -1;
    }

    public f(Context context) {
        this.mContext = context;
        init();
    }

    public void setData(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        ak(aj(list));
    }

    public List<c> aj(List<String> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            c cVar = new c();
            cVar.crN = str;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public void ak(List<c> list) {
        d(list, list != null && list.size() > 1);
    }

    public void d(List<c> list, boolean z) {
        this.crC = list;
        ew(z);
        this.crx.notifyDataSetChanged();
        if (list != null) {
            this.crE = new boolean[list.size()];
            this.crF = new boolean[list.size()];
            this.crG = new ImageView[list.size()];
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.f$1, reason: invalid class name */
    class AnonymousClass1 implements com.ximalaya.ting.android.opensdk.b.c<List<String>> {
        final /* synthetic */ f crK;

        @Override // com.ximalaya.ting.android.opensdk.b.c
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<String> list) {
            this.crK.bzi.setVisibility(8);
            if (this.crK.crt == null || !this.crK.crt.isShowing()) {
                return;
            }
            if (list != null && list.size() > 0) {
                this.crK.setData(list);
            } else {
                com.ximalaya.ting.android.framework.g.g.b(this.crK.mContext, this.crK.mContext.getString(com.ximalaya.ting.android.host.a.h.host_get_photo_fail), this.crK.cru);
            }
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        public void onError(int i, String str) {
            this.crK.bzi.setVisibility(8);
        }
    }

    static final void a(f fVar, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.host.a.e.layout) {
            fVar.dismiss();
            return;
        }
        if (id == com.ximalaya.ting.android.host.a.e.host_pager_image) {
            fVar.dismiss();
            return;
        }
        if (id == com.ximalaya.ting.android.host.a.e.host_save_btn) {
            fVar.kb(fVar.lg(fVar.rT.getCurrentItem()));
            return;
        }
        if (id != com.ximalaya.ting.android.host.a.e.host_tv_browse_origin || fVar.crH) {
            return;
        }
        fVar.crH = true;
        final int currentItem = fVar.rT.getCurrentItem();
        fVar.crC.get(currentItem).crM = true;
        fVar.bzi.setVisibility(0);
        fVar.crI = true;
        com.ximalaya.ting.android.framework.c.h.bZ(fVar.mContext).a(fVar.lg(currentItem), (com.ximalaya.ting.android.framework.c.h.e) null, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.view.f.2
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str, Bitmap bitmap) {
                if (bitmap != null && f.this.crG[currentItem] != null) {
                    f.this.crG[currentItem].setImageBitmap(bitmap);
                    if (f.this.crI) {
                        f.this.crB.setText("加载完成");
                        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                        alphaAnimation.setDuration(1000L);
                        f.this.crB.startAnimation(alphaAnimation);
                        f.this.crB.setVisibility(4);
                    }
                } else {
                    com.ximalaya.ting.android.framework.g.g.fz("下载原图失败");
                }
                f.this.bzi.setVisibility(4);
                f.this.crH = false;
            }
        }, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void f(int i, View view) {
        this.cru.getBackground().setAlpha(255);
        if (!this.crt.isShowing()) {
            if (view == null) {
                return;
            }
            try {
                PopupWindow popupWindow = this.crt;
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) popupWindow, new Object[]{view, org.a.b.a.b.pc(0), org.a.b.a.b.pc(0), org.a.b.a.b.pc(0)});
                try {
                    popupWindow.showAtLocation(view, 0, 0, 0);
                    PluginAgent.aspectOf().afterShowAtLocation(aVarA);
                    if (this.isFullScreen) {
                        this.crz.setBackgroundResource(0);
                        this.crz.setImageResource(com.ximalaya.ting.android.host.a.d.host_live_ting_circle_download);
                        if ((this.mContext instanceof Activity) && ((Activity) this.mContext).getWindow() != null) {
                            ((Activity) this.mContext).getWindow().addFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                        }
                    }
                } catch (Throwable th) {
                    PluginAgent.aspectOf().afterShowAtLocation(aVarA);
                    throw th;
                }
            } catch (Exception unused) {
            }
        }
        List<c> list = this.crC;
        if (list != null && i < list.size()) {
            this.rT.setCurrentItem(i);
        }
        le(i);
        boolean[] zArr = this.crE;
        if (zArr == null || i >= zArr.length || i < 0 || zArr[i]) {
            return;
        }
        this.bzi.setVisibility(0);
    }

    private void init() {
        if (this.crt == null) {
            Activity topActivity = BaseApplication.getTopActivity();
            if (topActivity != null) {
                this.mContext = topActivity;
            }
            this.crt = new PopupWindow(this.mContext);
            this.eK = View.inflate(this.mContext, com.ximalaya.ting.android.host.a.f.host_layout_view_pager, null);
            this.crt.setContentView(this.eK);
            this.cru = (RelativeLayout) this.eK;
            this.cru.setOnClickListener(this);
            AutoTraceHelper.d(this.cru, "");
            this.crw = (CirclePageIndicator) this.eK.findViewById(com.ximalaya.ting.android.host.a.e.host_indicator_dot);
            this.bzi = (ProgressBar) this.eK.findViewById(com.ximalaya.ting.android.host.a.e.host_pb_loading);
            this.rT = (ViewPager) this.eK.findViewById(com.ximalaya.ting.android.host.a.e.host_pager_image);
            this.crz = (ImageView) this.eK.findViewById(com.ximalaya.ting.android.host.a.e.host_save_btn);
            this.crB = (TextView) this.eK.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_browse_origin);
            this.crz.setOnClickListener(this);
            this.crB.setOnClickListener(this);
            AutoTraceHelper.d(this.crz, "");
            AutoTraceHelper.d(this.crA, "");
            AutoTraceHelper.d(this.crB, "");
            this.crx = new b(this, null);
            this.rT.setAdapter(this.crx);
            this.rT.a(this);
            this.crw.setViewPager(this.rT);
            this.crt.setWidth(-1);
            this.crt.setHeight(-1);
            this.crt.setBackgroundDrawable(new BitmapDrawable(this.mContext.getResources(), (Bitmap) null));
            this.crt.setOutsideTouchable(true);
            this.crt.setFocusable(true);
            this.crt.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.ximalaya.ting.android.host.view.f.3
                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    com.ximalaya.ting.android.framework.g.g.Kw();
                    if (f.this.isFullScreen && (f.this.mContext instanceof Activity) && ((Activity) f.this.mContext).getWindow() != null) {
                        ((Activity) f.this.mContext).getWindow().clearFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                    }
                    if (f.this.crJ != null) {
                        f.this.crJ.agy();
                    }
                }
            });
        }
    }

    public void ew(boolean z) {
        if (z) {
            this.crw.setVisibility(0);
        } else {
            this.crw.setVisibility(4);
        }
    }

    @SuppressLint({"NewApi"})
    public void dismiss() {
        this.rT.removeAllViews();
        if (this.crv) {
            AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(this.mContext, com.ximalaya.ting.android.host.a.C0195a.host_fade_out);
            animatorSet.setTarget(this.crt);
            animatorSet.start();
        }
        if (this.crt.isShowing()) {
            this.crt.dismiss();
        }
    }

    public boolean isShowing() {
        return this.crt.isShowing();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        Context context = this.mContext;
        if (context == null || (context instanceof Application)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.ximalaya.ting.android.host.model.j.a(com.ximalaya.ting.android.host.a.d.host_theme_ic_title_bar_download_pressed, "保存图片", 0));
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.mContext, arrayList);
        org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, anonymousClass4);
        try {
            anonymousClass4.show();
            return false;
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.f$4, reason: invalid class name */
    class AnonymousClass4 extends com.ximalaya.ting.android.host.view.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ImageViewer.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.android.host.view.ImageViewer$4", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR);
        }

        AnonymousClass4(Context context, List list) {
            super(context, (List<com.ximalaya.ting.android.host.model.j.a>) list);
        }

        static final void a(AnonymousClass4 anonymousClass4, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            anonymousClass4.dismiss();
            f fVar = f.this;
            f.this.kb(fVar.lg(fVar.rT.getCurrentItem()));
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new g(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private static class d extends com.ximalaya.ting.android.opensdk.util.j<String, Object, Boolean> {
        private Bitmap HC;
        private boolean btT;
        private WeakReference<f> crP;
        private File crQ;
        private String mUrl;

        d(f fVar, String str, Bitmap bitmap, boolean z) {
            this.crP = new WeakReference<>(fVar);
            this.mUrl = str;
            this.HC = bitmap;
            this.btT = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:69:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:? A[SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(String... strArr) throws Throwable {
            String str;
            FileOutputStream fileOutputStream;
            String strFF = com.ximalaya.ting.android.framework.g.k.fF(this.mUrl);
            if (this.btT) {
                if (strFF == null) {
                    strFF = UUID.randomUUID().toString();
                }
                int iLastIndexOf = strFF.lastIndexOf(46);
                if (iLastIndexOf == -1) {
                    str = strFF + ".gif";
                } else {
                    str = strFF.substring(0, iLastIndexOf) + ".gif";
                }
                FileInputStream fileInputStream = null;
                try {
                    String str2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/喜马拉雅/" + str;
                    File file = new File(this.mUrl);
                    if (!file.exists()) {
                        f.a(MainApplication.getMyApplicationContext(), str2, (Bitmap) null);
                        return false;
                    }
                    this.crQ = com.ximalaya.ting.android.framework.g.k.fD(str2);
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        fileOutputStream = new FileOutputStream(this.crQ);
                        try {
                            byte[] bArr = new byte[WXMediaMessage.TITLE_LENGTH_LIMIT];
                            while (true) {
                                int i = fileInputStream2.read(bArr);
                                if (i <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                            }
                            try {
                                fileInputStream2.close();
                            } catch (Exception unused) {
                            }
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused2) {
                            }
                            return true;
                        } catch (Exception e) {
                            fileInputStream = fileInputStream2;
                            e = e;
                            try {
                                e.printStackTrace();
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Exception unused3) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Exception unused5) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (Exception unused6) {
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            fileInputStream = fileInputStream2;
                            th = th2;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                throw th;
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        fileInputStream = fileInputStream2;
                        e = e2;
                        fileOutputStream = null;
                    } catch (Throwable th3) {
                        fileOutputStream = null;
                        fileInputStream = fileInputStream2;
                        th = th3;
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
            } else {
                try {
                    String str3 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/喜马拉雅/" + strFF;
                    this.crQ = com.ximalaya.ting.android.framework.g.k.fD(str3);
                    int i2 = com.ximalaya.ting.android.framework.g.c.bvZ;
                    com.ximalaya.ting.android.framework.g.c.bvZ = 100;
                    boolean zB = com.ximalaya.ting.android.framework.g.c.b(this.HC, str3, strFF);
                    com.ximalaya.ting.android.framework.g.c.bvZ = i2;
                    f.a(MainApplication.getMyApplicationContext(), str3, this.HC);
                    return Boolean.valueOf(zB);
                } catch (IOException unused7) {
                    return false;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            f fVar = this.crP.get();
            if (fVar == null) {
                return;
            }
            if (!bool.booleanValue()) {
                com.ximalaya.ting.android.framework.g.g.b(fVar.mContext, "图片保存失败", fVar.cru);
            } else {
                try {
                    if (!this.mUrl.endsWith(".gif")) {
                        MediaStore.Images.Media.insertImage(fVar.mContext.getContentResolver(), this.crQ.getAbsolutePath(), "喜马拉雅", "");
                    }
                    fVar.mContext.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", com.ximalaya.ting.android.framework.g.j.fromFile(this.crQ)));
                    com.ximalaya.ting.android.framework.g.g.a(fVar.mContext, "图片已保存", fVar.cru);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
            fVar.bzi.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Context context, String str, Bitmap bitmap) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.xmutil.d.d("xm_viewer", "writeImageToContextProvider path = " + str);
        ContentValues contentValues = new ContentValues(4);
        contentValues.put("_data", str);
        contentValues.put("mime_type", "image/jpeg");
        contentValues.put("width", Integer.valueOf(bitmap != null ? bitmap.getWidth() : 0));
        contentValues.put("height", Integer.valueOf(bitmap != null ? bitmap.getHeight() : 0));
        ContentResolver contentResolver = context.getContentResolver();
        if (Environment.getExternalStorageState().equals("mounted")) {
            com.ximalaya.ting.android.xmutil.d.d(TAG, "writeImageToContextProvider EXTERNAL_CONTENT_URI path = " + str);
            Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert != null) {
                com.ximalaya.ting.android.xmutil.d.d(TAG, "writeImageToContextProvider EXTERNAL_CONTENT_URI uri = " + uriInsert.toString());
            }
        } else {
            com.ximalaya.ting.android.xmutil.d.d(TAG, "writeImageToContextProvider INTERNAL_CONTENT_URI path = " + str);
            Uri uriInsert2 = contentResolver.insert(MediaStore.Images.Media.INTERNAL_CONTENT_URI, contentValues);
            if (uriInsert2 != null) {
                com.ximalaya.ting.android.xmutil.d.d(TAG, "writeImageToContextProvider EXTERNAL_CONTENT_URI uri = " + uriInsert2.toString());
            }
        }
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", com.ximalaya.ting.android.framework.g.j.fromFile(new File(str))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kb(final String str) {
        if (this.bzi.getVisibility() == 0) {
            return;
        }
        this.bzi.setVisibility(0);
        com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).a(str, (com.ximalaya.ting.android.framework.c.h.e) null, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.view.f.5
            @Override // com.ximalaya.ting.android.framework.c.h.a
            public void e(String str2, Bitmap bitmap) {
                String str3;
                if (bitmap == null || (str3 = str) == null || str2 == null) {
                    return;
                }
                new d(f.this, str2, bitmap, com.ximalaya.ting.android.framework.c.h.fh(str3)).o(new String[0]);
            }
        }, false);
    }

    @Override // android.support.v4.view.ViewPager.e
    public void onPageSelected(int i) {
        le(i);
        this.crI = false;
        if (!this.crE[i]) {
            this.bzi.setVisibility(0);
        } else {
            this.bzi.setVisibility(4);
        }
    }

    private void le(int i) {
        if (this.crB == null) {
            return;
        }
        List<c> list = this.crC;
        if (list == null || i > list.size() || i < 0) {
            this.crB.setVisibility(4);
            return;
        }
        if (!lf(i) && i < this.crC.size() && this.crC.get(i) != null && !TextUtils.isEmpty(this.crC.get(i).crO)) {
            this.crB.setText("查看原图");
            this.crB.setVisibility(0);
        } else {
            this.crB.setVisibility(4);
        }
    }

    private boolean lf(int i) {
        List<c> list = this.crC;
        if (list == null || i >= list.size() || TextUtils.isEmpty(this.crC.get(i).crN) || TextUtils.isEmpty(this.crC.get(i).crO)) {
            return false;
        }
        return this.crC.get(i).crM || com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).eZ(this.crC.get(i).crO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String lg(int i) {
        try {
            String str = lf(i) ? this.crC.get(i).crO : null;
            return TextUtils.isEmpty(str) ? this.crC.get(i).crN : str;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String lh(int i) {
        List<c> list;
        if (i < 0 || (list = this.crC) == null || i >= list.size()) {
            return "";
        }
        try {
            String str = this.crC.get(i).thumbUrl;
            if (TextUtils.isEmpty(str)) {
                str = this.crC.get(i).crN;
            }
            return TextUtils.isEmpty(str) ? this.crC.get(i).crO : str;
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b extends android.support.v4.view.o {
        @Override // android.support.v4.view.o
        public boolean a(View view, Object obj) {
            return view == obj;
        }

        @Override // android.support.v4.view.o
        public int at(Object obj) {
            return -2;
        }

        private b() {
        }

        /* synthetic */ b(f fVar, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.support.v4.view.o
        public int getCount() {
            if (f.this.crC != null) {
                return f.this.crC.size();
            }
            return 0;
        }

        @Override // android.support.v4.view.o
        public void a(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
            f.this.crE[i] = false;
        }

        private boolean fh(String str) {
            return !TextUtils.isEmpty(str) && str.indexOf(".gif") > 0;
        }

        @Override // android.support.v4.view.o
        public Object b(ViewGroup viewGroup, final int i) {
            Bitmap bitmapKc;
            final PhotoView photoView = new PhotoView(f.this.mContext);
            photoView.setOnClickListener(new AnonymousClass1());
            AutoTraceHelper.d(photoView, "");
            if (i >= 0 && f.this.crG != null && i < f.this.crG.length) {
                f.this.crG[i] = photoView;
            } else {
                com.ximalaya.ting.android.framework.g.g.fy("ImageViewer instantiateItem failed! Please check index!");
            }
            if (f.this.cry) {
                photoView.setScaleType(ImageView.ScaleType.FIT_XY);
                f.this.rT.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            }
            String strLg = f.this.lg(i);
            if (fh(strLg)) {
                photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                photoView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                com.ximalaya.ting.android.framework.c.h.bZ(f.this.mContext).a(photoView, strLg, com.ximalaya.ting.android.host.a.d.host_image_default_f3f4f5, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.view.f.b.2
                    @Override // com.ximalaya.ting.android.framework.c.h.a
                    public void e(String str, Bitmap bitmap) {
                        f.this.a(bitmap, photoView);
                        f.this.crE[i] = true;
                        f.this.crF[i] = true;
                        if (f.this.rT.getCurrentItem() == i) {
                            f.this.bzi.setVisibility(8);
                        }
                    }
                });
            } else {
                if (TextUtils.isEmpty(strLg)) {
                    f.this.crE[i] = true;
                    if (f.this.rT.getCurrentItem() == i) {
                        f.this.bzi.setVisibility(8);
                    }
                    photoView.setImageResource(f.this.crD > 0 ? f.this.crD : com.ximalaya.ting.android.host.a.d.host_anchor_default_big);
                } else {
                    String strLh = f.this.lh(i);
                    boolean z = f.this.crF != null && i >= 0 && i < f.this.crF.length - 1 && f.this.crF[i];
                    int i2 = f.this.crD > 0 ? f.this.crD : -1;
                    if (strLh != null && !strLh.equals(strLg) && !z && (bitmapKc = f.this.kc(strLh)) != null) {
                        com.ximalaya.ting.android.framework.c.h.a(bitmapKc, photoView);
                        i2 = -1;
                    }
                    com.ximalaya.ting.android.framework.c.h.bZ(f.this.mContext).a(photoView, strLg, i2, -1, -1, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.view.f.b.3
                        @Override // com.ximalaya.ting.android.framework.c.h.a
                        public void e(String str, Bitmap bitmap) {
                            float fMin;
                            float fMax;
                            com.ximalaya.ting.android.xmutil.d.i(f.TAG, "onCompleteDisplay invoked");
                            f.this.a(bitmap, photoView);
                            f.this.crE[i] = true;
                            f.this.crF[i] = true;
                            if (f.this.rT.getCurrentItem() == i) {
                                f.this.bzi.setVisibility(8);
                            }
                            if (bitmap != null) {
                                float f = f.this.eK.getResources().getDisplayMetrics().widthPixels;
                                float f2 = f.this.eK.getResources().getDisplayMetrics().heightPixels;
                                float width = bitmap.getWidth();
                                float height = bitmap.getHeight();
                                if (r.cy(f.this.mContext)) {
                                    Activity topActivity = BaseApplication.getTopActivity();
                                    fMin = Math.min(r.t(topActivity), r.u(topActivity));
                                    fMax = Math.max(r.t(topActivity), r.u(topActivity));
                                } else {
                                    fMin = f;
                                    fMax = f2;
                                }
                                if (height / width > fMax / fMin) {
                                    float f3 = fMin / (width * (fMax / height));
                                    float f4 = 1.5f * f3;
                                    if (f4 > photoView.getMediumScale()) {
                                        photoView.setMaximumScale(f4);
                                        photoView.setMediumScale(f3);
                                    } else {
                                        photoView.setMediumScale(f3);
                                        photoView.setMaximumScale(f4);
                                    }
                                    photoView.setNeedToFitScreen(true);
                                }
                            }
                        }
                    });
                }
            }
            photoView.setOnLongClickListener(f.this);
            viewGroup.addView(photoView);
            return photoView;
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.f$b$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("ImageViewer.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.ImageViewer$ImageAdapter$1", "android.view.View", "v", "", "void"), 762);
            }

            AnonymousClass1() {
            }

            static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
                f.this.dismiss();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap kc(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strFa = com.ximalaya.ting.android.framework.c.h.bZ(this.mContext).fa(str);
        if (TextUtils.isEmpty(strFa) || !new File(strFa).exists()) {
            return null;
        }
        int iD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 100.0f);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(strFa, options);
        options.inJustDecodeBounds = false;
        int i = options.outHeight;
        int i2 = options.outWidth / iD;
        int i3 = i / iD;
        if (i2 < i3) {
            i3 = i2;
        }
        options.inSampleSize = i3 > 0 ? i3 : 1;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeFile(strFa, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bitmap bitmap, View view) {
        if (bitmap == null || view == null) {
            return;
        }
        if (bHG < 0) {
            try {
                bHG = NG();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (bitmap.getWidth() > bHG || bitmap.getHeight() > bHG) {
            view.setLayerType(1, null);
        }
    }

    private int NG() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr = new int[1];
        egl10.eglGetConfigs(eGLDisplayEglGetDisplay, null, 0, iArr);
        EGLConfig[] eGLConfigArr = new EGLConfig[iArr[0]];
        egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, iArr[0], iArr);
        int[] iArr2 = new int[1];
        int i = 0;
        for (int i2 = 0; i2 < iArr[0]; i2++) {
            egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i2], 12332, iArr2);
            if (i < iArr2[0]) {
                i = iArr2[0];
            }
        }
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
        return i;
    }
}
