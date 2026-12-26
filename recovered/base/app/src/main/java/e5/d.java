package e5;

import androidx.room.m0;
import cf.n5;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f20677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f20678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.c f20680e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ag.c cVar, m0 m0Var, kg.c cVar2, boolean z2, boolean z8) {
        super(2, cVar);
        this.f20677b = m0Var;
        this.f20678c = z2;
        this.f20679d = z8;
        this.f20680e = cVar2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        boolean z2 = this.f20679d;
        return new d(cVar, this.f20677b, this.f20680e, this.f20678c, z2);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20676a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        kg.c cVar = this.f20680e;
        m0 m0Var = this.f20677b;
        boolean z2 = this.f20679d;
        boolean z8 = this.f20678c;
        g gVar = new g(null, m0Var, cVar, z2, z8);
        this.f20676a = 1;
        Object objUseConnection = m0Var.useConnection(z8, gVar, this);
        return objUseConnection == aVar ? aVar : objUseConnection;
    }
}
