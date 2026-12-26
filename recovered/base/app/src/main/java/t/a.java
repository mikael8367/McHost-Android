package t;

import cf.n5;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends cg.i implements kg.c {
    public final /* synthetic */ long C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f32316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.x f32317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f32319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f32320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f32321f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Object obj, r0 r0Var, long j, ag.c cVar) {
        super(1, cVar);
        this.f32319d = bVar;
        this.f32320e = obj;
        this.f32321f = r0Var;
        this.C = j;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new a(this.f32319d, this.f32320e, this.f32321f, this.C, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((a) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        i iVar;
        kotlin.jvm.internal.x xVar;
        r0 r0Var = this.f32321f;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f32318c;
        int i10 = 1;
        b bVar = this.f32319d;
        try {
            if (i4 == 0) {
                n5.y(obj);
                bVar.f32329c.f32390c = (n) bVar.f32327a.f32354a.invoke(this.f32320e);
                bVar.f32331e.setValue(r0Var.f32451d);
                bVar.f32330d.setValue(Boolean.TRUE);
                i iVar2 = bVar.f32329c;
                i iVar3 = new i(iVar2.f32388a, iVar2.f32389b.getValue(), c.g(iVar2.f32390c), iVar2.f32391d, Long.MIN_VALUE, iVar2.f32393f);
                kotlin.jvm.internal.x xVar2 = new kotlin.jvm.internal.x();
                long j = this.C;
                b1.e eVar = new b1.e(12, bVar, iVar3, xVar2);
                this.f32316a = iVar3;
                this.f32317b = xVar2;
                this.f32318c = 1;
                if (c.d(iVar3, r0Var, j, eVar, this) == aVar) {
                    return aVar;
                }
                iVar = iVar3;
                xVar = xVar2;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xVar = this.f32317b;
                iVar = this.f32316a;
                n5.y(obj);
            }
            if (!xVar.f26132a) {
                i10 = 2;
            }
            b.b(bVar);
            return new a8.g(iVar, i10, 19);
        } catch (CancellationException e10) {
            b.b(bVar);
            throw e10;
        }
    }
}
