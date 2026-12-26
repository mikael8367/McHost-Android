package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.y;
import b6.l;
import b6.m;
import java.util.LinkedHashMap;
import java.util.Map;
import r5.v;
import u5.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f1785d = v.g("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f1786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1787c;

    public final void a() {
        this.f1787c = true;
        v.e().a(f1785d, "All commands completed in dispatcher");
        String str = l.f2156a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (m.f2157a) {
            linkedHashMap.putAll(m.f2158b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                v.e().h(l.f2156a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.y, android.app.Service
    public final void onCreate() {
        super.onCreate();
        h hVar = new h(this);
        this.f1786b = hVar;
        if (hVar.E != null) {
            v.e().c(h.G, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            hVar.E = this;
        }
        this.f1787c = false;
    }

    @Override // androidx.lifecycle.y, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f1787c = true;
        h hVar = this.f1786b;
        hVar.getClass();
        v.e().a(h.G, "Destroying SystemAlarmDispatcher");
        hVar.f33256d.f(hVar);
        hVar.E = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i10) {
        super.onStartCommand(intent, i4, i10);
        if (this.f1787c) {
            v.e().f(f1785d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            h hVar = this.f1786b;
            hVar.getClass();
            v vVarE = v.e();
            String str = h.G;
            vVarE.a(str, "Destroying SystemAlarmDispatcher");
            hVar.f33256d.f(hVar);
            hVar.E = null;
            h hVar2 = new h(this);
            this.f1786b = hVar2;
            if (hVar2.E != null) {
                v.e().c(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                hVar2.E = this;
            }
            this.f1787c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f1786b.a(intent, i10);
        return 3;
    }
}
