package com.chuanglan.shanyan_sdk.e;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chuanglan.shanyan_sdk.view.CTCCPrivacyProtocolActivity;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private static SpannableStringBuilder aJw;
    private static String n;
    private static String o;
    private static String p;
    private static String r;

    private static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f A[PHI: r5
      0x006f: PHI (r5v9 int) = (r5v7 int), (r5v6 int) binds: [B:36:0x00ab, B:25:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x008f A[PHI: r5
      0x008f: PHI (r5v8 int) = (r5v7 int), (r5v6 int) binds: [B:41:0x00b5, B:31:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    private static void a(Context context, View view, float f, float f2, float f3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        int iA = a(context, f);
        int iA2 = a(context, f2);
        int iA3 = a(context, f3);
        double d = f3;
        if (d == -1.0d && f == -1.0d) {
            marginLayoutParams.setMargins(0, 0, 0, iA2);
        } else if (d != -1.0d && f == -1.0d) {
            marginLayoutParams.setMargins(iA3, 0, 0, iA2);
        } else if (d == -1.0d && f != -1.0d) {
            marginLayoutParams.setMargins(0, iA, 0, 0);
        } else if (d != -1.0d && f != -1.0d) {
            marginLayoutParams.setMargins(iA3, iA, 0, 0);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(marginLayoutParams);
        int i = 12;
        if (d == -1.0d && f == -1.0d) {
            layoutParams2.leftMargin = com.chuanglan.shanyan_sdk.c.c.a(context, 40.0f);
            layoutParams2.rightMargin = com.chuanglan.shanyan_sdk.c.c.a(context, 60.0f);
            layoutParams2.addRule(i);
            layoutParams2.addRule(14);
        } else if (d == -1.0d || f != -1.0d) {
            i = 10;
            if (d == -1.0d && f != -1.0d) {
                layoutParams2.leftMargin = com.chuanglan.shanyan_sdk.c.c.a(context, 40.0f);
                layoutParams2.rightMargin = com.chuanglan.shanyan_sdk.c.c.a(context, 60.0f);
                layoutParams2.addRule(i);
                layoutParams2.addRule(14);
            } else if (d != -1.0d && f != -1.0d) {
                layoutParams2.leftMargin = com.chuanglan.shanyan_sdk.c.c.a(context, f3);
                layoutParams2.rightMargin = com.chuanglan.shanyan_sdk.c.c.a(context, f3);
                layoutParams2.addRule(i);
                layoutParams2.addRule(9);
            }
        } else {
            layoutParams2.leftMargin = com.chuanglan.shanyan_sdk.c.c.a(context, f3);
            layoutParams2.rightMargin = com.chuanglan.shanyan_sdk.c.c.a(context, f3);
            layoutParams2.addRule(i);
            layoutParams2.addRule(9);
        }
        view.setLayoutParams(layoutParams2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(final Context context, TextView textView, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final int i, int i2, View view, int i3, int i4, int i5, final String str9) {
        String strWj;
        String strWk;
        String strWl;
        String strWi;
        String strWm;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        try {
            try {
                a aVarWR = v.aB(context).wR();
                String strE = com.chuanglan.shanyan_sdk.c.g.e(context);
                if (com.chuanglan.shanyan_sdk.c.f.a(aVarWR.wi()) && com.chuanglan.shanyan_sdk.c.f.a(aVarWR.wj()) && com.chuanglan.shanyan_sdk.c.f.a(aVarWR.wk()) && com.chuanglan.shanyan_sdk.c.f.a(aVarWR.wl()) && com.chuanglan.shanyan_sdk.c.f.a(aVarWR.wm())) {
                    strWj = "和";
                    strWk = "、";
                    strWl = "、";
                    strWi = "同意";
                    strWm = "并授权" + strE + "获取本机号码";
                } else {
                    strWj = aVarWR.wj();
                    strWk = aVarWR.wk();
                    strWl = aVarWR.wl();
                    strWi = aVarWR.wi();
                    strWm = aVarWR.wm();
                }
                if (aVarWR.wv()) {
                    if (com.chuanglan.shanyan_sdk.c.f.b(aVarWR.getClauseName())) {
                        str10 = strWj + aVarWR.getClauseName();
                    } else {
                        str10 = "";
                    }
                    o = str10;
                    if (com.chuanglan.shanyan_sdk.c.f.b(aVarWR.getClauseNameTwo())) {
                        str11 = strWk + aVarWR.getClauseNameTwo();
                    } else {
                        str11 = "";
                    }
                    p = str11;
                    if (com.chuanglan.shanyan_sdk.c.f.b(aVarWR.wB())) {
                        str12 = strWl + aVarWR.wB();
                    } else {
                        str12 = "";
                    }
                    r = str12;
                    str13 = strWi + str + o + p + r + strWm;
                } else {
                    if (com.chuanglan.shanyan_sdk.c.f.b(aVarWR.getClauseName())) {
                        str14 = strWj + "《" + aVarWR.getClauseName() + "》";
                    } else {
                        str14 = "";
                    }
                    o = str14;
                    if (com.chuanglan.shanyan_sdk.c.f.b(aVarWR.getClauseNameTwo())) {
                        str15 = strWk + "《" + aVarWR.getClauseNameTwo() + "》";
                    } else {
                        str15 = "";
                    }
                    p = str15;
                    if (com.chuanglan.shanyan_sdk.c.f.b(aVarWR.wB())) {
                        str16 = strWl + "《" + aVarWR.wB() + "》";
                    } else {
                        str16 = "";
                    }
                    r = str16;
                    str13 = strWi + "《" + str + "》" + o + p + r + strWm;
                }
                n = str13;
                aJw = new SpannableStringBuilder();
                aJw.append((CharSequence) n);
                ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.chuanglan.shanyan_sdk.e.l.1
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view2) {
                        if (com.chuanglan.shanyan_sdk.b.aHO != null) {
                            com.chuanglan.shanyan_sdk.b.aHO.c(0, "" + str, str9);
                        }
                        Intent intent = new Intent(context, (Class<?>) CTCCPrivacyProtocolActivity.class);
                        intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str5);
                        intent.putExtra(Message.TITLE, str);
                        intent.setFlags(268435456);
                        context.startActivity(intent);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(false);
                        textPaint.setColor(i);
                        textPaint.clearShadowLayer();
                    }
                };
                ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: com.chuanglan.shanyan_sdk.e.l.2
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view2) {
                        if (com.chuanglan.shanyan_sdk.b.aHO != null) {
                            com.chuanglan.shanyan_sdk.b.aHO.c(1, "" + str2, str9);
                        }
                        Intent intent = new Intent(context, (Class<?>) CTCCPrivacyProtocolActivity.class);
                        intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str6);
                        intent.putExtra(Message.TITLE, str2);
                        intent.setFlags(268435456);
                        context.startActivity(intent);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(false);
                        textPaint.setColor(i);
                        textPaint.clearShadowLayer();
                    }
                };
                ClickableSpan clickableSpan3 = new ClickableSpan() { // from class: com.chuanglan.shanyan_sdk.e.l.3
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view2) {
                        if (com.chuanglan.shanyan_sdk.b.aHO != null) {
                            com.chuanglan.shanyan_sdk.b.aHO.c(2, "" + str3, str9);
                        }
                        Intent intent = new Intent(context, (Class<?>) CTCCPrivacyProtocolActivity.class);
                        intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str7);
                        intent.putExtra(Message.TITLE, str3);
                        intent.setFlags(268435456);
                        context.startActivity(intent);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(false);
                        textPaint.setColor(i);
                        textPaint.clearShadowLayer();
                    }
                };
                ClickableSpan clickableSpan4 = new ClickableSpan() { // from class: com.chuanglan.shanyan_sdk.e.l.4
                    @Override // android.text.style.ClickableSpan
                    public void onClick(View view2) {
                        if (com.chuanglan.shanyan_sdk.b.aHO != null) {
                            com.chuanglan.shanyan_sdk.b.aHO.c(3, "" + str4, str9);
                        }
                        Intent intent = new Intent(context, (Class<?>) CTCCPrivacyProtocolActivity.class);
                        intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str8);
                        intent.putExtra(Message.TITLE, str4);
                        intent.setFlags(268435456);
                        context.startActivity(intent);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint textPaint) {
                        textPaint.setUnderlineText(false);
                        textPaint.setColor(i);
                        textPaint.clearShadowLayer();
                    }
                };
                if (aVarWR.wv()) {
                    int iIndexOf = n.indexOf(str);
                    aJw.setSpan(clickableSpan, iIndexOf, str.length() + iIndexOf, 33);
                    if (o != null && o.length() > 0) {
                        int iIndexOf2 = n.indexOf(str2);
                        aJw.setSpan(clickableSpan2, iIndexOf2, str2.length() + iIndexOf2, 33);
                    }
                    if (p != null && p.length() > 0) {
                        int iIndexOf3 = n.indexOf(str3);
                        aJw.setSpan(clickableSpan3, iIndexOf3, str3.length() + iIndexOf3, 33);
                    }
                    if (r != null && r.length() > 0) {
                        int iIndexOf4 = n.indexOf(str4);
                        aJw.setSpan(clickableSpan4, iIndexOf4, str4.length() + iIndexOf4, 33);
                    }
                } else {
                    int iIndexOf5 = n.indexOf(str) - 1;
                    aJw.setSpan(clickableSpan, iIndexOf5, str.length() + iIndexOf5 + 2, 33);
                    if (o != null && o.length() > 0) {
                        int iIndexOf6 = n.indexOf(str2) - 1;
                        aJw.setSpan(clickableSpan2, iIndexOf6, str2.length() + iIndexOf6 + 2, 33);
                    }
                    if (p != null && p.length() > 0) {
                        int iIndexOf7 = n.indexOf(str3) - 1;
                        aJw.setSpan(clickableSpan3, iIndexOf7, str3.length() + iIndexOf7 + 2, 33);
                    }
                    if (r != null && r.length() > 0) {
                        int iIndexOf8 = n.indexOf(str4) - 1;
                        aJw.setSpan(clickableSpan4, iIndexOf8, str4.length() + iIndexOf8 + 2, 33);
                    }
                }
                a(context, view, i3, i4, i5);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setTextColor(i2);
                textView.setHighlightColor(0);
                if (aVarWR.wh()) {
                    textView.setGravity(3);
                } else {
                    textView.setGravity(17);
                }
                textView.setText(aJw);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            aJw.clear();
            aJw.clearSpans();
        }
    }
}
