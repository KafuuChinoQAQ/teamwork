package com.ximalaya.ting.android.opensdk.player.receive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.a;
import com.ximalaya.ting.android.opensdk.player.b;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.player.service.f;
import com.ximalaya.ting.android.opensdk.player.service.i;
import com.ximalaya.ting.android.routeservice.service.c.c;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class PlayerReceiver extends BroadcastReceiver {
    private int index = -1;

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) throws Throwable {
        if (intent == null || intent.getAction().equals("com.ximalaya.ting.android.ACTION_CONTROL_RELEASE_SERVICE")) {
            a.akZ();
            return;
        }
        final XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ == null && "com.ximalaya.ting.android.ACTION_CLOSE_MAIN".equals(intent.getAction())) {
            return;
        }
        if (xmPlayerServiceAnZ == null) {
            b.eT(context).b(new b.a() { // from class: com.ximalaya.ting.android.opensdk.player.receive.PlayerReceiver.1
                @Override // com.ximalaya.ting.android.opensdk.player.b.a
                public void onConnected() {
                    d.d("PLAYERRECEIVER", "XmPlayerManagerForPlayer onConnected");
                    c cVar = (c) com.ximalaya.ting.android.routeservice.a.arl().x(c.class);
                    if (cVar != null) {
                        cVar.a(new com.ximalaya.ting.android.routeservice.service.c.d() { // from class: com.ximalaya.ting.android.opensdk.player.receive.PlayerReceiver.1.1
                            @Override // com.ximalaya.ting.android.routeservice.service.c.d
                            public void ml(int i) throws Throwable {
                                PlayerReceiver.this.index = i;
                                d.d("PLAYERRECEIVER", "setHistoryPlayListToPlayer onLoadFinish");
                                PlayerReceiver.this.a(context, intent, XmPlayerService.anZ(), true);
                            }
                        });
                    }
                }
            });
            return;
        }
        f fVarAoh = xmPlayerServiceAnZ.aoh();
        if (fVarAoh != null && fVarAoh.alo() != null && fVarAoh.alo().size() == 0) {
            c cVar = (c) com.ximalaya.ting.android.routeservice.a.arl().x(c.class);
            if (cVar != null) {
                cVar.a(new com.ximalaya.ting.android.routeservice.service.c.d() { // from class: com.ximalaya.ting.android.opensdk.player.receive.PlayerReceiver.2
                    @Override // com.ximalaya.ting.android.routeservice.service.c.d
                    public void ml(int i) throws Throwable {
                        PlayerReceiver.this.index = i;
                        d.d("PLAYERRECEIVER", "setHistoryPlayListToPlayer onLoadFinish");
                        PlayerReceiver.this.a(context, intent, xmPlayerServiceAnZ, false);
                    }
                });
                if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() != null && com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() != null) {
                    if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoC()) {
                        cVar.cU(false);
                        return;
                    }
                    return;
                }
                cVar.cU(true);
                return;
            }
            return;
        }
        a(context, intent, xmPlayerServiceAnZ, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, Intent intent, XmPlayerService xmPlayerService, boolean z) throws Throwable {
        boolean zIsPlaying;
        if (xmPlayerService == null) {
            return;
        }
        d.d("PLAYERRECEIVER", "handleAction " + intent.getAction());
        if (intent.getBooleanExtra("from_notification", false)) {
            Intent intent2 = new Intent();
            intent2.setAction("notification_event");
            intent2.putExtra("cur_position", xmPlayerService.amP());
            intent2.putExtra("duration", xmPlayerService.getDuration());
            PlayableModel playableModelAof = xmPlayerService.aof();
            if (playableModelAof != null) {
                if ("track".equals(playableModelAof.getKind())) {
                    intent2.putExtra("player_type", "track");
                } else if (PlayableModel.KIND_LIVE_FLV.equals(playableModelAof.getKind())) {
                    intent2.putExtra("player_type", "live");
                } else if (PlayableModel.KIND_RADIO.equals(playableModelAof.getKind()) || PlayableModel.KIND_SCHEDULE.equals(playableModelAof.getKind())) {
                    intent2.putExtra("player_type", PlayableModel.KIND_RADIO);
                }
                intent2.putExtra("player_id", String.valueOf(playableModelAof.getDataId()));
            }
            if ("com.ximalaya.ting.android.ACTION_CLOSE".equals(intent.getAction()) || "com.ximalaya.ting.android.ACTION_CLOSE_MAIN".equals(intent.getAction())) {
                intent2.putExtra("item_id", "close");
            } else if ("com.ximalaya.ting.android.ACTION_CONTROL_PLAY_NEXT".equals(intent.getAction()) || "com.ximalaya.ting.android.ACTION_CONTROL_PLAY_NEXT_MAIN".equals(intent.getAction())) {
                intent2.putExtra("item_id", "next");
            } else if ("com.ximalaya.ting.android.ACTION_CONTROL_PLAY_PRE".equals(intent.getAction()) || "com.ximalaya.ting.android.ACTION_CONTROL_PLAY_PRE_MAIN".equals(intent.getAction())) {
                intent2.putExtra("item_id", "previous");
            } else if ("com.ximalaya.ting.android.ACTION_PLUS_TIME".equals(intent.getAction()) || "com.ximalaya.ting.android.ACTION_PLUS_TIME_MAIN".equals(intent.getAction())) {
                intent2.putExtra("item_id", "fastForward");
            } else if ("com.ximalaya.ting.android.ACTION_LESS_TIME".equals(intent.getAction()) || "com.ximalaya.ting.android.ACTION_LESS_TIME_MAIN".equals(intent.getAction())) {
                intent2.putExtra("item_id", "fastReverse");
            } else if ("com.ximalaya.ting.android.ACTION_CONTROL_START_PAUSE".equals(intent.getAction()) || "com.ximalaya.ting.android.ACTION_CONTROL_START_PAUSE_MAIN".equals(intent.getAction())) {
                if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() != null && com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() != null) {
                    zIsPlaying = com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoC();
                } else {
                    zIsPlaying = xmPlayerService.isPlaying();
                }
                if (zIsPlaying) {
                    intent2.putExtra("item_id", "pause");
                } else {
                    intent2.putExtra("item_id", "play");
                }
                PlayableModel playableModelAof2 = xmPlayerService.aof();
                if (!zIsPlaying && playableModelAof2 != null && (playableModelAof2 instanceof Track) && ((Track) playableModelAof2).getType() == 4) {
                    try {
                        Intent intent3 = new Intent(context, Class.forName("com.ximalaya.ting.android.host.activity.MainActivity"));
                        intent3.setFlags(268435456);
                        intent3.putExtra("notification_entry", "com.ximalaya.ting.android.EXTRY_NOTIFICATION_TO_MAINACTIVITY");
                        xmPlayerService.startActivity(intent3);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            android.support.v4.content.c.N(context).f(intent2);
        }
        if ("com.ximalaya.ting.android.ACTION_CLOSE_MAIN".equals(intent.getAction()) || "com.ximalaya.ting.android.ACTION_CLOSE".equals(intent.getAction())) {
            d.log("process Main is running");
            if (intent.getBooleanExtra("extre_is_real_close_app", false)) {
                if (xmPlayerService != null) {
                    xmPlayerService.aob();
                    xmPlayerService.Ko();
                    return;
                }
                return;
            }
            if (xmPlayerService != null) {
                com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().pause();
                xmPlayerService.fs(true);
                xmPlayerService.aob();
                xmPlayerService.Za();
                return;
            }
            return;
        }
        if (intent.getAction().equals("com.ximalaya.ting.android.ACTION_CONTROL_PLAY_PRE_MAIN") && xmPlayerService != null) {
            xmPlayerService.amJ();
            return;
        }
        if (intent.getAction().equals("com.ximalaya.ting.android.ACTION_CONTROL_PLAY_NEXT_MAIN") && xmPlayerService != null) {
            xmPlayerService.amK();
            return;
        }
        if ((intent.getAction().equals("com.ximalaya.ting.android.ACTION_PLUS_TIME_MAIN") || intent.getAction().equals("com.ximalaya.ting.android.ACTION_PLUS_TIME")) && xmPlayerService != null) {
            d.d("PLAYERRECEIVER", "快进15s");
            xmPlayerService.seekTo(xmPlayerService.amP() + 15000);
            return;
        }
        if ((intent.getAction().equals("com.ximalaya.ting.android.ACTION_LESS_TIME_MAIN") || intent.getAction().equals("com.ximalaya.ting.android.ACTION_LESS_TIME")) && xmPlayerService != null) {
            d.d("PLAYERRECEIVER", "快退15s");
            int iAmP = xmPlayerService.amP() - 15000;
            if (iAmP <= 0) {
                iAmP = 0;
            }
            xmPlayerService.seekTo(iAmP);
            return;
        }
        if (intent.getAction().equals("com.ximalaya.ting.android.ACTION_CONTROL_START_PAUSE_MAIN") && xmPlayerService != null) {
            if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() != null && com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoA() != null) {
                if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoC()) {
                    com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().pause();
                    return;
                } else {
                    com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().start();
                    return;
                }
            }
            if (xmPlayerService.isPlaying()) {
                xmPlayerService.fs(true);
                return;
            }
            i iVarAoi = xmPlayerService.aoi();
            f fVarAoh = xmPlayerService.aoh();
            if (iVarAoi != null && fVarAoh != null && iVarAoi.anP() == 4) {
                int iAmO = fVarAoh.amO();
                if (iAmO == -1) {
                    iAmO = this.index;
                }
                if (iAmO == -1) {
                    return;
                }
                xmPlayerService.mp(iAmO);
                return;
            }
            xmPlayerService.ft(z);
            return;
        }
        if (xmPlayerService == null && context.getApplicationInfo().packageName.equalsIgnoreCase("com.ximalaya.ting.android.car")) {
            a.release();
            Intent intent4 = new Intent("android.intent.action.VIEW");
            intent4.setData(Uri.parse("tingcar://open"));
            intent4.addFlags(268435456);
            if (intent4.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent4);
                return;
            }
            return;
        }
        if (xmPlayerService != null) {
            if (intent.getAction().equals("com.ximalaya.ting.android.ACTION_CONTROL_PLAY_NEXT")) {
                xmPlayerService.amK();
                return;
            }
            if (intent.getAction().equals("com.ximalaya.ting.android.ACTION_CONTROL_PLAY_PRE")) {
                xmPlayerService.amJ();
                return;
            }
            if (intent.getAction().equals("com.ximalaya.ting.android.ACTION_CONTROL_START_PAUSE")) {
                if (xmPlayerService.alp() == 0 && context.getApplicationInfo().packageName.equalsIgnoreCase("com.ximalaya.ting.android.car")) {
                    Intent intent5 = new Intent("android.intent.action.VIEW");
                    intent5.setData(Uri.parse("tingcar://open"));
                    intent5.addFlags(268435456);
                    if (intent5.resolveActivity(context.getPackageManager()) != null) {
                        context.startActivity(intent5);
                        return;
                    }
                    return;
                }
                if (xmPlayerService.isPlaying()) {
                    xmPlayerService.fs(true);
                } else {
                    xmPlayerService.ft(z);
                }
            }
        }
    }
}
