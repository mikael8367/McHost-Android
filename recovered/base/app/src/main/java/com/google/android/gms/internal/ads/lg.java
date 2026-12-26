package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lg extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10216b;

    public /* synthetic */ lg(Object obj, int i4) {
        this.f10215a = i4;
        this.f10216b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f10215a) {
            case 0:
                ((mg) this.f10216b).c();
                return;
            case 1:
                ((fi) this.f10216b).d(3);
                return;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    ((aq0) this.f10216b).g(new df(1));
                    return;
                }
                return;
            case 3:
                ((wk0) this.f10216b).f14222a.execute(new ka1(29, this, context));
                return;
            case 4:
                sv0 sv0Var = (sv0) this.f10216b;
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    sv0Var.a(true, sv0Var.f12948c);
                    sv0Var.f12947b = true;
                    return;
                } else {
                    if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                        sv0Var.a(false, sv0Var.f12948c);
                        sv0Var.f12947b = false;
                        return;
                    }
                    return;
                }
            case 5:
                if (isInitialStickyBroadcast()) {
                    return;
                }
                dv dvVar = (dv) this.f10216b;
                dvVar.k(sw1.a(context, intent, (a60) dvVar.G, (AudioDeviceInfo) dvVar.F, dvVar.j()));
                return;
            case 6:
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    ((Handler) ((zn0) this.f10216b).f15723e).post(new md.a(1, this, intent.getIntExtra("plugged", -1) <= 0));
                    return;
                }
                return;
            case 7:
                x9.j1 j1Var = (x9.j1) this.f10216b;
                if (intent == null) {
                    x9.t0 t0Var = j1Var.f35599f;
                    x9.j1.l(t0Var);
                    t0Var.E.e("App receiver called with null intent");
                    return;
                }
                String action = intent.getAction();
                if (action == null) {
                    x9.t0 t0Var2 = j1Var.f35599f;
                    x9.j1.l(t0Var2);
                    t0Var2.E.e("App receiver called with null action");
                    return;
                }
                int iHashCode = action.hashCode();
                if (iHashCode != -1928239649) {
                    if (iHashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                        x9.t0 t0Var3 = j1Var.f35599f;
                        x9.j1.l(t0Var3);
                        t0Var3.J.e("[sgtm] App Receiver notified batches are available");
                        x9.h1 h1Var = j1Var.C;
                        x9.j1.l(h1Var);
                        h1Var.H(new x9.h3(this, 2));
                        return;
                    }
                } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
                    com.google.android.gms.internal.measurement.r4.a();
                    if (j1Var.f35597d.K(null, x9.e0.P0)) {
                        x9.t0 t0Var4 = j1Var.f35599f;
                        x9.j1.l(t0Var4);
                        t0Var4.J.e("App receiver notified triggers are available");
                        x9.h1 h1Var2 = j1Var.C;
                        x9.j1.l(h1Var2);
                        h1Var2.H(new x9.h3(j1Var, 3));
                        return;
                    }
                    return;
                }
                x9.t0 t0Var5 = j1Var.f35599f;
                x9.j1.l(t0Var5);
                t0Var5.E.e("App receiver called with unknown action");
                return;
            case 8:
                kotlin.jvm.internal.m.f(context, "context");
                kotlin.jvm.internal.m.f(intent, "intent");
                y5.a aVar = (y5.a) this.f10216b;
                switch (aVar.f36499g) {
                    case 0:
                        String action2 = intent.getAction();
                        if (action2 == null) {
                            return;
                        }
                        r5.v.e().a(y5.b.f36500a, "Received ".concat(action2));
                        switch (action2) {
                            case "android.intent.action.ACTION_POWER_DISCONNECTED":
                                aVar.b(Boolean.FALSE);
                                return;
                            case "android.os.action.DISCHARGING":
                                aVar.b(Boolean.FALSE);
                                return;
                            case "android.os.action.CHARGING":
                                aVar.b(Boolean.TRUE);
                                return;
                            case "android.intent.action.ACTION_POWER_CONNECTED":
                                aVar.b(Boolean.TRUE);
                                return;
                            default:
                                return;
                        }
                    case 1:
                        if (intent.getAction() == null) {
                            return;
                        }
                        r5.v.e().a(y5.c.f36501a, "Received " + intent.getAction());
                        String action3 = intent.getAction();
                        if (action3 != null) {
                            int iHashCode2 = action3.hashCode();
                            if (iHashCode2 == -1980154005) {
                                if (action3.equals("android.intent.action.BATTERY_OKAY")) {
                                    aVar.b(Boolean.TRUE);
                                    return;
                                }
                                return;
                            } else {
                                if (iHashCode2 == 490310653 && action3.equals("android.intent.action.BATTERY_LOW")) {
                                    aVar.b(Boolean.FALSE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    default:
                        if (intent.getAction() == null) {
                            return;
                        }
                        r5.v.e().a(y5.i.f36512a, "Received " + intent.getAction());
                        String action4 = intent.getAction();
                        if (action4 != null) {
                            int iHashCode3 = action4.hashCode();
                            if (iHashCode3 == -1181163412) {
                                if (action4.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    aVar.b(Boolean.FALSE);
                                    return;
                                }
                                return;
                            } else {
                                if (iHashCode3 == -730838620 && action4.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                    aVar.b(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                }
            case 9:
                ru0 ru0Var = (ru0) this.f10216b;
                synchronized (ru0Var) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : ((WeakHashMap) ru0Var.f12522e).entrySet()) {
                            if (((IntentFilter) entry.getValue()).hasAction(intent.getAction())) {
                                arrayList.add((BroadcastReceiver) entry.getKey());
                            }
                        }
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            ((BroadcastReceiver) arrayList.get(i4)).onReceive(context, intent);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                z7.d0 d0Var = (z7.d0) this.f10216b;
                if (Objects.equals(intent.getAction(), "android.intent.action.USER_PRESENT")) {
                    d0Var.f36982e = true;
                    return;
                } else {
                    if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                        d0Var.f36982e = false;
                        return;
                    }
                    return;
                }
        }
    }

    public lg() {
        this.f10215a = 4;
        this.f10216b = sv0.f12945d;
    }

    public /* synthetic */ lg(mr mrVar, aq0 aq0Var) {
        this.f10215a = 2;
        this.f10216b = aq0Var;
    }

    public lg(x9.j1 j1Var) {
        this.f10215a = 7;
        this.f10216b = j1Var;
    }
}
