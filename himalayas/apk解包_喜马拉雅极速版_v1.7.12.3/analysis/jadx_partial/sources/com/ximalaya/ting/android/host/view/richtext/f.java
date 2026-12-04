package com.ximalaya.ting.android.host.view.richtext;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes2.dex */
public class f implements Drawable.Callback {
    private static final Pattern cDa = Pattern.compile("\"(.*?)\"");
    private static Pattern cDb = Pattern.compile("\\<img(.*?)\\>");
    private static Pattern cDc = Pattern.compile("data-large-width=\"(.*?)\"");
    private static Pattern cDd = Pattern.compile("data-large-height=\"(.*?)\"");
    private static Pattern cDe = Pattern.compile("data-large=\"(.*?)\"");
    private static Pattern cDf = Pattern.compile("data-preview=\"(.*?)\"");
    private static Pattern cDg = Pattern.compile("data-preview-width=\"(.*?)\"");
    private static Pattern cDh = Pattern.compile("data-preview-height=\"(.*?)\"");
    private static Pattern cDi = Pattern.compile("data-origin=\"(.*?)\"");
    private static Pattern cDj = Pattern.compile("src=\"(.*?)\"");
    private static Pattern cDk = Pattern.compile("<img src=\"reflect_player_btn_fullsize\"/>&nbsp;");
    private Map<String, BlockingDeque<a>> awY;
    private boolean cCX;
    private int cCY;
    private int cCZ;
    private final Html.ImageGetter cDA;
    private int cDl;
    private d cDm;
    private HashMap<String, c> cDn;
    private b cDo;
    private boolean cDp;
    private boolean cDq;
    private String cDr;
    private Drawable cDs;
    private Drawable cDt;
    private Set<String> cDu;
    List<String> cDv;
    int cDw;
    ContentHandler cDx;
    boolean cDy;
    a cDz;
    private Context context;
    boolean flag;
    private e onURLClickListener;
    private TextView textView;

    private void recycle() {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    private f(Context context, boolean z, String str) {
        this.cCY = TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR;
        this.cCZ = 4;
        this.cDl = -1;
        this.cCX = false;
        this.cDq = true;
        this.cDu = new HashSet();
        this.cDw = 0;
        this.flag = false;
        this.cDy = false;
        this.awY = new HashMap();
        this.cDA = new AnonymousClass6();
        this.context = context;
        this.cDp = z;
        this.cDr = str;
        this.cDt = context.getResources().getDrawable(com.ximalaya.ting.android.host.a.d.host_default_focus_img);
        this.cDs = context.getResources().getDrawable(o(context, "reflect_player_btn_fullsize", "drawable"));
        this.cCY = com.ximalaya.ting.android.framework.g.b.d(context, this.cCY);
        this.cCZ = com.ximalaya.ting.android.framework.g.b.d(context, this.cCZ);
    }

    public int o(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, context.getPackageName());
    }

    public f(Context context) {
        this(context, false, null);
    }

