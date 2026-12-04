package com.chuanglan.shanyan_sdk.e;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.cmic.sso.sdk.AuthRegisterViewConfig;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.utils.rglistener.CustomInterface;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class w {
    public static void a(Activity activity) {
        View decorView;
        int i;
        if (Build.VERSION.SDK_INT <= 11 || Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 19) {
                decorView = activity.getWindow().getDecorView();
                i = 4102;
            }
            activity.getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        }
        decorView = activity.getWindow().getDecorView();
        i = 8;
        decorView.setSystemUiVisibility(i);
        activity.getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    public static void a(Activity activity, int i, int i2, int i3, int i4, boolean z) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = com.chuanglan.shanyan_sdk.c.c.a(activity.getApplicationContext(), i);
        attributes.height = com.chuanglan.shanyan_sdk.c.c.a(activity.getApplicationContext(), i2);
        attributes.x = i3;
        if (z) {
            attributes.gravity = 80;
        } else {
            attributes.y = i4;
        }
        window.setAttributes(attributes);
    }

    public static void a(Context context, View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = com.chuanglan.shanyan_sdk.c.c.a(context, i);
        int iA2 = com.chuanglan.shanyan_sdk.c.c.a(context, i2);
        layoutParams.width = iA;
        layoutParams.height = iA2;
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f A[PHI: r7
      0x004f: PHI (r7v7 int) = (r7v4 int), (r7v3 int) binds: [B:26:0x0064, B:17:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        if (r8 != (-1)) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r4, android.view.View r5, int r6, int r7, int r8) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            r1 = -2
            r0.width = r1
            r0.height = r1
            android.view.ViewGroup$MarginLayoutParams r0 = new android.view.ViewGroup$MarginLayoutParams
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            r0.<init>(r1)
            float r7 = (float) r7
            int r7 = com.chuanglan.shanyan_sdk.c.c.a(r4, r7)
            float r1 = (float) r6
            int r1 = com.chuanglan.shanyan_sdk.c.c.a(r4, r1)
            float r2 = (float) r8
            int r4 = com.chuanglan.shanyan_sdk.c.c.a(r4, r2)
            r2 = 0
            r3 = -1
            if (r6 != r3) goto L2b
            if (r8 != r3) goto L2b
            r0.setMargins(r2, r7, r2, r2)
            goto L42
        L2b:
            if (r6 != r3) goto L33
            if (r8 == r3) goto L33
            r0.setMargins(r2, r2, r2, r4)
            goto L42
        L33:
            if (r6 == r3) goto L3b
            if (r8 != r3) goto L3b
            r0.setMargins(r1, r7, r2, r2)
            goto L42
        L3b:
            if (r6 == r3) goto L42
            if (r8 == r3) goto L42
            r0.setMargins(r1, r2, r2, r4)
        L42:
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            r4.<init>(r0)
            r7 = 14
            r0 = 10
            if (r6 != r3) goto L56
            if (r8 != r3) goto L56
        L4f:
            r4.addRule(r0)
        L52:
            r4.addRule(r7)
            goto L6c
        L56:
            r1 = 12
            if (r6 != r3) goto L60
            if (r8 == r3) goto L60
        L5c:
            r4.addRule(r1)
            goto L52
        L60:
            r7 = 9
            if (r6 == r3) goto L67
            if (r8 != r3) goto L67
            goto L4f
        L67:
            if (r6 == r3) goto L6c
            if (r8 == r3) goto L6c
            goto L5c
        L6c:
            r5.setLayoutParams(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chuanglan.shanyan_sdk.e.w.a(android.content.Context, android.view.View, int, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c A[PHI: r5
      0x006c: PHI (r5v6 int) = (r5v3 int), (r5v2 int) binds: [B:32:0x0081, B:23:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        if (r9 != (-1)) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r5, android.view.View r6, int r7, int r8, int r9, int r10, int r11) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            r1 = -1
            r0.width = r1
            r2 = -2
            r0.height = r2
            android.view.ViewGroup$MarginLayoutParams r2 = new android.view.ViewGroup$MarginLayoutParams
            r2.<init>(r0)
            float r8 = (float) r8
            int r8 = com.chuanglan.shanyan_sdk.c.c.a(r5, r8)
            float r0 = (float) r7
            int r0 = com.chuanglan.shanyan_sdk.c.c.a(r5, r0)
            float r3 = (float) r9
            int r3 = com.chuanglan.shanyan_sdk.c.c.a(r5, r3)
            r4 = 0
            if (r7 != r1) goto L27
            if (r9 != r1) goto L27
            r2.setMargins(r4, r8, r4, r4)
            goto L3e
        L27:
            if (r7 != r1) goto L2f
            if (r9 == r1) goto L2f
            r2.setMargins(r4, r4, r4, r3)
            goto L3e
        L2f:
            if (r7 == r1) goto L37
            if (r9 != r1) goto L37
            r2.setMargins(r0, r8, r4, r4)
            goto L3e
        L37:
            if (r7 == r1) goto L3e
            if (r9 == r1) goto L3e
            r2.setMargins(r0, r4, r4, r3)
        L3e:
            android.widget.RelativeLayout$LayoutParams r8 = new android.widget.RelativeLayout$LayoutParams
            r8.<init>(r2)
            if (r11 == r1) goto L4c
            float r11 = (float) r11
            int r11 = com.chuanglan.shanyan_sdk.c.c.a(r5, r11)
            r8.height = r11
        L4c:
            if (r10 != r1) goto L5d
            r10 = 1111228416(0x423c0000, float:47.0)
            int r11 = com.chuanglan.shanyan_sdk.c.c.a(r5, r10)
            r8.leftMargin = r11
            int r5 = com.chuanglan.shanyan_sdk.c.c.a(r5, r10)
            r8.rightMargin = r5
            goto L64
        L5d:
            float r10 = (float) r10
            int r5 = com.chuanglan.shanyan_sdk.c.c.a(r5, r10)
            r8.width = r5
        L64:
            r5 = 14
            r10 = 10
            if (r7 != r1) goto L73
            if (r9 != r1) goto L73
        L6c:
            r8.addRule(r10)
        L6f:
            r8.addRule(r5)
            goto L89
        L73:
            r11 = 12
            if (r7 != r1) goto L7d
            if (r9 == r1) goto L7d
        L79:
            r8.addRule(r11)
            goto L6f
        L7d:
            r5 = 9
            if (r7 == r1) goto L84
            if (r9 != r1) goto L84
            goto L6c
        L84:
            if (r7 == r1) goto L89
            if (r9 == r1) goto L89
            goto L79
        L89:
            r6.setLayoutParams(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chuanglan.shanyan_sdk.e.w.a(android.content.Context, android.view.View, int, int, int, int, int):void");
    }

    public static void a(Context context, View view, int i, int i2, int i3, int i4, int i5, ImageView imageView) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        int iA = com.chuanglan.shanyan_sdk.c.c.a(context, i2);
        int iA2 = com.chuanglan.shanyan_sdk.c.c.a(context, i);
        int iA3 = com.chuanglan.shanyan_sdk.c.c.a(context, i3);
        if (i2 == -1 && i3 == -1) {
            marginLayoutParams.setMargins(iA2, 0, 0, 0);
        } else if (i2 == -1 && i3 != -1) {
            marginLayoutParams.setMargins(0, 0, iA3, 0);
        } else if (i2 != -1 && i3 == -1) {
            marginLayoutParams.setMargins(iA2, iA, 0, 0);
        } else if (i2 != -1 && i3 != -1) {
            marginLayoutParams.setMargins(0, iA, iA3, 0);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
        if (i5 != -1) {
            layoutParams3.height = com.chuanglan.shanyan_sdk.c.c.a(context, i5);
        } else {
            layoutParams3.height = -2;
        }
        if (i4 == -1) {
            layoutParams3.width = -2;
        } else {
            layoutParams3.width = com.chuanglan.shanyan_sdk.c.c.a(context, i4);
        }
        imageView.setLayoutParams(layoutParams3);
        if (i2 != -1 || i3 != -1) {
            if (i2 == -1 && i3 != -1) {
                layoutParams2.addRule(11);
            } else if (i2 != -1 && i3 == -1) {
                layoutParams2.addRule(10);
                layoutParams2.addRule(9);
            } else if (i2 != -1 && i3 != -1) {
                layoutParams2.addRule(10);
                layoutParams2.addRule(11);
            }
            view.setLayoutParams(layoutParams2);
        }
        layoutParams2.addRule(9);
        layoutParams2.addRule(15);
        view.setLayoutParams(layoutParams2);
    }

    public static void a(Context context, RelativeLayout relativeLayout, int i, int i2, int i3, int i4) {
        relativeLayout.setPadding(com.chuanglan.shanyan_sdk.c.c.a(context, i), com.chuanglan.shanyan_sdk.c.c.a(context, i2), com.chuanglan.shanyan_sdk.c.c.a(context, i3), com.chuanglan.shanyan_sdk.c.c.a(context, i4));
    }

    public static void a(Context context, String str, View view, int i) {
        AuthnHelper.getInstance(context).addAuthRegistViewConfig(str, new AuthRegisterViewConfig.Builder().setView(view).setRootViewId(i).setCustomInterface(new CustomInterface() { // from class: com.chuanglan.shanyan_sdk.e.w.1
            @Override // com.cmic.sso.sdk.utils.rglistener.CustomInterface
            public void onClick(Context context2) {
            }
        }).build());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(final com.chuanglan.shanyan_sdk.view.a aVar, Context context, String str) {
        String str2;
        StringBuilder sb;
        Bitmap frameAtTime = null;
        try {
            try {
                Uri uri = Uri.parse(str);
                aVar.setVideoURI(uri);
                aVar.setVisibility(0);
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        if (str.startsWith("http://") || str.startsWith("https://")) {
                            mediaMetadataRetriever.setDataSource(str, new HashMap());
                        } else {
                            mediaMetadataRetriever.setDataSource(context, uri);
                        }
                        frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    }
                    aVar.setBackground(new BitmapDrawable(context.getResources(), frameAtTime));
                    aVar.start();
                    aVar.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.chuanglan.shanyan_sdk.e.w.2
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public void onCompletion(MediaPlayer mediaPlayer) {
                            aVar.start();
                            mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.chuanglan.shanyan_sdk.e.w.2.1
                                @Override // android.media.MediaPlayer.OnInfoListener
                                public boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                                    return false;
                                }
                            });
                        }
                    });
                    aVar.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.chuanglan.shanyan_sdk.e.w.3
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public void onPrepared(MediaPlayer mediaPlayer) {
                            mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.chuanglan.shanyan_sdk.e.w.3.1
                                @Override // android.media.MediaPlayer.OnInfoListener
                                public boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                                    if (i != 3) {
                                        return true;
                                    }
                                    aVar.setBackgroundColor(0);
                                    return true;
                                }
                            });
                        }
                    });
                    aVar.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.chuanglan.shanyan_sdk.e.w.4
                        @Override // android.media.MediaPlayer.OnErrorListener
                        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                            return true;
                        }
                    });
                    if (frameAtTime != null) {
                        try {
                            frameAtTime.isRecycled();
                        } catch (Exception e4) {
                            e = e4;
                            str2 = "TraceLogger";
                            sb = new StringBuilder();
                            sb.append("startBgVideo()22e=");
                            sb.append(e.toString());
                            com.chuanglan.shanyan_sdk.c.j.b(str2, sb.toString());
                            e.printStackTrace();
                        }
                    }
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e6.printStackTrace();
                if (0 != 0) {
                    try {
                        frameAtTime.isRecycled();
                    } catch (Exception e7) {
                        e = e7;
                        str2 = "TraceLogger";
                        sb = new StringBuilder();
                        sb.append("startBgVideo()22e=");
                        sb.append(e.toString());
                        com.chuanglan.shanyan_sdk.c.j.b(str2, sb.toString());
                        e.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    frameAtTime.isRecycled();
                } catch (Exception e8) {
                    com.chuanglan.shanyan_sdk.c.j.b("TraceLogger", "startBgVideo()22e=" + e8.toString());
                    e8.printStackTrace();
                }
            }
            throw th2;
        }
    }

    public static void b(Activity activity) {
        View decorView;
        int i;
        if (Build.VERSION.SDK_INT <= 11 || Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 19) {
                decorView = activity.getWindow().getDecorView();
                i = 4102;
            }
            activity.getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        }
        decorView = activity.getWindow().getDecorView();
        i = 8;
        decorView.setSystemUiVisibility(i);
        activity.getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005d A[PHI: r5
      0x005d: PHI (r5v5 int) = (r5v2 int), (r5v1 int) binds: [B:31:0x0072, B:22:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (r9 != (-1)) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.content.Context r5, android.view.View r6, int r7, int r8, int r9, int r10, int r11) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            r1 = -2
            r0.width = r1
            r0.height = r1
            android.view.ViewGroup$MarginLayoutParams r1 = new android.view.ViewGroup$MarginLayoutParams
            r1.<init>(r0)
            float r8 = (float) r8
            int r8 = com.chuanglan.shanyan_sdk.c.c.a(r5, r8)
            float r0 = (float) r7
            int r0 = com.chuanglan.shanyan_sdk.c.c.a(r5, r0)
            float r2 = (float) r9
            int r2 = com.chuanglan.shanyan_sdk.c.c.a(r5, r2)
            r3 = 0
            r4 = -1
            if (r7 != r4) goto L27
            if (r9 != r4) goto L27
            r1.setMargins(r3, r8, r3, r3)
            goto L3e
        L27:
            if (r7 != r4) goto L2f
            if (r9 == r4) goto L2f
            r1.setMargins(r3, r3, r3, r2)
            goto L3e
        L2f:
            if (r7 == r4) goto L37
            if (r9 != r4) goto L37
            r1.setMargins(r0, r8, r3, r3)
            goto L3e
        L37:
            if (r7 == r4) goto L3e
            if (r9 == r4) goto L3e
            r1.setMargins(r0, r3, r3, r2)
        L3e:
            android.widget.RelativeLayout$LayoutParams r8 = new android.widget.RelativeLayout$LayoutParams
            r8.<init>(r1)
            if (r11 == r4) goto L4c
            float r11 = (float) r11
            int r11 = com.chuanglan.shanyan_sdk.c.c.a(r5, r11)
            r8.height = r11
        L4c:
            if (r10 == r4) goto L55
            float r10 = (float) r10
            int r5 = com.chuanglan.shanyan_sdk.c.c.a(r5, r10)
            r8.width = r5
        L55:
            r5 = 14
            r10 = 10
            if (r7 != r4) goto L64
            if (r9 != r4) goto L64
        L5d:
            r8.addRule(r10)
        L60:
            r8.addRule(r5)
            goto L7a
        L64:
            r11 = 12
            if (r7 != r4) goto L6e
            if (r9 == r4) goto L6e
        L6a:
            r8.addRule(r11)
            goto L60
        L6e:
            r5 = 9
            if (r7 == r4) goto L75
            if (r9 != r4) goto L75
            goto L5d
        L75:
            if (r7 == r4) goto L7a
            if (r9 == r4) goto L7a
            goto L6a
        L7a:
            r6.setLayoutParams(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chuanglan.shanyan_sdk.e.w.b(android.content.Context, android.view.View, int, int, int, int, int):void");
    }
}
