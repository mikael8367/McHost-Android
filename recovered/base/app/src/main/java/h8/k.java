package h8;

import com.google.android.gms.internal.ads.jy;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.mt1;
import com.google.android.gms.internal.ads.nn1;
import com.google.android.gms.internal.ads.nt1;
import com.google.android.gms.internal.ads.s90;
import com.google.android.gms.internal.ads.xe0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f23172b;

    public /* synthetic */ k(mt1 mt1Var, int i4) {
        this.f23171a = i4;
        this.f23172b = mt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f23171a) {
            case 0:
                w wVar = (w) this.f23172b.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new s90(wVar, jyVar);
            default:
                return new v((xe0) this.f23172b.zzb());
        }
    }
}
