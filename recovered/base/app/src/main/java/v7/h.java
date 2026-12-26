package v7;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.fp;
import com.google.android.gms.internal.ads.ks;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f34102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e3 f34103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f34104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ks f34105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f34106f;

    public h(n nVar, Context context, e3 e3Var, String str, ks ksVar) {
        this.f34102b = context;
        this.f34103c = e3Var;
        this.f34104d = str;
        this.f34105e = ksVar;
        Objects.requireNonNull(nVar);
        this.f34106f = nVar;
    }

    @Override // v7.o
    public final Object a() {
        n.G(this.f34102b, "app_open");
        return new q2();
    }

    @Override // v7.o
    public final /* synthetic */ Object b() {
        return ((fp) this.f34106f.f34143a).s(this.f34102b, this.f34103c, this.f34104d, this.f34105e, 4);
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.I1(new e9.b(this.f34102b), this.f34103c, this.f34104d, this.f34105e, ModuleDescriptor.MODULE_VERSION);
    }
}
