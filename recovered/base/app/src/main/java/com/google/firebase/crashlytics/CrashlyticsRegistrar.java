package com.google.firebase.crashlytics;

import android.util.Log;
import bb.k;
import bb.u;
import cf.l3;
import com.google.firebase.components.ComponentRegistrar;
import ed.d;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import ra.e;
import xa.a;
import xa.b;
import xa.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f18349d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f18350a = new u(a.class, ExecutorService.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f18351b = new u(b.class, ExecutorService.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f18352c = new u(c.class, ExecutorService.class);

    static {
        d dVar = d.f20874a;
        Map map = ed.c.f20873b;
        if (map.containsKey(dVar)) {
            Log.d("FirebaseSessions", "Dependency " + dVar + " already added.");
            return;
        }
        map.put(dVar, new ed.a(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + dVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        bb.a aVarB = bb.b.b(db.b.class);
        aVarB.f2227a = "fire-cls";
        aVarB.a(k.c(e.class));
        aVarB.a(k.c(cc.d.class));
        aVarB.a(new k(this.f18350a, 1, 0));
        aVarB.a(new k(this.f18351b, 1, 0));
        aVarB.a(new k(this.f18352c, 1, 0));
        aVarB.a(new k(0, 2, eb.b.class));
        aVarB.a(new k(0, 2, va.b.class));
        aVarB.a(new k(0, 2, bd.a.class));
        aVarB.C = new b7.b(this, 4);
        aVarB.c(2);
        return Arrays.asList(aVarB.b(), l3.s("fire-cls", "20.1.1"));
    }
}
