package androidx.room;

import android.content.Intent;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f1639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f1640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m1 f1641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReentrantLock f1643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final af.w0 f1644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f1645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Intent f1646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f1647i;
    public final Object j;

    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.room.g] */
    public j(m0 m0Var, HashMap map, HashMap map2, String... strArr) {
        this.f1639a = m0Var;
        this.f1640b = strArr;
        m1 m1Var = new m1(m0Var, map, map2, strArr, m0Var.getUseTempTrackingTable$room_runtime(), new h(1, this, j.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, 0));
        this.f1641c = m1Var;
        this.f1642d = new LinkedHashMap();
        this.f1643e = new ReentrantLock();
        this.f1644f = new af.w0(this);
        final int i4 = 0;
        this.f1645g = new kg.a(this) { // from class: androidx.room.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f1617b;

            {
                this.f1617b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        this.f1617b.getClass();
                        return vf.r.f34459a;
                    default:
                        j jVar = this.f1617b;
                        return Boolean.valueOf(!jVar.f1639a.inCompatibilityMode() || jVar.f1639a.isOpenInternal$room_runtime());
                }
            }
        };
        kotlin.jvm.internal.m.e(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(...)");
        this.j = new Object();
        final int i10 = 1;
        m1Var.f1700k = new kg.a(this) { // from class: androidx.room.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f1617b;

            {
                this.f1617b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        this.f1617b.getClass();
                        return vf.r.f34459a;
                    default:
                        j jVar = this.f1617b;
                        return Boolean.valueOf(!jVar.f1639a.inCompatibilityMode() || jVar.f1639a.isOpenInternal$room_runtime());
                }
            }
        };
    }

    public final Object a(cg.i iVar) throws Throwable {
        Object objF = this.f1641c.f(iVar);
        return objF == bg.a.f2840a ? objF : vf.r.f34459a;
    }
}
