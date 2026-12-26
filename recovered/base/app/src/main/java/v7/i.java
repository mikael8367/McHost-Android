package v7;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.fp;
import com.google.android.gms.internal.ads.is;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f34108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e3 f34109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f34110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ is f34111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f34112f;

    public i(n nVar, Context context, e3 e3Var, String str, is isVar) {
        this.f34108b = context;
        this.f34109c = e3Var;
        this.f34110d = str;
        this.f34111e = isVar;
        Objects.requireNonNull(nVar);
        this.f34112f = nVar;
    }

    @Override // v7.o
    public final Object a() {
        n.G(this.f34108b, "interstitial");
        return new q2();
    }

    @Override // v7.o
    public final /* synthetic */ Object b() {
        return ((fp) this.f34112f.f34143a).s(this.f34108b, this.f34109c, this.f34110d, this.f34111e, 2);
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.o0(new e9.b(this.f34108b), this.f34109c, this.f34110d, this.f34111e, ModuleDescriptor.MODULE_VERSION);
    }
}
