package bf;

import java.io.File;
import java.nio.file.Files;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2393c;

    public /* synthetic */ d0(int i4, Object obj, boolean z2) {
        this.f2391a = i4;
        this.f2392b = z2;
        this.f2393c = obj;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f2391a) {
            case 0:
                l0 l0Var = (l0) this.f2393c;
                l0.d0 DisposableEffect = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                l0Var.c(this.f2392b);
                return new h0(l0Var, 0);
            case 1:
                File file = (File) this.f2393c;
                File it = (File) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return Boolean.valueOf((Files.isSymbolicLink(it.toPath()) || (this.f2392b && it.equals(new File(file, "client-overrides")))) ? false : true);
            default:
                l0.t0 t0Var = (l0.t0) this.f2393c;
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                t0Var.setValue(xe.f.f35949a.g(it2, (String) t0Var.getValue(), this.f2392b));
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ d0(l0 l0Var, boolean z2) {
        this.f2391a = 0;
        this.f2393c = l0Var;
        this.f2392b = z2;
    }
}
