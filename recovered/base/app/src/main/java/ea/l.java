package ea;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.ky;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s1.h0;
import u.r0;
import ug.c0;
import v7.d2;
import x9.h1;
import x9.h3;
import x9.j1;
import x9.r1;
import x9.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l implements a, r0, r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f20791a;

    public l(n6.a aVar) {
        this.f20791a = aVar;
    }

    @Override // ea.a
    public void C(Bundle bundle) {
        ((n6.a) this.f20791a).C(bundle);
    }

    @Override // x9.r1
    public kj.d b() {
        throw null;
    }

    @Override // x9.r1
    public t0 c() {
        throw null;
    }

    @Override // x9.r1
    public b9.a f() {
        throw null;
    }

    @Override // x9.r1
    public h1 h() {
        throw null;
    }

    @Override // x9.r1
    public Context i() {
        throw null;
    }

    public void j(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && str2.contains(",")) {
            StringBuilder sb2 = new StringBuilder(str2.length() + 108);
            sb2.append("Value ");
            sb2.append(str2);
            sb2.append(" contains invalid character ',' (comma). The server will parse it as a list of comma-separated values.");
            a8.m.f(sb2.toString());
        }
        ((d2) this.f20791a).f34040e.putString(str, str2);
    }

    public l k(Bundle bundle) {
        d2 d2Var = (d2) this.f20791a;
        d2Var.f34037b.putBundle(AdMobAdapter.class.getName(), bundle);
        if (AdMobAdapter.class.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
            d2Var.f34039d.remove("B3EEABB8EE11C2BE770B684D95219ECB");
        }
        return q();
    }

    public abstract void l(w.m mVar, c0 c0Var);

    public abstract void m(ic.v vVar);

    public void n(h0 h0Var, float f10, long j) {
        f1.b bVar = h0Var.f31833a;
        com.google.android.gms.common.api.internal.j jVar = (com.google.android.gms.common.api.internal.j) this.f20791a;
        boolean z2 = jVar.f6007a;
        float fA = Float.isNaN(f10) ? i0.j.a(h0Var, z2, bVar.f()) : h0Var.W(f10);
        float fFloatValue = ((Number) ((t.b) jVar.f6009c).d()).floatValue();
        if (fFloatValue > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            long jC = d1.u.c(fFloatValue, j);
            if (!z2) {
                f1.d.z(h0Var, jC, fA, 0L, 124);
                return;
            }
            float fD = c1.f.d(bVar.f());
            float fB = c1.f.b(bVar.f());
            com.google.android.gms.internal.p000firebaseauthapi.f fVar = bVar.f21508b;
            long jI = fVar.i();
            fVar.h().g();
            ((com.google.android.gms.internal.p000firebaseauthapi.f) ((r8.i) fVar.f16406b).f31512a).h().n(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fD, fB, 1);
            f1.d.z(h0Var, jC, fA, 0L, 124);
            fVar.h().q();
            fVar.m(jI);
        }
    }

    public abstract String o();

    public abstract void p(w.m mVar);

    public abstract l q();

    @Override // ea.a
    public void r(Bundle bundle) {
        ((n6.a) this.f20791a).r(bundle);
    }

    public void s(String str) {
        w8.z.i(str, "Content URL must be non-null.");
        w8.z.f(str, "Content URL must be non-empty.");
        int length = str.length();
        Object[] objArr = {512, Integer.valueOf(str.length())};
        if (!(length <= 512)) {
            throw new IllegalArgumentException(String.format("Content URL must not exceed %d in length.  Provided length was %d.", objArr));
        }
        ((d2) this.f20791a).f34042g = str;
    }

    @Override // ea.a
    public void t(Bundle bundle) {
        ((n6.a) this.f20791a).t(bundle);
    }

    public void u(List list) {
        if (list == null) {
            a8.m.f("neighboring content URLs list should not be null");
            return;
        }
        ArrayList arrayList = ((d2) this.f20791a).f34043h;
        arrayList.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (TextUtils.isEmpty(str)) {
                a8.m.f("neighboring content URL should not be null or empty");
            } else {
                arrayList.add(str);
            }
        }
    }

    public abstract void v();

    public ListenableFuture w() {
        return ky.f9963a.k((h3) this.f20791a);
    }

    public void x() {
        h1 h1Var = ((j1) this.f20791a).C;
        j1.l(h1Var);
        h1Var.x();
    }

    public l(int i4) {
        switch (i4) {
            case 5:
                this.f20791a = new h3(this, 6);
                break;
            default:
                d2 d2Var = new d2();
                this.f20791a = d2Var;
                d2Var.f34039d.add("B3EEABB8EE11C2BE770B684D95219ECB");
                break;
        }
    }

    public l(j1 j1Var) {
        w8.z.h(j1Var);
        this.f20791a = j1Var;
    }

    public l(l0.t0 t0Var, boolean z2) {
        com.google.android.gms.common.api.internal.j jVar = new com.google.android.gms.common.api.internal.j();
        jVar.f6007a = z2;
        jVar.f6008b = t0Var;
        jVar.f6009c = t.c.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        jVar.f6010d = new ArrayList();
        this.f20791a = jVar;
    }
}
