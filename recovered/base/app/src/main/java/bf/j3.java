package bf;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p3 f2510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f2513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(p3 p3Var, long j, String str, kg.a aVar, ag.c cVar) {
        super(2, cVar);
        this.f2510a = p3Var;
        this.f2511b = j;
        this.f2512c = str;
        this.f2513d = aVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new j3(this.f2510a, this.f2511b, this.f2512c, this.f2513d, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        j3 j3Var = (j3) create((ug.c0) obj, (ag.c) obj2);
        vf.r rVar = vf.r.f34459a;
        j3Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        p3 p3Var = this.f2510a;
        if (p3Var.f2663q == this.f2511b) {
            p3Var.f2648a.f2367b.getClass();
            if (kotlin.jvm.internal.m.a(q0.d(), this.f2512c)) {
                this.f2513d.invoke();
            }
        }
        return vf.r.f34459a;
    }
}
