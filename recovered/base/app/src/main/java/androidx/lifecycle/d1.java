package androidx.lifecycle;

import cf.jg;
import cf.rc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class d1 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d1 f1441a;

    @Override // androidx.lifecycle.c1
    public z0 create(Class modelClass) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        return jg.k(modelClass);
    }

    @Override // androidx.lifecycle.c1
    public z0 create(Class modelClass, l4.c extras) {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        kotlin.jvm.internal.m.f(extras, "extras");
        return create(modelClass);
    }

    @Override // androidx.lifecycle.c1
    public final z0 create(qg.c cVar, l4.c cVar2) {
        return create(rc.o(cVar), cVar2);
    }
}
