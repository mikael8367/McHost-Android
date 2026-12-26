package r4;

import androidx.lifecycle.c1;
import androidx.lifecycle.e1;
import androidx.lifecycle.r0;
import androidx.lifecycle.t0;
import androidx.lifecycle.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends e1 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f5.f f31327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.p f31328b;

    @Override // androidx.lifecycle.e1
    public final void a(z0 z0Var) {
        f5.f fVar = this.f31327a;
        if (fVar != null) {
            androidx.lifecycle.p pVar = this.f31328b;
            kotlin.jvm.internal.m.c(pVar);
            t0.a(z0Var, fVar, pVar);
        }
    }

    @Override // androidx.lifecycle.c1
    public final z0 create(Class modelClass, l4.c extras) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        kotlin.jvm.internal.m.f(extras, "extras");
        String str = (String) extras.a(n4.d.f28393a);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        f5.f fVar = this.f31327a;
        if (fVar == null) {
            return new i(t0.d(extras));
        }
        kotlin.jvm.internal.m.c(fVar);
        androidx.lifecycle.p pVar = this.f31328b;
        kotlin.jvm.internal.m.c(pVar);
        r0 r0VarB = t0.b(fVar, pVar, str, null);
        i iVar = new i(r0VarB.f1498b);
        iVar.addCloseable("androidx.lifecycle.savedstate.vm.tag", r0VarB);
        return iVar;
    }

    @Override // androidx.lifecycle.c1
    public final z0 create(Class modelClass) {
        androidx.lifecycle.p pVar = this.f31328b;
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (pVar != null) {
            f5.f fVar = this.f31327a;
            kotlin.jvm.internal.m.c(fVar);
            kotlin.jvm.internal.m.c(pVar);
            r0 r0VarB = t0.b(fVar, pVar, canonicalName, null);
            i iVar = new i(r0VarB.f1498b);
            iVar.addCloseable("androidx.lifecycle.savedstate.vm.tag", r0VarB);
            return iVar;
        }
        throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
