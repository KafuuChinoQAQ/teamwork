package com.ximalaya.ting.lite.main.play.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.widget.BaseAdapter;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.lite.main.model.album.AlbumMInWoTing;
import java.util.Map;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsWoTingAdapter extends BaseAdapter {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static String dwS;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("AbsWoTingAdapter.java", AbsWoTingAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_1);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3);
    }

    public static boolean u(AlbumM albumM) {
        return albumM.getSerialState() == 2 || albumM.isCompleted() || (albumM.getAttentionModel() != null && albumM.getAttentionModel().getSerialState() == 2);
    }

    public static Spanned a(Context context, AlbumM albumM, Map<String, Integer> map) {
        StringBuilder sb;
        Bitmap bitmapFg;
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        if ((!(map != null && map.containsKey("Album_Activity") && map.get("Album_Activity").intValue() == -1) && (albumM instanceof AlbumMInWoTing)) && ((AlbumMInWoTing) albumM).isShowDiscount() && !TextUtils.isEmpty(dwS) && h.bZ(context).fg(dwS) != null) {
            sb2.append("XMLY_TITLE_LABEL_ACTIVITY_ICON");
            sb2.append(" ");
        }
        if (!(!(map != null && map.containsKey("Album_complete") && map.get("Album_complete").intValue() == -1) && u(albumM))) {
            sb = null;
        } else if (map != null && map.containsKey("Album_complete") && map.get("Album_complete").intValue() == 1) {
            sb = new StringBuilder();
            sb.append("完｜");
            sb.append(" ");
        } else {
            sb2.append("XMLY_TITLE_LABEL_COMPLETE_ICON");
            sb2.append(" ");
            sb = null;
        }
        if (((map != null && map.containsKey("Album_Broadcast") && map.get("Album_Broadcast").intValue() == -1) || albumM.getHistoryModel() == null || !albumM.getHistoryModel().isRadio) ? false : true) {
            sb2.append("XMLY_TITLE_LABEL_BROADCAST_ICON");
            sb2.append(" ");
        }
        if ((map == null || !map.containsKey("Album_Draft") || map.get("Album_Draft").intValue() != -1) && albumM.getIsDraft()) {
            z = true;
        }
        if (z) {
            sb2.append("XMLY_TITLE_LABEL_DRAFT_ICON");
            sb2.append(" ");
        }
        if (sb != null) {
            sb2.append((CharSequence) sb);
        }
        sb2.append(albumM.getAlbumTitle());
        String string = sb2.toString();
        SpannableString spannableString = new SpannableString(string);
        if (string.contains("XMLY_TITLE_LABEL_ACTIVITY_ICON") && (bitmapFg = h.bZ(context).fg(dwS)) != null) {
            int iIndexOf = string.indexOf("XMLY_TITLE_LABEL_ACTIVITY_ICON");
            spannableString.setSpan(new a(context, bitmapFg, -1), iIndexOf, iIndexOf + 30, 18);
        }
        if (string.contains("XMLY_TITLE_LABEL_COMPLETE_ICON")) {
            int iIndexOf2 = string.indexOf("XMLY_TITLE_LABEL_COMPLETE_ICON");
            spannableString.setSpan(new ImageSpan(context, com.ximalaya.ting.android.a.a.e.main_tag_complete_new), iIndexOf2, iIndexOf2 + 30, 18);
        } else if (string.contains("完｜")) {
            int iIndexOf3 = string.indexOf("完｜");
            int i = iIndexOf3 + 2;
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#F59C20"));
            spannableString.setSpan(new AbsoluteSizeSpan(14, true), iIndexOf3, i, 18);
            spannableString.setSpan(new StyleSpan(1), iIndexOf3, i, 18);
            spannableString.setSpan(foregroundColorSpan, iIndexOf3, i, 18);
        }
        if (string.contains("XMLY_TITLE_LABEL_BROADCAST_ICON")) {
            int iIndexOf4 = string.indexOf("XMLY_TITLE_LABEL_BROADCAST_ICON");
            spannableString.setSpan(new ImageSpan(context, com.ximalaya.ting.android.a.a.e.host_icon_history_radio), iIndexOf4, iIndexOf4 + 31, 18);
        }
        if (string.contains("XMLY_TITLE_LABEL_DRAFT_ICON")) {
            int iIndexOf5 = string.indexOf("XMLY_TITLE_LABEL_DRAFT_ICON");
            spannableString.setSpan(new ImageSpan(context, com.ximalaya.ting.android.a.a.e.main_tag_draft), iIndexOf5, iIndexOf5 + 27, 18);
        }
        return spannableString;
    }

    public static class a extends ImageSpan {
        public a(Context context, Bitmap bitmap, int i) {
            super(context, bitmap, i);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
            int i6;
            Drawable drawable = getDrawable();
            canvas.save();
            if (this.mVerticalAlignment == 1) {
                i6 = 0 - paint.getFontMetricsInt().descent;
            } else if (this.mVerticalAlignment == 0) {
                i6 = i5 - drawable.getBounds().bottom;
            } else {
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
            }
            canvas.translate(f, i6);
            drawable.draw(canvas);
            canvas.restore();
        }
    }
}
