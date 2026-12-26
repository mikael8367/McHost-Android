package gf;

import android.content.Context;
import cf.n5;
import cf.p4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f22679b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(z zVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22678a = i4;
        this.f22679b = zVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22678a) {
            case 0:
                return new o0(this.f22679b, cVar, 0);
            default:
                return new o0(this.f22679b, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22678a) {
            case 0:
                o0 o0Var = (o0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                o0Var.invokeSuspend(rVar);
                return rVar;
            default:
                o0 o0Var2 = (o0) create((List) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                o0Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f22678a;
        vf.r rVar = vf.r.f34459a;
        z zVar = this.f22679b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                xg.h1 h1Var = zVar.f22886w;
                p4 p4Var = zVar.f22866b;
                Context context = zVar.f22874k;
                p4Var.getClass();
                List listA = p4.A(context);
                h1Var.getClass();
                h1Var.k(null, listA);
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                xg.h1 h1Var2 = zVar.f22876m;
                Boolean bool = Boolean.TRUE;
                h1Var2.getClass();
                h1Var2.k(null, bool);
                break;
        }
        return rVar;
    }
}
