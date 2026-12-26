package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z9 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f5421c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z9(File file, ag.c cVar, int i4) {
        super(2, cVar);
        this.f5419a = i4;
        this.f5421c = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f5419a) {
            case 0:
                z9 z9Var = new z9(this.f5421c, cVar, 0);
                z9Var.f5420b = obj;
                return z9Var;
            default:
                z9 z9Var2 = new z9(this.f5421c, cVar, 1);
                z9Var2.f5420b = obj;
                return z9Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f5419a) {
            case 0:
                break;
        }
        return ((z9) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        Object objI2;
        int i4 = this.f5419a;
        File file = this.f5421c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                try {
                    objI = new Long(Long.parseLong(sg.k.V0(hg.l.A(file)).toString()));
                    break;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                return objI instanceof vf.h ? new Long(0L) : objI;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                try {
                    objI2 = Boolean.valueOf(hj.f(file));
                    break;
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                return objI2 instanceof vf.h ? Boolean.FALSE : objI2;
        }
    }
}
