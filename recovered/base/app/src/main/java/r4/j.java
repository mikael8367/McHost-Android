package r4;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.w0;
import bf.x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f31335b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(k kVar, int i4) {
        super(0);
        this.f31334a = i4;
        this.f31335b = kVar;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f31334a) {
            case 0:
                k kVar = this.f31335b;
                Context context = kVar.f31338a;
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                return new w0(applicationContext instanceof Application ? (Application) applicationContext : null, kVar, kVar.a());
            default:
                k kVar2 = this.f31335b;
                if (!kVar2.F) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                }
                androidx.lifecycle.x xVar = kVar2.D;
                if (xVar.f1519d == androidx.lifecycle.o.f1478a) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                }
                h hVar = new h();
                hVar.f31327a = kVar2.E.f21603b;
                hVar.f31328b = xVar;
                x0 x0Var = new x0(kVar2.getViewModelStore(), hVar, kVar2.getDefaultViewModelCreationExtras());
                kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.d0.a(i.class);
                String strB = fVarA.b();
                if (strB != null) {
                    return ((i) x0Var.p(fVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB))).f31333a;
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }
}
