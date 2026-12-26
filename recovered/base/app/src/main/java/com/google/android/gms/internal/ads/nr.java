package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Handler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10977e;

    public /* synthetic */ nr(qr qrVar, ArrayList arrayList, long j, pr prVar, fr frVar) {
        this.f10974b = qrVar;
        this.f10975c = arrayList;
        this.f10973a = j;
        this.f10976d = prVar;
        this.f10977e = frVar;
    }

    public void a(s5.h token) {
        Runnable runnable;
        kotlin.jvm.internal.m.f(token, "token");
        synchronized (this.f10976d) {
            runnable = (Runnable) ((LinkedHashMap) this.f10977e).remove(token);
        }
        if (runnable != null) {
            ((Handler) ((n6.d) this.f10974b).f28400a).removeCallbacks(runnable);
        }
    }

    public void b(s5.h token) {
        kotlin.jvm.internal.m.f(token, "token");
        pc.b bVar = new pc.b(7, this, token);
        synchronized (this.f10976d) {
        }
        n6.d dVar = (n6.d) this.f10974b;
        ((Handler) dVar.f28400a).postDelayed(bVar, this.f10973a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009c  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5 A[RETURN] */
    public boolean c(long j, com.google.android.gms.internal.measurement.o9 o9Var) {
        com.google.android.gms.internal.measurement.w9 w9Var;
        if (((ArrayList) this.f10976d) == null) {
            this.f10976d = new ArrayList();
        }
        if (((ArrayList) this.f10975c) == null) {
            this.f10975c = new ArrayList();
        }
        if (((ArrayList) this.f10976d).isEmpty() || ((((com.google.android.gms.internal.measurement.o9) ((ArrayList) this.f10976d).get(0)).A() / 1000) / 60) / 60 == ((o9Var.A() / 1000) / 60) / 60) {
            long jM = this.f10973a + ((long) o9Var.m());
            x9.z3 z3Var = (x9.z3) this.f10977e;
            if (!z3Var.e0().K(null, x9.e0.Y0)) {
                z3Var.e0();
                if (jM < Math.max(0, ((Integer) x9.e0.j.a(null)).intValue())) {
                    this.f10973a = jM;
                    ((ArrayList) this.f10976d).add(o9Var);
                    ((ArrayList) this.f10975c).add(Long.valueOf(j));
                    w9Var = (com.google.android.gms.internal.measurement.w9) this.f10974b;
                    if (((ArrayList) this.f10976d).size() < Math.max(1, z3Var.e0().H(w9Var != null ? w9Var.t() : null, x9.e0.f35476k))) {
                        return true;
                    }
                }
            } else if (((ArrayList) this.f10976d).isEmpty()) {
                this.f10973a = jM;
                ((ArrayList) this.f10976d).add(o9Var);
                ((ArrayList) this.f10975c).add(Long.valueOf(j));
                w9Var = (com.google.android.gms.internal.measurement.w9) this.f10974b;
                if (((ArrayList) this.f10976d).size() < Math.max(1, z3Var.e0().H(w9Var != null ? w9Var.t() : null, x9.e0.f35476k))) {
                    return true;
                }
            } else {
                z3Var.e0();
                if (jM < Math.max(0, ((Integer) x9.e0.j.a(null)).intValue())) {
                    this.f10973a = jM;
                    ((ArrayList) this.f10976d).add(o9Var);
                    ((ArrayList) this.f10975c).add(Long.valueOf(j));
                    w9Var = (com.google.android.gms.internal.measurement.w9) this.f10974b;
                    if (((ArrayList) this.f10976d).size() < Math.max(1, z3Var.e0().H(w9Var != null ? w9Var.t() : null, x9.e0.f35476k))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void d() {
        x9.a1 a1Var = (x9.a1) this.f10977e;
        a1Var.x();
        ((x9.j1) a1Var.f20791a).G.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = a1Var.B().edit();
        editorEdit.remove((String) this.f10975c);
        editorEdit.remove((String) this.f10976d);
        editorEdit.putLong((String) this.f10974b, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public /* synthetic */ nr(x9.a1 a1Var, long j) {
        this.f10977e = a1Var;
        w8.z.e("health_monitor");
        w8.z.b(j > 0);
        this.f10974b = "health_monitor:start";
        this.f10975c = "health_monitor:count";
        this.f10976d = "health_monitor:value";
        this.f10973a = j;
    }

    public /* synthetic */ nr(x9.z3 z3Var) {
        this.f10977e = z3Var;
    }

    public nr(n6.d runnableScheduler, s1.v vVar) {
        kotlin.jvm.internal.m.f(runnableScheduler, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.f10974b = runnableScheduler;
        this.f10975c = vVar;
        this.f10973a = millis;
        this.f10976d = new Object();
        this.f10977e = new LinkedHashMap();
    }
}
