package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sa0 implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12751a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12755e;

    public /* synthetic */ sa0(v90 v90Var, w30 w30Var, wt0 wt0Var, ji0 ji0Var) {
        this.f12752b = v90Var;
        this.f12754d = w30Var;
        this.f12753c = wt0Var;
        this.f12755e = ji0Var;
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        int i4 = this.f12751a;
        Object obj2 = this.f12754d;
        Object obj3 = this.f12753c;
        Object obj4 = this.f12755e;
        Object obj5 = this.f12752b;
        switch (i4) {
            case 0:
                ta0 ta0Var = (ta0) ((WeakReference) obj5).get();
                String str = (String) map.get("u");
                if (ta0Var != null && !TextUtils.isEmpty(str)) {
                    ((wt0) obj3).b(str, (xc.c) obj2, (qs0) obj4, ta0Var.Z);
                    break;
                }
                break;
            case 1:
                Object obj6 = ((WeakReference) obj5).get();
                if (obj6 != null) {
                    ((tp) obj2).e(obj6, map);
                } else {
                    ((kd0) obj4).c((String) obj3, this);
                }
                break;
            default:
                u00 u00Var = (u00) obj;
                sp.b(map, (v90) obj5);
                String str2 = (String) map.get("u");
                if (str2 != null) {
                    w30 w30Var = (w30) obj2;
                    ListenableFuture listenableFutureA = sp.a(u00Var, str2);
                    hx hxVar = new hx(u00Var, w30Var, (wt0) obj3, (ji0) obj4, 23);
                    listenableFutureA.a(new ka1(0, listenableFutureA, hxVar), ky.f9963a);
                } else {
                    int i10 = z7.z.f37050b;
                    a8.m.f("URL missing from click GMSG.");
                }
                break;
        }
    }

    public /* synthetic */ sa0(ta0 ta0Var, wt0 wt0Var, xc.c cVar, qs0 qs0Var) {
        this.f12752b = new WeakReference(ta0Var);
        this.f12753c = wt0Var;
        this.f12754d = cVar;
        this.f12755e = qs0Var;
    }

    public /* synthetic */ sa0(kd0 kd0Var, WeakReference weakReference, String str, tp tpVar) {
        this.f12755e = kd0Var;
        this.f12752b = weakReference;
        this.f12753c = str;
        this.f12754d = tpVar;
    }
}
