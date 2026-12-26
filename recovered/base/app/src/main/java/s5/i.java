package s5;

import cf.n5;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends cg.i implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Throwable f32005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f32006c;

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        i iVar = new i(4, (ag.c) obj4);
        iVar.f32005b = (Throwable) obj2;
        iVar.f32006c = jLongValue;
        return iVar.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f32004a;
        if (i4 == 0) {
            n5.y(obj);
            Throwable th2 = this.f32005b;
            long j = this.f32006c;
            r5.v.e().d(j.f32007a, "Cannot check for unfinished work", th2);
            long jMin = Math.min(j * ((long) 30000), j.f32008b);
            this.f32004a = 1;
            if (e0.n(jMin, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return Boolean.TRUE;
    }
}
