package g8;

import com.google.android.gms.internal.ads.bs;
import com.google.android.gms.internal.ads.e20;
import com.google.android.gms.internal.ads.fx;
import com.google.android.gms.internal.ads.jy;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.nn1;
import com.google.android.gms.internal.ads.nt1;
import z7.w;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nt1 f22132b;

    public /* synthetic */ e(nt1 nt1Var, int i4) {
        this.f22131a = i4;
        this.f22132b = nt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f22131a) {
            case 0:
                return new d(((e20) this.f22132b).a());
            case 1:
                return new w(((e20) this.f22132b).a());
            default:
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new bs(15, jyVar, ((fx) this.f22132b).a());
        }
    }
}
