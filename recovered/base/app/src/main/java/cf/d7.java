package cf;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d7 extends cg.i implements kg.h {
    public final /* synthetic */ h7 C;
    public final /* synthetic */ xe.g D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ tc f3487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f3488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ long f3489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ String f3490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f3491f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(kotlin.jvm.internal.c0 c0Var, h7 h7Var, xe.g gVar, ag.c cVar) {
        super(5, cVar);
        this.f3491f = c0Var;
        this.C = h7Var;
        this.D = gVar;
    }

    @Override // kg.h
    public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        long jLongValue = ((Number) obj2).longValue();
        long jLongValue2 = ((Number) obj3).longValue();
        h7 h7Var = this.C;
        xe.g gVar = this.D;
        d7 d7Var = new d7(this.f3491f, h7Var, gVar, (ag.c) serializable);
        d7Var.f3487b = (tc) obj;
        d7Var.f3488c = jLongValue;
        d7Var.f3489d = jLongValue2;
        d7Var.f3490e = (String) obj4;
        return d7Var.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        tc tcVar = this.f3487b;
        long j = this.f3488c;
        long j10 = this.f3489d;
        String str = this.f3490e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f3486a;
        if (i4 == 0) {
            n5.y(obj);
            this.f3487b = null;
            this.f3490e = null;
            this.f3488c = j;
            this.f3489d = j10;
            this.f3486a = 1;
            if (e7.k(this.f3491f, this.C, this.D, tcVar, j, j10, str, null, this, 128) == aVar) {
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
