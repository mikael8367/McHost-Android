package cf;

import java.io.File;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p9 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wa f4583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4584e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p9(wa waVar, String str, ag.c cVar, int i4) {
        super(2, cVar);
        this.f4580a = i4;
        this.f4583d = waVar;
        this.f4584e = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4580a) {
            case 0:
                p9 p9Var = new p9(this.f4583d, this.f4584e, cVar, 0);
                p9Var.f4582c = obj;
                return p9Var;
            case 1:
                p9 p9Var2 = new p9(this.f4583d, this.f4584e, cVar, 1);
                p9Var2.f4582c = obj;
                return p9Var2;
            case 2:
                p9 p9Var3 = new p9(this.f4583d, this.f4584e, cVar, 2);
                p9Var3.f4582c = obj;
                return p9Var3;
            default:
                p9 p9Var4 = new p9(this.f4583d, this.f4584e, cVar, 3);
                p9Var4.f4582c = obj;
                return p9Var4;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f4580a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((p9) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objI;
        Object objI2;
        Object objI3;
        boolean z2;
        String property;
        Long lC0;
        boolean z8;
        Object objI4;
        int i4 = this.f4580a;
        ?? r7 = 0;
        String str = this.f4584e;
        wa waVar = this.f4583d;
        boolean z10 = true;
        switch (i4) {
            case 0:
                ug.c0 c0Var = (ug.c0) this.f4582c;
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f4581b;
                if (i10 == 0) {
                    n5.y(obj);
                    kj kjVar = waVar.f5178c;
                    this.f4582c = c0Var;
                    this.f4581b = 1;
                    obj = kjVar.f4173a.m(str, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                xe.g gVar = (xe.g) obj;
                if (gVar == null) {
                    return Boolean.FALSE;
                }
                if (gVar.f35958e != xe.k.f35995a) {
                    return Boolean.FALSE;
                }
                try {
                    q qVar = q.f4643a;
                    objI = Boolean.valueOf(q.d(waVar.F(gVar)));
                    break;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                return objI instanceof vf.h ? Boolean.FALSE : objI;
            case 1:
                ug.c0 c0Var2 = (ug.c0) this.f4582c;
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f4581b;
                if (i11 == 0) {
                    n5.y(obj);
                    kj kjVar2 = waVar.f5178c;
                    this.f4582c = c0Var2;
                    this.f4581b = 1;
                    obj = kjVar2.f4173a.m(str, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                xe.g gVar2 = (xe.g) obj;
                if (gVar2 == null) {
                    return null;
                }
                try {
                    objI2 = waVar.F(gVar2);
                    break;
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                return (File) (objI2 instanceof vf.h ? 0 : objI2);
            case 2:
                ug.c0 c0Var3 = (ug.c0) this.f4582c;
                bg.a aVar3 = bg.a.f2840a;
                int i12 = this.f4581b;
                if (i12 == 0) {
                    n5.y(obj);
                    kj kjVar3 = waVar.f5178c;
                    this.f4582c = c0Var3;
                    this.f4581b = 1;
                    obj = kjVar3.f4173a.m(str, this);
                    if (obj == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                xe.g gVar3 = (xe.g) obj;
                if (gVar3 == null) {
                    return Boolean.FALSE;
                }
                if (gVar3.f35958e == xe.k.f35995a) {
                    try {
                        q qVar2 = q.f4643a;
                        File fileF = waVar.F(gVar3);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (q.d(fileF)) {
                            Properties propertiesJ = q.j(fileF);
                            long jLongValue = jCurrentTimeMillis - ((propertiesJ == null || (property = propertiesJ.getProperty("checkedAt")) == null || (lC0 = sg.r.c0(property)) == null) ? 0L : lC0.longValue());
                            z2 = !(0 <= jLongValue && jLongValue < 86400000);
                        } else {
                            z2 = false;
                        }
                        objI3 = Boolean.valueOf(z2);
                    } catch (Throwable th4) {
                        objI3 = n5.i(th4);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z11 = objI3 instanceof vf.h;
                    Object obj2 = objI3;
                    if (z11) {
                        obj2 = bool;
                    }
                    z8 = ((Boolean) obj2).booleanValue();
                    break;
                }
                return Boolean.valueOf(z8);
            default:
                ug.c0 c0Var4 = (ug.c0) this.f4582c;
                bg.a aVar4 = bg.a.f2840a;
                int i13 = this.f4581b;
                if (i13 == 0) {
                    n5.y(obj);
                    this.f4582c = c0Var4;
                    this.f4581b = 1;
                    bh.e eVar = ug.p0.f33590a;
                    obj = ug.e0.P(bh.d.f2868b, new p9(waVar, str, r7, z10 ? 1 : 0), this);
                    if (obj == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                File file = (File) obj;
                if (file == null) {
                    return null;
                }
                q qVar3 = q.f4643a;
                if (!q.d(file)) {
                    return null;
                }
                try {
                    objI4 = q.c(file);
                    break;
                } catch (Throwable th5) {
                    objI4 = n5.i(th5);
                }
                return (String) (objI4 instanceof vf.h ? null : objI4);
        }
    }
}
