package cf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class hb extends cg.i implements kg.e {
    public final /* synthetic */ kotlin.jvm.internal.a0 C;
    public final /* synthetic */ long D;
    public final /* synthetic */ kotlin.jvm.internal.b0 E;
    public final /* synthetic */ kg.e F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f3882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f3883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f3884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.a0 f3885f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(kotlin.jvm.internal.x xVar, Map map, q7 q7Var, kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.a0 a0Var2, long j, kotlin.jvm.internal.b0 b0Var, kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f3882c = xVar;
        this.f3883d = map;
        this.f3884e = q7Var;
        this.f3885f = a0Var;
        this.C = a0Var2;
        this.D = j;
        this.E = b0Var;
        this.F = eVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        hb hbVar = new hb(this.f3882c, this.f3883d, this.f3884e, this.f3885f, this.C, this.D, this.E, this.F, cVar);
        hbVar.f3881b = obj;
        return hbVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((hb) create((jb) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        jb jbVar = (jb) this.f3881b;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f3880a;
        if (i4 == 0) {
            n5.y(obj);
            this.f3881b = null;
            this.f3880a = 1;
            obj = ib.e(this.f3882c, this.f3883d, this.f3884e, this.f3885f, this.C, this.D, this.E, this.F, jbVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        hk hkVar = (hk) obj;
        if (hkVar != null) {
            return hkVar.j;
        }
        return null;
    }
}
