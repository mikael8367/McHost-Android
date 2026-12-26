package h8;

import com.google.android.gms.internal.ads.aa0;
import com.google.android.gms.internal.ads.b70;
import com.google.android.gms.internal.ads.bs;
import com.google.android.gms.internal.ads.bs0;
import com.google.android.gms.internal.ads.cs0;
import com.google.android.gms.internal.ads.d60;
import com.google.android.gms.internal.ads.es0;
import com.google.android.gms.internal.ads.fj;
import com.google.android.gms.internal.ads.fx;
import com.google.android.gms.internal.ads.jy;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.mt1;
import com.google.android.gms.internal.ads.nn1;
import com.google.android.gms.internal.ads.nt1;
import com.google.android.gms.internal.ads.yl;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mt1 f23173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g8.e f23174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d60 f23175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f23176d;

    public l(mt1 mt1Var, g8.e eVar, d60 d60Var, mt1 mt1Var2) {
        this.f23173a = mt1Var;
        this.f23174b = eVar;
        this.f23175c = d60Var;
        this.f23176d = mt1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        es0 es0Var = (es0) this.f23173a.zzb();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        bs bsVar = new bs(15, jyVar, ((fx) this.f23174b.f22132b).a());
        b70 b70VarB = this.f23175c.b();
        aa0 aa0Var = (aa0) this.f23176d.zzb();
        fj fjVarH = es0Var.a(b70VarB.j(), cs0.GENERATE_SIGNALS).h(bsVar);
        long jIntValue = ((Integer) v7.r.f34166e.f34169c.a(yl.Q6)).intValue();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bs0 bs0VarQ = fjVarH.p(jIntValue).q();
        bs0VarQ.a(new ka1(0, bs0VarQ, new q5.j(aa0Var, 18)), jyVar);
        return bs0VarQ;
    }
}
