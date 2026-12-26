package gf;

import android.content.Context;
import cf.kj;
import cf.n5;
import cf.p4;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f22369c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(i iVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22367a = i4;
        this.f22369c = iVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22367a) {
            case 0:
                return new d(this.f22369c, cVar, 0);
            default:
                return new d(this.f22369c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22367a) {
            case 0:
                break;
        }
        return ((d) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f22367a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22368b;
                i iVar = this.f22369c;
                if (i4 == 0) {
                    n5.y(obj);
                    kj kjVar = iVar.f22458a;
                    String str = iVar.f22461d;
                    this.f22368b = 1;
                    obj = kjVar.f4173a.m(str, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                xe.g gVar = (xe.g) obj;
                if (gVar != null) {
                    iVar.f22471o = gVar;
                    iVar.f22469m.j(gVar.f35955b);
                    p4 p4Var = iVar.f22459b;
                    Context context = iVar.f22460c;
                    p4Var.getClass();
                    File fileW = p4.w(context, gVar);
                    xg.h1 h1Var = iVar.f22467k;
                    h1Var.getClass();
                    h1Var.k(null, fileW);
                    xg.h1 h1Var2 = iVar.f22466i;
                    h1Var2.getClass();
                    h1Var2.k(null, fileW);
                    iVar.d(true);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22368b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f22368b = 1;
                    if (ug.e0.n(150L, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                i.a(this.f22369c);
                return vf.r.f34459a;
        }
    }
}
