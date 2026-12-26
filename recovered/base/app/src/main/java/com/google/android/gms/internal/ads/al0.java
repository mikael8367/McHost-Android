package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class al0 implements vi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra1 f6251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final es0 f6252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f6253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6254e;

    public /* synthetic */ al0(es0 es0Var, ra1 ra1Var, Object obj, Object obj2, int i4) {
        this.f6250a = i4;
        this.f6252c = es0Var;
        this.f6251b = ra1Var;
        this.f6254e = obj2;
        this.f6253d = obj;
    }

    public static final String c(int i4, String str) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(i4).length());
        sb2.append("Error from: ");
        sb2.append(str);
        sb2.append(", code: ");
        sb2.append(i4);
        return sb2.toString();
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [com.google.android.gms.internal.ads.uh, com.google.android.gms.internal.ads.z70] */
    @Override // com.google.android.gms.internal.ads.vi0
    public final ListenableFuture a(nq0 nq0Var, hq0 hq0Var) {
        yi0 yi0VarA;
        switch (this.f6250a) {
            case 0:
                Iterator it = hq0Var.f8764t.iterator();
                while (true) {
                    if (it.hasNext()) {
                        try {
                            yi0VarA = ((xi0) this.f6253d).a((String) it.next(), hq0Var.f8768v);
                        } catch (uq0 unused) {
                        }
                    } else {
                        yi0VarA = null;
                    }
                }
                if (yi0VarA == null) {
                    return r41.z(new bk0(3, "Unable to instantiate mediation adapter class."));
                }
                my myVar = new my();
                b1.p pVar = new b1.p();
                pVar.f1847b = yi0VarA;
                pVar.f1848c = myVar;
                pVar.f1846a = false;
                yi0VarA.f14878c.G1(pVar);
                if (hq0Var.M) {
                    Bundle bundle = ((rq0) nq0Var.f10970a.f8039b).f12490d.I;
                    Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
                    }
                    bundle2.putBoolean("render_test_ad_label", true);
                }
                es0 es0Var = this.f6252c;
                cs0 cs0Var = cs0.ADAPTER_LOAD_AD_SYN;
                Objects.requireNonNull(es0Var);
                zk0 zk0Var = new zk0(this, nq0Var, hq0Var, yi0VarA);
                ra1 ra1Var = this.f6251b;
                fj fjVar = new fj(es0Var, cs0Var, null, es0.f7709d, Collections.EMPTY_LIST, ((jy) ra1Var).I(new to0(zk0Var, 2)));
                fj fjVarA = ((es0) fjVar.f8026f).a(fjVar.q(), cs0.ADAPTER_LOAD_AD_ACK);
                fs fsVar = new fs(2, myVar);
                jy jyVar = ky.f9970h;
                fj fjVar2 = new fj((es0) fjVarA.f8026f, fjVarA.f8023c, (String) fjVarA.f8021a, (ListenableFuture) fjVarA.f8022b, (List) fjVarA.f8024d, r41.T((ListenableFuture) fjVarA.f8025e, fsVar, jyVar));
                return ((es0) fjVar2.f8026f).a(fjVar2.q(), cs0.ADAPTER_WRAP_ADAPTER).f(new zk0(this, nq0Var, hq0Var, yi0VarA)).q();
            default:
                my myVar2 = new my();
                ry0 ry0Var = new ry0(25, false);
                n8 n8Var = new n8(this, myVar2, nq0Var, hq0Var, ry0Var, 4, false);
                synchronized (ry0Var) {
                    ry0Var.f12567b = n8Var;
                }
                lq0 lq0Var = hq0Var.f8762s;
                em emVar = new em(ry0Var, lq0Var.f10302b, lq0Var.f10301a);
                cs0 cs0Var2 = cs0.CUSTOM_RENDER_SYN;
                es0 es0Var2 = this.f6252c;
                Objects.requireNonNull(es0Var2);
                bc0 bc0Var = new bc0(8, this, emVar);
                ra1 ra1Var2 = this.f6251b;
                fj fjVar3 = new fj(es0Var2, cs0Var2, null, es0.f7709d, Collections.EMPTY_LIST, ((jy) ra1Var2).I(new to0(bc0Var, 2)));
                fj fjVarA2 = ((es0) fjVar3.f8026f).a(fjVar3.q(), cs0.CUSTOM_RENDER_ACK);
                fs fsVar2 = new fs(2, myVar2);
                jy jyVar2 = ky.f9970h;
                return new fj((es0) fjVarA2.f8026f, fjVarA2.f8023c, (String) fjVarA2.f8021a, (ListenableFuture) fjVarA2.f8022b, (List) fjVarA2.f8024d, r41.T((ListenableFuture) fjVarA2.f8025e, fsVar2, jyVar2)).q();
        }
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final boolean b(nq0 nq0Var, hq0 hq0Var) {
        lq0 lq0Var;
        switch (this.f6250a) {
            case 0:
                return !hq0Var.f8764t.isEmpty();
            default:
                return (((fm) this.f6253d) == null || (lq0Var = hq0Var.f8762s) == null || lq0Var.f10301a == null) ? false : true;
        }
    }
}
