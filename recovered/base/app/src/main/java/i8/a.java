package i8;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.google.android.gms.internal.ads.e20;
import com.google.android.gms.internal.ads.k20;
import com.google.android.gms.internal.ads.mt1;
import com.google.android.gms.internal.ads.nt1;
import g8.d;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e20 f23683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k20 f23684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f23685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f23686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mt1 f23687e;

    public a(e20 e20Var, k20 k20Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3) {
        this.f23683a = e20Var;
        this.f23684b = k20Var;
        this.f23685c = mt1Var;
        this.f23686d = mt1Var2;
        this.f23687e = mt1Var3;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final n zzb() {
        Context context = (Context) this.f23683a.zzb();
        a8.a aVar = (a8.a) this.f23684b.zzb();
        PackageInfo packageInfo = (PackageInfo) this.f23685c.zzb();
        String str = (String) this.f23686d.zzb();
        d dVar = (d) this.f23687e.zzb();
        n nVar = new n();
        nVar.f34143a = context;
        nVar.f34144b = context.getPackageName();
        nVar.f34145c = aVar.f274a;
        nVar.f34146d = packageInfo;
        nVar.f34147e = str;
        nVar.f34148f = dVar;
        return nVar;
    }
}
