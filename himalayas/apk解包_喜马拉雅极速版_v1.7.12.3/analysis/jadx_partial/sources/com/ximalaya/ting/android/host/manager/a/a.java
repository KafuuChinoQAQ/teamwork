package com.ximalaya.ting.android.host.manager.a;

import android.content.Context;
import android.support.v4.f.f;
import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.v.e;
import com.ximalaya.ting.android.xmutil.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a implements i {
    private static final String TAG = "a";
    private e bWi;
    private f<HashSet<Long>> bWj;
    private android.support.v4.f.a<Long, Long> bWk;
    public f<HashSet<Long>> bWl;
    public HashSet<Long> bWm;
    public HashSet<Long> bWn;
    public HashSet<Long> bWo;
    public HashSet<Long> bWp;
    private ArrayList<String> bWq;
    private ArrayList<String> bWr;
    private boolean bWs;
    private boolean bWt;
    private long bWu;
    private List<InterfaceC0225a> bWv;
    private Context mContext;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0225a {
        void a(e eVar);
    }

    /* synthetic */ a(AnonymousClass1 anonymousClass1) {
        this();
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
        b(new e());
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        this.bWu = loginInfoModelNew.getUid();
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
        this.bWu = loginInfoModelNew2.getUid();
    }

    private static class b {
        private static final a bWx = new a(null);
    }

    public static a da(Context context) {
        b.bWx.init(context.getApplicationContext());
        return b.bWx;
    }

    private void init(Context context) {
        if (this.bWs) {
            return;
        }
        this.mContext = context.getApplicationContext();
        this.bWi.setUid(c.SI() ? c.getUid() : 0L);
        this.bWu = this.bWi.getUid();
        c.SH().a(this);
        this.bWs = true;
    }

    private a() {
        this.bWi = new e();
        this.bWj = new f<>();
        this.bWk = new android.support.v4.f.a<>();
        this.bWl = new f<>();
        this.bWm = new HashSet<>();
        this.bWn = new HashSet<>();
        this.bWo = new HashSet<>();
        this.bWp = new HashSet<>();
        this.bWs = false;
        this.bWt = false;
        this.bWv = new ArrayList();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.a.a$1, reason: invalid class name */
    class AnonymousClass1 implements com.ximalaya.ting.android.opensdk.b.c<List<String>> {
        final /* synthetic */ a bWw;

        @Override // com.ximalaya.ting.android.opensdk.b.c
        public void onError(int i, String str) {
        }

        @Override // com.ximalaya.ting.android.opensdk.b.c
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<String> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.bWw.bWr.clear();
            this.bWw.bWr.addAll(list);
        }
    }

    public void SA() {
        for (InterfaceC0225a interfaceC0225a : this.bWv) {
            e eVar = this.bWi;
            if (eVar != null) {
                interfaceC0225a.a(eVar);
                d.d("NoReadManage", interfaceC0225a.getClass().getSimpleName() + " : " + this.bWi.leters);
            }
        }
    }

    public void db(Context context) {
        if (c.SI()) {
            android.support.v4.f.a aVar = new android.support.v4.f.a();
            aVar.put("onlyNeedUnreadCount", "true");
            CommonRequestM.getOfficeSessionList(aVar, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.n.a>() { // from class: com.ximalaya.ting.android.host.manager.a.a.2
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.n.a aVar2) {
                    if (aVar2 == null) {
                        return;
                    }
                    a.this.Z(aVar2.previewMsgs);
                }
            });
            CommonRequestM.getInstanse().getUnReadMsg(new com.ximalaya.ting.android.opensdk.b.c<e>() { // from class: com.ximalaya.ting.android.host.manager.a.a.3
                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public void onSuccess(e eVar) {
                    if (eVar == null) {
                        return;
                    }
                    a.this.b(eVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(List<com.ximalaya.ting.android.host.model.n.a.C0251a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (com.ximalaya.ting.android.host.model.n.a.C0251a c0251a : list) {
            switch (c0251a.msgType) {
                case 1:
                    this.bWi.mCommentUnreadCount = c0251a.unreadCount;
                    break;
                case 2:
                    this.bWi.mTingGroupUnreadCount = c0251a.unreadCount;
                    break;
                case 3:
                    this.bWi.mWendaUnreadCount = c0251a.unreadCount;
                    break;
                case 4:
                    this.bWi.mGroupNoticeUnreadCount = c0251a.unreadCount;
                    break;
                case 5:
                    this.bWi.mGroupTopicUnreadCount = c0251a.unreadCount;
                    break;
            }
        }
    }

    public void a(InterfaceC0225a interfaceC0225a) {
        if (interfaceC0225a == null || this.bWv.contains(interfaceC0225a)) {
            return;
        }
        this.bWv.add(interfaceC0225a);
    }

    public void b(e eVar) {
        if (eVar == null) {
            return;
        }
        this.bWi.setMessages(eVar.getMessages());
        this.bWi.setUnreadSubscribeCount(eVar.getUnreadSubscribeCount());
        this.bWi.setNewComments(eVar.getNewComments());
        this.bWi.setNoReadFollowers(eVar.getNoReadFollowers());
        this.bWi.setNewZoneCommentCount(eVar.getNewZoneCommentCount());
        this.bWi.setNewThirdRegisters(eVar.getNewThirdRegisters());
        this.bWi.setSquareTabUnreadItemCount(eVar.getSquareTabUnreadItemCount());
        this.bWi.setTingGroupCommentNoReadCount(eVar.getTingGroupCommentNoReadCount());
        this.bWi.setTingGroupPraiseNoReadCount(eVar.getTingGroupPraiseNoReadCount());
        this.bWi.setNoReadAskAndAnswerMsgs(eVar.getNoReadAskAndAnswerMsgs());
        this.bWi.setCommunityInfo(eVar.getCommunityInfo());
        SA();
    }

    private synchronized void SB() {
        if (this.bWj != null) {
            this.bWj.clear();
        }
        if (this.bWk != null) {
            this.bWk.clear();
        }
        if (this.bWl != null) {
            this.bWl.clear();
        }
        if (this.bWm != null) {
            this.bWm.clear();
        }
        if (this.bWn != null) {
            this.bWn.clear();
        }
        if (this.bWo != null) {
            this.bWo.clear();
        }
        if (this.bWp != null) {
            this.bWp.clear();
        }
        if (this.bWq != null) {
            this.bWq.clear();
        }
        if (this.bWr != null) {
            this.bWr.clear();
        }
        this.bWi = new e();
        SA();
        if (this.bWv != null) {
            this.bWv.clear();
        }
        c.SH().b(this);
        this.bWt = false;
        this.bWs = false;
    }

    public static void release() {
        b.bWx.SB();
    }
}
