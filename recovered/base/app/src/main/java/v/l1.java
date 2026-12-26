package v;

import cf.n5;
import com.unity3d.services.UnityAdsConstants;
import lf.p3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 extends cg.i implements kg.e {
    public final /* synthetic */ kotlin.jvm.internal.b0 C;
    public final /* synthetic */ long D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o1 f33756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.b0 f33757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f33758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o1 f33761f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(o1 o1Var, kotlin.jvm.internal.b0 b0Var, long j, ag.c cVar) {
        super(2, cVar);
        this.f33761f = o1Var;
        this.C = b0Var;
        this.D = j;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        l1 l1Var = new l1(this.f33761f, this.C, this.D, cVar);
        l1Var.f33760e = obj;
        return l1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l1) create((y0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        o1 o1Var;
        kotlin.jvm.internal.b0 b0Var;
        long j;
        o1 o1Var2;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f33759d;
        r0 r0Var = r0.f33812b;
        if (i4 == 0) {
            n5.y(obj);
            y0 y0Var = (y0) this.f33760e;
            o1Var = this.f33761f;
            k1 k1Var = new k1(o1Var, new p3(29, o1Var, y0Var));
            n nVar = o1Var.f33790e;
            b0Var = this.C;
            long j10 = b0Var.f26124a;
            r0 r0Var2 = o1Var.f33787b;
            long j11 = this.D;
            float fB = r0Var2 == r0Var ? m2.p.b(j11) : m2.p.c(j11);
            if (o1Var.f33789d) {
                fB *= -1;
            }
            this.f33760e = o1Var;
            this.f33756a = o1Var;
            this.f33757b = b0Var;
            this.f33758c = j10;
            this.f33759d = 1;
            obj = ug.e0.P(nVar.f33776b, new m(fB, nVar, k1Var, null), this);
            if (obj == aVar) {
                return aVar;
            }
            j = j10;
            o1Var2 = o1Var;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.f33758c;
            b0Var = this.f33757b;
            o1Var = this.f33756a;
            o1Var2 = (o1) this.f33760e;
            n5.y(obj);
        }
        float fFloatValue = ((Number) obj).floatValue();
        if (o1Var2.f33789d) {
            fFloatValue *= -1;
        }
        b0Var.f26124a = o1Var.f33787b == r0Var ? m2.p.a(j, fFloatValue, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2) : m2.p.a(j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fFloatValue, 1);
        return vf.r.f34459a;
    }
}
