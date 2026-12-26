package df;

import cf.n5;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l4 f19868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe.g f19870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f19871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ File f19872f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(l4 l4Var, boolean z2, xe.g gVar, kotlin.jvm.internal.c0 c0Var, File file, ag.c cVar) {
        super(2, cVar);
        this.f19868b = l4Var;
        this.f19869c = z2;
        this.f19870d = gVar;
        this.f19871e = c0Var;
        this.f19872f = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        f4 f4Var = new f4(this.f19868b, this.f19869c, this.f19870d, this.f19871e, this.f19872f, cVar);
        f4Var.f19867a = obj;
        return f4Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f4) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        this.f19868b.C = null;
        this.f19868b.G.j(null);
        if (this.f19869c) {
            xg.h1 h1Var = this.f19868b.A;
            b1 b1Var = new b1(this.f19870d.f35954a, c1.f19781a);
            h1Var.getClass();
            h1Var.k(null, b1Var);
        }
        ug.b2 b2Var = this.f19868b.f20007e;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        l4 l4Var = this.f19868b;
        l4Var.f20007e = null;
        u3 u3Var = (u3) this.f19871e.f26126a;
        if (u3Var != null) {
            l4Var.P(u3Var);
        }
        try {
            cf.g1.q(this.f19872f);
            objI = vf.r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return new vf.i(objI);
    }
}
