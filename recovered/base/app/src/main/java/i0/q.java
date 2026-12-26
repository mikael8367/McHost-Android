package i0;

import cf.n5;
import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.api.internal.j f23587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f23588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t.h f23589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(com.google.android.gms.common.api.internal.j jVar, float f10, t.h hVar, ag.c cVar) {
        super(2, cVar);
        this.f23587b = jVar;
        this.f23588c = f10;
        this.f23589d = hVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new q(this.f23587b, this.f23588c, this.f23589d, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f23586a;
        if (i4 == 0) {
            n5.y(obj);
            t.b bVar = (t.b) this.f23587b.f6009c;
            Float f10 = new Float(this.f23588c);
            this.f23586a = 1;
            if (t.b.c(bVar, f10, this.f23589d, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }
}
