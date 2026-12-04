package com.ximalaya.ting.android.host.fragment.verify;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.httputil.m;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class VerifyCodeDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static VerifyCodeDialogFragment verifyCodeDialogFragment;
    private String bJA;
    private String bJB;
    private ImageView bJC;
    private a bJD;
    private EditText bJE;
    private ProgressDialog bJF;
    private View bJw;
    private View bJx;
    private View bJy;
    private View bJz;

    public interface a {
        void Oo();

        void gq(String str);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragment.java", VerifyCodeDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.APK_INVALID);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    public VerifyCodeDialogFragment() {
    }

    public VerifyCodeDialogFragment(String str, String str2, a aVar) {
        this.bJA = str;
        this.bJB = str2;
        this.bJD = aVar;
    }

    public void Oj() {
        new j<Void, Void, Bitmap>() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment.1
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragment.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "android.app.ProgressDialog", "", "", "", "void"), 108);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public Bitmap doInBackground(Void... voidArr) {
                try {
                    return com.ximalaya.ting.android.framework.c.h.bZ(VerifyCodeDialogFragment.this.eY()).fb(VerifyCodeDialogFragment.this.bJB);
                } catch (m e) {
                    e = e;
                    e.printStackTrace();
                    return null;
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    return null;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Bitmap bitmap) {
                if (VerifyCodeDialogFragment.this.bJF != null) {
                    VerifyCodeDialogFragment.this.bJF.dismiss();
                    VerifyCodeDialogFragment.this.bJF = null;
                }
                if (!VerifyCodeDialogFragment.this.isAdded() || VerifyCodeDialogFragment.this.eY() == null || bitmap == null) {
                    return;
                }
                VerifyCodeDialogFragment.this.bJC.setImageBitmap(bitmap);
            }

            @Override // android.os.AsyncTask
            protected void onPreExecute() {
                VerifyCodeDialogFragment verifyCodeDialogFragment2 = VerifyCodeDialogFragment.this;
                verifyCodeDialogFragment2.bJF = new com.ximalaya.ting.android.framework.view.dialog.j(verifyCodeDialogFragment2.eY());
                VerifyCodeDialogFragment.this.bJF.setCanceledOnTouchOutside(false);
                ProgressDialog progressDialog = VerifyCodeDialogFragment.this.bJF;
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, progressDialog);
                try {
                    progressDialog.show();
                } finally {
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                }
            }
        }.o(new Void[0]);
    }

    private void Ok() {
        this.bJx = this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_change_verification_code);
        this.bJy = this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_cancel);
        this.bJz = this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_tv_affirm);
        this.bJC = (ImageView) this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_iv_verification_code);
        this.bJE = (EditText) this.bJw.findViewById(com.ximalaya.ting.android.host.a.e.host_et_verification_code);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ol() {
        if (this.bJD != null) {
            if (this.bJE.getText().length() == 0) {
                com.ximalaya.ting.android.framework.g.a.c.a(eY().getApplicationContext(), "请输入验证码", 0).show();
                return;
            }
            this.bJD.gq(this.bJE.getText().toString());
            this.bJE.setText("");
            dismiss();
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment$2", "android.view.View", "v", "", "void"), 138);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (VerifyCodeDialogFragment.this.bJD != null) {
                VerifyCodeDialogFragment.this.bJD.Oo();
            }
            VerifyCodeDialogFragment.this.bJE.setText("");
            VerifyCodeDialogFragment.this.dismiss();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.android.host.fragment.verify.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void Om() {
        this.bJy.setOnClickListener(new AnonymousClass2());
        this.bJz.setOnClickListener(new AnonymousClass3());
        this.bJx.setOnClickListener(new AnonymousClass4());
        Oj();
        AutoTraceHelper.d(this.bJy, "");
        AutoTraceHelper.d(this.bJz, "");
        AutoTraceHelper.d(this.bJx, "");
        this.bJE.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment.5
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                InputMethodManager inputMethodManager;
                if (i != 6 || (inputMethodManager = (InputMethodManager) VerifyCodeDialogFragment.this.eY().getSystemService("input_method")) == null) {
                    return false;
                }
                inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                VerifyCodeDialogFragment.this.Ol();
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment$3", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_9);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            VerifyCodeDialogFragment.this.Ol();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("VerifyCodeDialogFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment$4", "android.view.View", "v", "", "void"), 155);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            VerifyCodeDialogFragment.this.Oj();
            VerifyCodeDialogFragment.this.bJE.setText("");
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Ok();
        Om();
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setBackgroundDrawableResource(com.ximalaya.ting.android.host.a.b.host_transparent);
        }
        setCancelable(false);
        return dialogOnCreateDialog;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        int i = com.ximalaya.ting.android.host.a.f.host_check_code_layout;
        this.bJw = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        return this.bJw;
    }

    static final View a(VerifyCodeDialogFragment verifyCodeDialogFragment2, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    public void a(android.support.v4.app.j jVar, String str, String str2) {
        this.bJB = str2;
        if (jVar != null) {
            super.a(jVar, str);
        }
    }

    public static synchronized <T> void a(FragmentActivity fragmentActivity, JSONObject jSONObject, String str, Map<String, String> map, com.ximalaya.ting.android.opensdk.b.c<T> cVar, CommonRequestM.b<T> bVar, boolean z, String str2) {
        if (jSONObject == null) {
            return;
        }
        fragmentActivity.runOnUiThread(new AnonymousClass6(jSONObject, cVar, map, z, str2, str, bVar, fragmentActivity));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment$6, reason: invalid class name */
    static class AnonymousClass6 implements Runnable {
        final /* synthetic */ boolean bJH;
        final /* synthetic */ String bJI;
        final /* synthetic */ CommonRequestM.b bJJ;
        final /* synthetic */ FragmentActivity bJK;
        final /* synthetic */ com.ximalaya.ting.android.opensdk.b.c val$callback;
        final /* synthetic */ JSONObject val$jsonObject;
        final /* synthetic */ Map val$specificParams;
        final /* synthetic */ String val$url;

        AnonymousClass6(JSONObject jSONObject, com.ximalaya.ting.android.opensdk.b.c cVar, Map map, boolean z, String str, String str2, CommonRequestM.b bVar, FragmentActivity fragmentActivity) {
            this.val$jsonObject = jSONObject;
            this.val$callback = cVar;
            this.val$specificParams = map;
            this.bJH = z;
            this.bJI = str;
            this.val$url = str2;
            this.bJJ = bVar;
            this.bJK = fragmentActivity;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                final String strOptString = this.val$jsonObject.optString("checkUUID");
                if (VerifyCodeDialogFragment.verifyCodeDialogFragment == null) {
                    VerifyCodeDialogFragment unused = VerifyCodeDialogFragment.verifyCodeDialogFragment = new VerifyCodeDialogFragment("from_other", this.val$jsonObject.getString("checkCodeUrl"), new a() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment.6.1
                        @Override // com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment.a
                        public void Oo() {
                            if (VerifyCodeDialogFragment.verifyCodeDialogFragment != null) {
                                VerifyCodeDialogFragment.verifyCodeDialogFragment.dismissAllowingStateLoss();
                                VerifyCodeDialogFragment unused2 = VerifyCodeDialogFragment.verifyCodeDialogFragment = null;
                            }
                            if (AnonymousClass6.this.val$callback != null) {
                                AnonymousClass6.this.val$callback.onError(-2, "取消验证");
                            }
                        }

                        @Override // com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment.a
                        public void gq(String str) {
                            String[] strArrSplit;
                            try {
                                HashMap map = new HashMap();
                                if (AnonymousClass6.this.val$specificParams != null) {
                                    map.putAll(AnonymousClass6.this.val$specificParams);
                                }
                                map.put("checkCode", str);
                                map.put("checkUUID", strOptString);
                                com.ximalaya.ting.android.opensdk.b.c<T> cVar = new com.ximalaya.ting.android.opensdk.b.c<T>() { // from class: com.ximalaya.ting.android.host.fragment.verify.VerifyCodeDialogFragment.6.1.1
                                    @Override // com.ximalaya.ting.android.opensdk.b.c
                                    public void onSuccess(T t) {
                                        if (AnonymousClass6.this.val$callback != null) {
                                            AnonymousClass6.this.val$callback.onSuccess(t);
                                        }
                                    }

                                    @Override // com.ximalaya.ting.android.opensdk.b.c
                                    public void onError(int i, String str2) {
                                        if (AnonymousClass6.this.val$callback != null) {
                                            AnonymousClass6.this.val$callback.onError(i, str2);
                                        }
                                    }
                                };
                                if (AnonymousClass6.this.bJH) {
                                    if (TextUtils.isEmpty(AnonymousClass6.this.bJI)) {
                                        CommonRequestM.basePostRequest(AnonymousClass6.this.val$url, map, cVar, AnonymousClass6.this.bJJ);
                                    } else {
                                        String str2 = AnonymousClass6.this.val$url;
                                        if (AnonymousClass6.this.val$url.contains("?") && (strArrSplit = AnonymousClass6.this.val$url.split("\\?")) != null && strArrSplit.length > 0) {
                                            str2 = strArrSplit[0];
                                        }
                                        CommonRequestM.basePostRequestWithStr(str2 + "?checkCode=" + str + "&checkUUID=" + strOptString, AnonymousClass6.this.bJI, cVar, AnonymousClass6.this.bJJ);
                                    }
                                } else {
                                    CommonRequestM.baseGetRequest(AnonymousClass6.this.val$url, map, cVar, AnonymousClass6.this.bJJ);
                                }
                                if (VerifyCodeDialogFragment.verifyCodeDialogFragment != null) {
                                    VerifyCodeDialogFragment.verifyCodeDialogFragment.dismissAllowingStateLoss();
                                    VerifyCodeDialogFragment unused2 = VerifyCodeDialogFragment.verifyCodeDialogFragment = null;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                }
                VerifyCodeDialogFragment.verifyCodeDialogFragment.a(this.bJK.getSupportFragmentManager(), "from_register", this.val$jsonObject.getString("checkCodeUrl"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
