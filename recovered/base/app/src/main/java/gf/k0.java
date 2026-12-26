package gf;

import cf.ca;
import cf.n5;
import cf.wa;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f22523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ File f22525e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(z zVar, String str, File file, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22521a = i4;
        this.f22523c = zVar;
        this.f22524d = str;
        this.f22525e = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22521a) {
            case 0:
                return new k0(this.f22523c, this.f22524d, this.f22525e, cVar, 0);
            default:
                return new k0(this.f22523c, this.f22524d, this.f22525e, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22521a) {
            case 0:
                break;
        }
        return ((k0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f22521a;
        vf.r rVar = vf.r.f34459a;
        File file = this.f22525e;
        String str = this.f22524d;
        z zVar = this.f22523c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f22522b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                wa waVar = zVar.f22871g;
                this.f22522b = 1;
                waVar.getClass();
                bh.e eVar = ug.p0.f33590a;
                return ug.e0.P(bh.d.f2868b, new ca(waVar, str, file, null), this) == aVar ? aVar : rVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f22522b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                wa waVar2 = zVar.f22871g;
                this.f22522b = 1;
                waVar2.getClass();
                bh.e eVar2 = ug.p0.f33590a;
                return ug.e0.P(bh.d.f2868b, new ca(waVar2, str, file, null), this) == aVar2 ? aVar2 : rVar;
        }
    }
}