    public void g(TextView textView) {
        this.textView = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.post(new Runnable() { // from class: com.ximalaya.ting.android.host.view.richtext.f.1
            @Override // java.lang.Runnable
            public void run() {
                if (f.this.cDp) {
                    f.this.aiI();
                    return;
                }
                f fVar = f.this;
                fVar.cDr = fVar.kj(fVar.cDr);
                f fVar2 = f.this;
                fVar2.setText(fVar2.kk(fVar2.cDr));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(CharSequence charSequence) {
        try {
            this.textView.setText(charSequence);
        } catch (Exception e) {
            e.printStackTrace();
        }
        b bVar = this.cDo;
        if (bVar != null) {
            bVar.f(this.textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.ximalaya.ting.android.host.view.richtext.f$2] */
    public void aiI() {
        new AsyncTask<String, Void, Spanned>() { // from class: com.ximalaya.ting.android.host.view.richtext.f.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public Spanned doInBackground(String... strArr) {
                strArr[0] = f.this.kj(strArr[0]);
                return f.this.kk(strArr[0]);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Spanned spanned) {
                super.onPostExecute(spanned);
                f.this.setText(spanned);
            }
        }.execute(this.cDr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String kj(String str) {
        if (this.cCX) {
            Matcher matcher = cDb.matcher(str);
            StringBuffer stringBuffer = new StringBuffer();
            while (matcher.find()) {
                try {
                    matcher.appendReplacement(stringBuffer, matcher.group().trim() + "<img src=\"reflect_player_btn_fullsize\"/>&nbsp;");
                } catch (ArrayIndexOutOfBoundsException e) {
                    e.printStackTrace();
                }
            }
            str = matcher.appendTail(stringBuffer).toString();
            this.cDr = str;
        }
        return str;
    }

    static class a {
        private int cDM;
        private int cqg;
        private String tag;

        public a(int i, int i2, String str) {
            this.cDM = -1;
            this.cqg = i;
            this.cDM = i2;
            this.tag = str;
        }

        public int aiK() {
            return this.cqg;
        }

        public int aiL() {
            return this.cDM;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Spanned kk(String str) {
        SpannableStringBuilder spannableStringBuilder;
        String str2;
        int i;
        String str3 = str;
        recycle();
        String str4 = null;
        if (str3 == null) {
            return null;
        }
        int iLastIndexOf = str3.lastIndexOf("</p>");
        if (iLastIndexOf > 0) {
            str3 = str3.substring(0, iLastIndexOf) + str3.substring(iLastIndexOf + 4, str.length());
        }
        String strReplaceAll = str3.replaceAll("<p>", "").replaceAll("</p>", "<br />");
        kl(strReplaceAll);
        Spanned spannedFromHtml = Html.fromHtml(strReplaceAll, this.cDA, new Html.TagHandler() { // from class: com.ximalaya.ting.android.host.view.richtext.f.3
            @Override // android.text.Html.TagHandler
            public void handleTag(boolean z, String str5, Editable editable, XMLReader xMLReader) {
                com.ximalaya.ting.android.xmutil.d.log("RichText 111 =:  " + str5 + "   " + z);
                try {
                    if (editable instanceof SpannableStringBuilder) {
                        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) editable;
                        if (!f.this.cDy || !z) {
                            BlockingDeque blockingDeque = (BlockingDeque) f.this.awY.get(str5);
                            if (blockingDeque != null && ((a) blockingDeque.poll()) != null) {
                                int length = spannableStringBuilder2.length();
                                Object objA = f.this.a(spannableStringBuilder2, a.class);
                                int spanStart = spannableStringBuilder2.getSpanStart(objA);
                                spannableStringBuilder2.removeSpan(objA);
                                if (spanStart != length && objA != null) {
                                    a aVar = (a) objA;
                                    int iAiL = aVar.aiL();
                                    if (iAiL != -1) {
                                        spannableStringBuilder2.setSpan(new ForegroundColorSpan(iAiL | WebView.NIGHT_MODE_COLOR), spanStart, length, 33);
                                    }
                                    int iAiK = aVar.aiK();
                                    if (iAiK > 0) {
                                        spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(iAiK, true), spanStart, length, 33);
                                    }
                                }
                            }
                        } else {
                            int length2 = spannableStringBuilder2.length();
                            spannableStringBuilder2.setSpan(f.this.cDz, length2, length2, 17);
                            f.this.cDy = false;
                            f.this.cDz = null;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (f.this.flag) {
                    return;
                }
                f fVar = f.this;
                fVar.flag = true;
                fVar.cDx = xMLReader.getContentHandler();
                xMLReader.setContentHandler((ContentHandler) Proxy.newProxyInstance(ContentHandler.class.getClassLoader(), new Class[]{ContentHandler.class}, new InvocationHandler() { // from class: com.ximalaya.ting.android.host.view.richtext.f.3.1
                    @Override // java.lang.reflect.InvocationHandler
                    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                        String value;
                        try {
                            if ("startElement".equals(method.getName()) && objArr != null && objArr.length >= 4 && objArr[3] != null) {
                                String str6 = objArr[2] != null ? (String) objArr[2] : null;
                                if (str6 != null && (value = ((Attributes) objArr[3]).getValue("", "style")) != null) {
                                    if (value.contains("font-size:") && value.contains("color:")) {
                                        String[] strArrSplit = value.split(";");
                                        if (strArrSplit.length > 1) {
                                            boolean zEndsWith = strArrSplit[0].endsWith("px");
                                            a(str6, new a(kp(zEndsWith ? strArrSplit[0] : strArrSplit[1]), ko(!zEndsWith ? strArrSplit[0] : strArrSplit[1]), str6));
                                        }
                                    } else if (value.startsWith("font-size:")) {
                                        a(str6, new a(kp(value), -1, str6));
                                    } else if (value.startsWith("color:")) {
                                        a(str6, new a(0, ko(value), str6));
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        return method.invoke(f.this.cDx, objArr);
                    }

                    private int ko(String str6) {
                        String[] strArrSplit = str6.split("color:");
                        if (strArrSplit.length <= 1) {
                            return -1;
                        }
                        try {
                            return Color.parseColor(strArrSplit[1]);
                        } catch (NumberFormatException e2) {
                            e2.printStackTrace();
                            return -1;
                        }
                    }

                    private int kp(String str6) {
                        String[] strArrSplit = str6.split("font-size:");
                        if (strArrSplit.length <= 1 || !strArrSplit[1].endsWith("px")) {
                            return 0;
                        }
                        try {
                            return Integer.parseInt(strArrSplit[1].replace("px", ""));
                        } catch (NumberFormatException e2) {
                            e2.printStackTrace();
                            return 0;
                        }
                    }

                    private void a(String str6, a aVar2) {
                        BlockingDeque linkedBlockingDeque = (BlockingDeque) f.this.awY.get(str6);
                        if (linkedBlockingDeque == null) {
                            linkedBlockingDeque = new LinkedBlockingDeque();
                            f.this.awY.put(str6, linkedBlockingDeque);
                        }
                        linkedBlockingDeque.push(aVar2);
                        f.this.cDy = true;
                        f.this.cDz = aVar2;
                    }
                }));
            }
        });
        if (spannedFromHtml instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) spannedFromHtml;
        } else {
            spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        }
        ImageSpan[] imageSpanArr = (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.cDw = 0;
        int length = imageSpanArr.length;
        int i2 = 0;
        while (i2 < length) {
            ImageSpan imageSpan = imageSpanArr[i2];
            String source = imageSpan.getSource();
            if ("reflect_player_btn_fullsize".equals(source)) {
                arrayList.add(source);
                str2 = str4;
            } else {
                if (this.cDq) {
                    arrayList2.add(source);
                    str2 = source;
                }
                i2++;
                imageSpanArr = imageSpanArr;
                length = length;
                arrayList = arrayList;
                arrayList2 = arrayList2;
            }
            int spanStart = spannableStringBuilder.getSpanStart(imageSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(imageSpan);
            int size = arrayList.size() - 1;
            if (this.cDu.contains(str2)) {
                this.cDw++;
            }
            int size2 = arrayList2.size() - 1;
            String str5 = str2;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(source, size, str2, size2 - this.cDw, size2);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringBuilder.getSpans(spanStart, spanEnd, ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length != 0) {
                for (ClickableSpan clickableSpan : clickableSpanArr) {
                    spannableStringBuilder.removeSpan(clickableSpan);
                }
            }
            spannableStringBuilder.setSpan(anonymousClass4, spanStart, spanEnd, 33);
            if ("reflect_player_btn_fullsize".equals(source) && (i = spanEnd + 1) < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new AnonymousClass5(), spanEnd, i, 33);
            }
            str4 = str5;
            i2++;
            imageSpanArr = imageSpanArr;
            length = length;
            arrayList = arrayList;
            arrayList2 = arrayList2;
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
        int length2 = uRLSpanArr == null ? 0 : uRLSpanArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            URLSpan uRLSpan = uRLSpanArr[i3];
            spannableStringBuilder.setSpan(new CallableURLSpan(uRLSpan.getURL(), this.onURLClickListener), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), 33);
        }
        return spannedFromHtml;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.richtext.f$4, reason: invalid class name */
    class AnonymousClass4 extends ClickableSpan {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ String cDD;
        final /* synthetic */ int cDE;
        final /* synthetic */ String cDF;
        final /* synthetic */ int cDG;
        final /* synthetic */ int cDH;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RichText.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.richtext.RichText$4", "android.view.View", "widget", "", "void"), TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD);
        }

        AnonymousClass4(String str, int i, String str2, int i2, int i3) {
            this.cDD = str;
            this.cDE = i;
            this.cDF = str2;
            this.cDG = i2;
            this.cDH = i3;
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            if ("reflect_player_btn_fullsize".equals(anonymousClass4.cDD)) {
                f.this.E(anonymousClass4.cDE, anonymousClass4.cDF);
                return;
            }
            if (!f.this.cCX || f.this.cDu.contains(anonymousClass4.cDF)) {
                if (f.this.cDm != null) {
                    f.this.cDm.f(f.this.cDv, anonymousClass4.cDH);
                    return;
                }
                return;
            }
            f.this.E(anonymousClass4.cDG, anonymousClass4.cDF);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.richtext.f$5, reason: invalid class name */
    class AnonymousClass5 extends ClickableSpan {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RichText.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.view.richtext.RichText$5", "android.view.View", "widget", "", "void"), 435);
        }

        AnonymousClass5() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(Spanned spanned, Class cls) {
        Object[] spans = spanned.getSpans(0, spanned.length(), cls);
        if (spans.length == 0) {
            return null;
        }
        return spans[spans.length - 1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(int i, String str) {
        Matcher matcher = cDk.matcher(this.cDr);
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            if (i2 == i) {
                matcher.appendReplacement(stringBuffer, "");
            } else {
                matcher.appendReplacement(stringBuffer, strGroup);
            }
            i2++;
        }
        this.cDu.add(str);
        this.cDr = matcher.appendTail(stringBuffer).toString();
        setText(kk(this.cDr));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        TextView textView = this.textView;
        if (textView != null) {
            textView.invalidate();
        } else {
            recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int aiJ() {
        int width = (this.textView.getWidth() - this.textView.getPaddingRight()) - this.textView.getPaddingLeft();
        if (width > 0) {
            return width;
        }
        int i = 0;
        if (this.textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.textView.getLayoutParams();
            i = marginLayoutParams.rightMargin + marginLayoutParams.leftMargin;
        }
        return com.ximalaya.ting.android.framework.g.b.cm(this.context) - ((this.textView.getPaddingRight() + this.textView.getPaddingLeft()) + i);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.view.richtext.f$6, reason: invalid class name */
    class AnonymousClass6 implements Html.ImageGetter {
        AnonymousClass6() {
        }

        @Override // android.text.Html.ImageGetter
        public Drawable getDrawable(String str) {
            String strAiB;
            final i iVar = new i();
            if ("reflect_player_btn_fullsize".equals(str)) {
                f.this.cDs.setBounds(25, 0, com.ximalaya.ting.android.framework.g.b.d(f.this.context, 64.0f) + 25, com.ximalaya.ting.android.framework.g.b.d(f.this.context, 20.0f));
                iVar.setBounds(25, 0, com.ximalaya.ting.android.framework.g.b.d(f.this.context, 64.0f) + 25, com.ximalaya.ting.android.framework.g.b.d(f.this.context, 20.0f) + f.this.cCZ);
                iVar.setDrawable(f.this.cDs);
                return iVar;
            }
            final c cVar = (c) f.this.cDn.get(str);
            if (cVar == null) {
                f.this.cDt.setBounds(0, 0, f.this.cDt.getIntrinsicWidth(), f.this.cDt.getIntrinsicHeight());
                iVar.setBounds(0, 0, f.this.cDt.getIntrinsicWidth(), f.this.cDt.getIntrinsicHeight() + f.this.cCZ);
                iVar.setDrawable(f.this.cDt);
                return iVar;
            }
            com.ximalaya.ting.android.framework.c.h.e eVar = null;
            Drawable bitmapDrawable = f.this.cDt;
            if (cVar != null && cVar.getWidth() > 0 && cVar.getHeight() > 0) {
                eVar = new com.ximalaya.ting.android.framework.c.h.e();
                int width = cVar.getWidth();
                int height = cVar.getHeight();
                if (!cVar.aiD()) {
                    int iAiJ = f.this.aiJ();
                    if (cVar.getWidth() > iAiJ && cVar.getWidth() > 0) {
                        height = (int) (((cVar.getHeight() * 1.0f) / cVar.getWidth()) * iAiJ);
                        cVar.setHeight(height);
                        cVar.setWidth(iAiJ);
                        width = iAiJ;
                    }
                } else if (cVar.aiF() <= 0 || cVar.aiE() <= 0) {
                    height = (int) (((height * 1.0f) / width) * f.this.cCY);
                    width = f.this.cCY;
                } else {
                    height = cVar.aiF();
                    width = cVar.aiE();
                }
                eVar.bbo = height;
                eVar.bbn = width;
                eVar.btR = f.this.cDl;
                eVar.btS = true;
                bitmapDrawable = new BitmapDrawable(f.this.context.getResources(), f.this.cj(width, height));
            }
            bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
            iVar.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight() + f.this.cCZ);
            iVar.setDrawable(bitmapDrawable);
            if (cVar.aiD()) {
                strAiB = cVar.aiC();
                if (TextUtils.isEmpty(strAiB)) {
                    strAiB = cVar.aiB();
                    if (TextUtils.isEmpty(strAiB)) {
                        strAiB = cVar.aiG();
                        if (TextUtils.isEmpty(strAiB)) {
                            strAiB = cVar.aiH();
                        }
                    }
                }
            } else {
                strAiB = cVar.aiB();
                if (TextUtils.isEmpty(strAiB)) {
                    strAiB = cVar.aiC();
                    if (TextUtils.isEmpty(strAiB)) {
                        strAiB = cVar.aiG();
                        if (TextUtils.isEmpty(strAiB)) {
                            strAiB = cVar.aiH();
                        }
                    }
                }
            }
            com.ximalaya.ting.android.framework.c.h.bZ(f.this.context).a(strAiB, eVar, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.view.richtext.f.6.1
                @Override // com.ximalaya.ting.android.framework.c.h.a
                public void e(String str2, Bitmap bitmap) {
                    if (bitmap != null) {
                        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(f.this.context.getResources(), bitmap);
                        if (cVar.aiD()) {
                            if (cVar.aiE() > 0 && cVar.aiF() > 0) {
                                c cVar2 = cVar;
                                cVar2.setWidth(cVar2.aiE());
                                c cVar3 = cVar;
                                cVar3.setHeight(cVar3.aiF());
                            } else if (cVar.getWidth() > 0 && cVar.getHeight() > 0) {
                                float height2 = cVar.getHeight() / cVar.getWidth();
                                int i = f.this.cCY;
                                cVar.setWidth(i);
                                cVar.setHeight((int) (i * height2));
                            } else {
                                float height3 = bitmap.getHeight() / bitmap.getWidth();
                                int i2 = f.this.cCY;
                                cVar.setWidth(i2);
                                cVar.setHeight((int) (i2 * height3));
                            }
                        }
                        if (cVar.getWidth() <= 0 || cVar.getHeight() <= 0) {
                            int iAiJ2 = f.this.aiJ();
                            int iD = com.ximalaya.ting.android.framework.g.b.d(f.this.context, bitmap.getWidth());
                            if (iD > iAiJ2) {
                                cVar.setWidth(iAiJ2);
                                cVar.setHeight((int) (((com.ximalaya.ting.android.framework.g.b.d(f.this.context, bitmap.getHeight()) * 1.0f) / iD) * iAiJ2));
                            } else {
                                cVar.setWidth(iD);
                                cVar.setHeight(com.ximalaya.ting.android.framework.g.b.d(f.this.context, bitmap.getHeight()));
                            }
                        }
                        int width2 = cVar.getWidth();
                        int height4 = cVar.getHeight();
                        iVar.setBounds(0, 0, width2, f.this.cCZ + height4);
                        bitmapDrawable2.setBounds(0, 0, width2, height4);
                        iVar.setDrawable(bitmapDrawable2);
                        f.this.textView.post(new Runnable() { // from class: com.ximalaya.ting.android.host.view.richtext.f.6.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                f.this.setText(f.this.textView.getText());
                            }
                        });
                    }
                }
            }, false);
            return iVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap cj(int i, int i2) {
        try {
            if (i > aiJ()) {
                float f = (i2 * 1.0f) / i;
                i = aiJ();
                i2 = (int) (f * i);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(-3355444);
            canvas.drawRect(0.0f, 0.0f, i, i2, paint);
            paint.setTextSize(e(this.context, 12.0f));
            paint.setColor(-1);
            canvas.drawText("加载中...", com.ximalaya.ting.android.framework.g.b.d(this.context, 10.0f), com.ximalaya.ting.android.framework.g.b.d(this.context, 20.0f), paint);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int e(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private void kl(String str) {
        String str2;
        String str3;
        this.cDv = new ArrayList();
        this.cDn = new HashMap<>();
        Matcher matcher = cDb.matcher(str);
        int i = 0;
        while (matcher.find()) {
            String strTrim = matcher.group().trim();
            Matcher matcher2 = cDe.matcher(strTrim);
            String strKn = matcher2.find() ? kn(matcher2.group().trim().substring(11)) : null;
            Matcher matcher3 = cDf.matcher(strTrim);
            String strKn2 = matcher3.find() ? kn(matcher3.group().trim().substring(13)) : null;
            Matcher matcher4 = cDi.matcher(strTrim);
            if (matcher4.find()) {
                String strKn3 = kn(matcher4.group().trim().substring(12));
                this.cDv.add(strKn3);
                str2 = strKn3;
            } else {
                str2 = null;
            }
            Matcher matcher5 = cDj.matcher(strTrim);
            if (matcher5.find()) {
                String strKn4 = kn(matcher5.group().trim().substring(4));
                if (str2 == null && !"reflect_player_btn_fullsize".equals(strKn4)) {
                    this.cDv.add(strKn4);
                }
                str3 = strKn4;
            } else {
                str3 = null;
            }
            if (!TextUtils.isEmpty(str3)) {
                c cVar = new c(strKn, strKn2, str2, str3, i, this.cCX && !this.cDu.contains(str3));
                Matcher matcher6 = cDc.matcher(strTrim);
                if (matcher6.find()) {
                    cVar.setWidth(com.ximalaya.ting.android.framework.g.b.d(this.context, km(kn(matcher6.group().trim().substring(17)))));
                }
                Matcher matcher7 = cDd.matcher(strTrim);
                if (matcher7.find()) {
                    cVar.setHeight(com.ximalaya.ting.android.framework.g.b.d(this.context, km(kn(matcher7.group().trim().substring(18)))));
                }
                Matcher matcher8 = cDg.matcher(strTrim);
                if (matcher8.find()) {
                    cVar.lQ(com.ximalaya.ting.android.framework.g.b.d(this.context, km(kn(matcher8.group().trim().substring(19)))));
                }
                Matcher matcher9 = cDh.matcher(strTrim);
                if (matcher9.find()) {
                    cVar.lR(com.ximalaya.ting.android.framework.g.b.d(this.context, km(kn(matcher9.group().trim().substring(20)))));
                }
                this.cDn.put(str3, cVar);
                i++;
            }
        }
    }

    private static int km(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }

    private static String kn(String str) {
        Matcher matcher = cDa.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static f aF(Context context, String str) {
        f fVar = new f(context);
        fVar.cDr = str;
        return fVar;
    }

    public f eK(boolean z) {
        this.cDp = z;
        return this;
    }

    public f a(d dVar) {
        this.cDm = dVar;
        return this;
    }

    public f a(e eVar) {
        this.onURLClickListener = eVar;
        return this;
    }

    public f eL(boolean z) {
        this.cCX = z;
        return this;
    }
}
