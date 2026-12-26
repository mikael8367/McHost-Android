package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.ads.tt;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xd extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile m6 f17797b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17798a;

    public /* synthetic */ xd(int i4) {
        this.f17798a = i4;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f17798a) {
            case 0:
                String stringExtra = intent.getStringExtra("com.google.android.gms.phenotype.PACKAGE_NAME");
                if (stringExtra == null) {
                    return;
                }
                if (stringExtra.contains("../") || stringExtra.contains("/..")) {
                    StringBuilder sb2 = new StringBuilder(stringExtra.length() + 68);
                    sb2.append("Got an invalid config package for P/H that includes '..': ");
                    sb2.append(stringExtra);
                    sb2.append(". Exiting.");
                    Log.w("PhUpdateBroadcastRecv", sb2.toString());
                    return;
                }
                m6 m6Var = f17797b;
                if (m6Var == null) {
                    Log.w("PhUpdateBroadcastRecv", "No callback registered for P/H UPDATE broadcast. Exiting.");
                    return;
                }
                ed edVar = (ed) ((ConcurrentHashMap) ((m6) m6Var.f17458b).f17458b).get(stringExtra);
                if (edVar != null) {
                    edVar.f17153a.b();
                    return;
                }
                return;
            case 1:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra == 0) {
                        tt.M = 1;
                        return;
                    } else {
                        if (intExtra == 1) {
                            tt.M = 2;
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra2 = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra2 == 0) {
                        kb.a2.f25546e = 1;
                        return;
                    } else {
                        if (intExtra2 == 1) {
                            kb.a2.f25546e = 2;
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                synchronized (a8.j.f298b) {
                    a8.j.f299c = false;
                    a8.j.f300d = false;
                    a8.m.f("Ad debug logging enablement is out of date.");
                    break;
                }
                af.x2.r(context);
                return;
        }
    }
}
