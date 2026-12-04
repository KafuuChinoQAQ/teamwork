package com.ximalaya.ting.lite.main.album.adapter;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.model.album.f;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RelatedEventAdapter extends HolderAdapter<f> {
    /* JADX INFO: Access modifiers changed from: private */
    public void by(long j) {
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view, f fVar, int i, HolderAdapter.a aVar) {
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public int IC() {
        return com.ximalaya.ting.android.a.a.h.main_item_recommend_user_event;
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public HolderAdapter.a buildHolder(View view) {
        return new a(view);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.HolderAdapter
    public void a(HolderAdapter.a aVar, f fVar, int i) {
        boolean z;
        int i2;
        int length;
        a aVar2 = (a) aVar;
        int i3 = 0;
        if (i == 0) {
            aVar2.dhs.setVisibility(0);
        } else {
            aVar2.dhs.setVisibility(4);
        }
        List<com.ximalaya.ting.android.host.model.d.a> friendInfos = fVar.getFriendInfos();
        StringBuilder sb = new StringBuilder();
        if (friendInfos == null || friendInfos.isEmpty()) {
            z = false;
            i2 = 0;
        } else {
            z = friendInfos.size() > 3;
            int size = z ? 3 : friendInfos.size();
            int i4 = 0;
            int length2 = 0;
            i2 = 0;
            while (true) {
                length = 10;
                if (i4 >= size) {
                    break;
                }
                length2 = length2 + friendInfos.get(i4).getNickName().length() + 1;
                i2++;
                if (length2 > 10) {
                    break;
                } else {
                    i4++;
                }
            }
            for (int i5 = 0; i5 < i2; i5++) {
                com.ximalaya.ting.android.host.model.d.a aVar3 = friendInfos.get(i5);
                String nickName = aVar3.getNickName();
                if (nickName.length() > length) {
                    String str = nickName.substring(0, length) + "...";
                    aVar3.setNickName(str);
                    sb.append(str);
                    break;
                }
                sb.append(nickName);
                if (i5 != i2 - 1) {
                    sb.append("、");
                    length--;
                }
                length -= nickName.length();
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(z ? " 等" : " ");
        sb2.append("收听了本专辑");
        SpannableString spannableString = new SpannableString(sb2.toString());
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#AF865A")), 0, string.length(), 17);
        spannableString.setSpan(new RelativeSizeSpan(1.2f), 0, string.length(), 17);
        if (friendInfos != null && !friendInfos.isEmpty()) {
            int i6 = 0;
            while (i3 < i2) {
                com.ximalaya.ting.android.host.model.d.a aVar4 = friendInfos.get(i3);
                int length3 = aVar4.getNickName().length() + i6;
                spannableString.setSpan(new AnonymousClass1(aVar4), i6, length3, 18);
                i3++;
                i6 = length3 + 1;
            }
        }
        aVar2.dht.setMovementMethod(LinkMovementMethod.getInstance());
        aVar2.dht.setText(spannableString);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.adapter.RelatedEventAdapter$1, reason: invalid class name */
    class AnonymousClass1 extends ClickableSpan {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.android.host.model.d.a dhq;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RelatedEventAdapter.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.album.adapter.RelatedEventAdapter$1", "android.view.View", "widget", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_9);
        }

        AnonymousClass1(com.ximalaya.ting.android.host.model.d.a aVar) {
            this.dhq = aVar;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            RelatedEventAdapter.this.by(anonymousClass1.dhq.getUid());
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(-5274022);
            textPaint.setUnderlineText(false);
        }
    }

    protected static class a extends HolderAdapter.a {
        final View dhs;
        final TextView dht;

        a(View view) {
            this.dhs = view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_logo);
            this.dht = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_description);
        }
    }
}
