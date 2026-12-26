package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f6490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f6493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f6494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f6495i;
    public final Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f6496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f6497l;

    public b70(es0 es0Var, a8.a aVar, ApplicationInfo applicationInfo, String str, ArrayList arrayList, PackageInfo packageInfo, jt1 jt1Var, z7.b0 b0Var, String str2, hx hxVar, rq0 rq0Var, d90 d90Var) {
        this.f6487a = es0Var;
        this.f6488b = aVar;
        this.f6489c = applicationInfo;
        this.f6490d = str;
        this.f6492f = arrayList;
        this.f6493g = packageInfo;
        this.f6494h = jt1Var;
        this.f6491e = str2;
        this.f6495i = hxVar;
        this.j = b0Var;
        this.f6496k = rq0Var;
        this.f6497l = d90Var;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(Object obj, u.x0 x0Var, j0.k kVar, cg.c cVar) throws Throwable {
        j0.p pVar;
        b70 b70Var;
        Throwable th2;
        Throwable th3;
        b70 b70Var2;
        Object objA;
        Object objA2;
        if (cVar instanceof j0.p) {
            pVar = (j0.p) cVar;
            int i4 = pVar.f24444d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                pVar.f24444d = i4 - Integer.MIN_VALUE;
            } else {
                pVar = new j0.p(this, cVar);
            }
        } else {
            pVar = new j0.p(this, cVar);
        }
        Object obj2 = pVar.f24442b;
        bg.a aVar = bg.a.f2840a;
        int i10 = pVar.f24444d;
        ag.c cVar2 = null;
        if (i10 == 0) {
            cf.n5.y(obj2);
            if (d().f24761a.containsKey(obj)) {
                try {
                    j0.q2 q2Var = (j0.q2) this.f6490d;
                    try {
                        b70Var = this;
                        try {
                            b5.q qVar = new b5.q(b70Var, obj, kVar, cVar2, 13);
                            pVar.f24441a = b70Var;
                            pVar.f24444d = 1;
                            try {
                                q2Var.getClass();
                                if (ug.e0.m(new af.t1(x0Var, q2Var, qVar, null), pVar) == aVar) {
                                    return aVar;
                                }
                                b70Var2 = b70Var;
                                b70Var2.h(null);
                                l0.w0 w0Var = (l0.w0) b70Var2.f6494h;
                                objA2 = b70Var2.d().a(w0Var.h());
                                if (objA2 != null) {
                                    b70Var2.g(objA2);
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                                th3 = th2;
                                b70Var2 = b70Var;
                                b70Var2.h(null);
                                l0.w0 w0Var2 = (l0.w0) b70Var2.f6494h;
                                objA = b70Var2.d().a(w0Var2.h());
                                if (objA != null) {
                                    throw th3;
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            th3 = th;
                            b70Var2 = b70Var;
                            b70Var2.h(null);
                            l0.w0 w0Var3 = (l0.w0) b70Var2.f6494h;
                            objA = b70Var2.d().a(w0Var3.h());
                            if (objA != null || Math.abs(w0Var3.h() - b70Var2.d().d(objA)) > 0.5f || !((Boolean) ((kg.c) b70Var2.f6489c).invoke(objA)).booleanValue()) {
                                throw th3;
                            }
                            b70Var2.g(objA);
                            throw th3;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        b70Var = this;
                    }
                } catch (Throwable th7) {
                    b70Var = this;
                    th2 = th7;
                }
            } else {
                g(obj);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b70Var2 = pVar.f24441a;
            try {
                cf.n5.y(obj2);
                b70Var2.h(null);
                l0.w0 w0Var4 = (l0.w0) b70Var2.f6494h;
                objA2 = b70Var2.d().a(w0Var4.h());
                if (objA2 != null && Math.abs(w0Var4.h() - b70Var2.d().d(objA2)) <= 0.5f && ((Boolean) ((kg.c) b70Var2.f6489c).invoke(objA2)).booleanValue()) {
                    b70Var2.g(objA2);
                }
            } catch (Throwable th8) {
                th3 = th8;
                b70Var2.h(null);
                l0.w0 w0Var5 = (l0.w0) b70Var2.f6494h;
                objA = b70Var2.d().a(w0Var5.h());
                if (objA != null) {
                    throw th3;
                }
                throw th3;
            }
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(u.x0 x0Var, j0.r rVar, cg.c cVar) {
        j0.n nVar;
        Throwable th2;
        b70 b70Var;
        Object objA;
        Object objA2;
        if (cVar instanceof j0.n) {
            nVar = (j0.n) cVar;
            int i4 = nVar.f24397d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                nVar.f24397d = i4 - Integer.MIN_VALUE;
            } else {
                nVar = new j0.n(this, cVar);
            }
        } else {
            nVar = new j0.n(this, cVar);
        }
        Object obj = nVar.f24395b;
        bg.a aVar = bg.a.f2840a;
        int i10 = nVar.f24397d;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b70Var = nVar.f24394a;
            try {
                cf.n5.y(obj);
                j0.y2 y2VarD = b70Var.d();
                l0.w0 w0Var = (l0.w0) b70Var.f6494h;
                objA2 = y2VarD.a(w0Var.h());
                if (objA2 != null && Math.abs(w0Var.h() - b70Var.d().d(objA2)) <= 0.5f && ((Boolean) ((kg.c) b70Var.f6489c).invoke(objA2)).booleanValue()) {
                    b70Var.g(objA2);
                }
                return vf.r.f34459a;
            } catch (Throwable th3) {
                th2 = th3;
                j0.y2 y2VarD2 = b70Var.d();
                l0.w0 w0Var2 = (l0.w0) b70Var.f6494h;
                objA = y2VarD2.a(w0Var2.h());
                if (objA != null) {
                    b70Var.g(objA);
                }
                throw th2;
            }
        }
        cf.n5.y(obj);
        try {
            j0.q2 q2Var = (j0.q2) this.f6490d;
            try {
                af.i1 i1Var = new af.i1(this, rVar, null, 11);
                nVar.f24394a = this;
                nVar.f24397d = 1;
                try {
                    q2Var.getClass();
                    if (ug.e0.m(new af.t1(x0Var, q2Var, i1Var, null), nVar) == aVar) {
                        return aVar;
                    }
                    b70Var = this;
                    j0.y2 y2VarD3 = b70Var.d();
                    l0.w0 w0Var3 = (l0.w0) b70Var.f6494h;
                    objA2 = y2VarD3.a(w0Var3.h());
                    if (objA2 != null) {
                        b70Var.g(objA2);
                    }
                    return vf.r.f34459a;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    b70Var = this;
                    j0.y2 y2VarD4 = b70Var.d();
                    l0.w0 w0Var4 = (l0.w0) b70Var.f6494h;
                    objA = y2VarD4.a(w0Var4.h());
                    if (objA != null && Math.abs(w0Var4.h() - b70Var.d().d(objA)) <= 0.5f && ((Boolean) ((kg.c) b70Var.f6489c).invoke(objA)).booleanValue()) {
                        b70Var.g(objA);
                    }
                    throw th2;
                }
            } catch (Throwable th5) {
                th2 = th5;
                b70Var = this;
                j0.y2 y2VarD5 = b70Var.d();
                l0.w0 w0Var5 = (l0.w0) b70Var.f6494h;
                objA = y2VarD5.a(w0Var5.h());
                if (objA != null) {
                    b70Var.g(objA);
                }
                throw th2;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public Object c(float f10, float f11, Object obj) {
        j0.n3 n3Var = (j0.n3) this.f6487a;
        j0.y2 y2VarD = d();
        float fD = y2VarD.d(obj);
        float fFloatValue = ((Number) ((a2.a) this.f6488b).invoke()).floatValue();
        if (fD != f10 && !Float.isNaN(fD)) {
            if (fD < f10) {
                if (f11 >= fFloatValue) {
                    Object objB = y2VarD.b(f10, true);
                    kotlin.jvm.internal.m.c(objB);
                    return objB;
                }
                Object objB2 = y2VarD.b(f10, true);
                kotlin.jvm.internal.m.c(objB2);
                if (f10 >= Math.abs(Math.abs(((Number) n3Var.invoke(Float.valueOf(Math.abs(y2VarD.d(objB2) - fD)))).floatValue()) + fD)) {
                    return objB2;
                }
            } else {
                if (f11 <= (-fFloatValue)) {
                    Object objB3 = y2VarD.b(f10, false);
                    kotlin.jvm.internal.m.c(objB3);
                    return objB3;
                }
                Object objB4 = y2VarD.b(f10, false);
                kotlin.jvm.internal.m.c(objB4);
                float fAbs = Math.abs(fD - Math.abs(((Number) n3Var.invoke(Float.valueOf(Math.abs(fD - y2VarD.d(objB4))))).floatValue()));
                if (f10 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? f10 <= fAbs : Math.abs(f10) >= fAbs) {
                    return objB4;
                }
            }
        }
        return obj;
    }

    public j0.y2 d() {
        return (j0.y2) ((l0.a1) this.f6496k).getValue();
    }

    public float e(float f10) {
        Float fValueOf;
        l0.w0 w0Var = (l0.w0) this.f6494h;
        float fH = (Float.isNaN(w0Var.h()) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : w0Var.h()) + f10;
        float fC = d().c();
        Collection collectionValues = d().f24761a.values();
        kotlin.jvm.internal.m.f(collectionValues, "<this>");
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        return cf.l3.m(fH, fC, fValueOf != null ? fValueOf.floatValue() : Float.NaN);
    }

    public float f() {
        l0.w0 w0Var = (l0.w0) this.f6494h;
        if (Float.isNaN(w0Var.h())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return w0Var.h();
    }

    public void g(Object obj) {
        ((l0.a1) this.f6492f).setValue(obj);
    }

    public void h(Object obj) {
        ((l0.a1) this.j).setValue(obj);
    }

    public bs0 i(Bundle bundle) {
        ((d90) this.f6497l).c();
        es0 es0Var = (es0) this.f6487a;
        Objects.requireNonNull(es0Var);
        ca1 ca1VarF = ((hx) this.f6495i).f(bundle, new Bundle());
        return new fj(es0Var, cs0.SIGNALS, null, es0.f7709d, Collections.EMPTY_LIST, ca1VarF).q();
    }

    public bs0 j() {
        Bundle bundle = new Bundle();
        int i4 = 0;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue()) {
            Bundle bundle2 = ((rq0) this.f6496k).f12505t;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean("ls", false);
        }
        bs0 bs0VarI = i(bundle);
        es0 es0Var = (es0) this.f6487a;
        ListenableFuture[] listenableFutureArr = {bs0VarI, (ListenableFuture) ((jt1) this.f6494h).zzb()};
        es0Var.getClass();
        List listAsList = Arrays.asList(listenableFutureArr);
        a70 a70Var = new a70(this, bs0VarI, bundle, i4);
        ab.g gVarZ = r41.Z(listAsList);
        return new fj(es0Var, cs0.REQUEST_PARCEL, null, gVarZ.f(ky.f9970h, ql.f12082f), listAsList, gVarZ.f(es0Var.f7710a, a70Var)).q();
    }

    public b70(j0.g5 g5Var, j0.n3 n3Var, a2.a aVar, kg.c cVar) {
        t.k0 k0Var = j0.j.f24244a;
        this.f6487a = n3Var;
        this.f6488b = aVar;
        this.f6489c = cVar;
        this.f6490d = new j0.q2();
        this.f6491e = new com.google.android.gms.internal.p000firebaseauthapi.j7(this);
        l0.o0 o0Var = l0.o0.f26392e;
        this.f6492f = l0.p.M(g5Var, o0Var);
        this.f6493g = l0.p.D(new j0.o(this, 3));
        l0.p.D(new j0.o(this, 2));
        this.f6494h = l0.p.J(Float.NaN);
        ze.f fVar = l0.c2.f26244a;
        new l0.d(0);
        new l0.z();
        this.f6495i = l0.p.J(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.j = l0.p.M(null, o0Var);
        this.f6496k = l0.p.M(new j0.y2(wf.u.f35061a), o0Var);
        this.f6497l = new j0.q(this);
    }
}
