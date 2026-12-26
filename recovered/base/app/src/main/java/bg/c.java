package bg;

import ag.h;
import cf.n5;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.e f2848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ag.c f2849c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ag.c cVar, h hVar, kg.e eVar, ag.c cVar2) {
        super(cVar, hVar);
        this.f2848b = eVar;
        this.f2849c = cVar2;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f2847a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f2847a = 2;
            n5.y(obj);
            return obj;
        }
        this.f2847a = 1;
        n5.y(obj);
        kg.e eVar = this.f2848b;
        m.d(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        f0.c(2, eVar);
        return eVar.invoke(this.f2849c, this);
    }
}
