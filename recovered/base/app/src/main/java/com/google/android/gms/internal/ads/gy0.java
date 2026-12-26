package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gy0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ py0 f8453c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gy0(py0 py0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f8451a = i4;
        this.f8453c = py0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f8451a) {
            case 0:
                return new gy0(this.f8453c, cVar, 0);
            case 1:
                return new gy0(this.f8453c, cVar, 1);
            case 2:
                return new gy0(this.f8453c, cVar, 2);
            case 3:
                return new gy0(this.f8453c, cVar, 3);
            case 4:
                return new gy0(this.f8453c, cVar, 4);
            default:
                return new gy0(this.f8453c, cVar, 5);
        }
    }

    @Override // kg.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f8451a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((gy0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f8451a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f8452b;
                cf.n5.y(obj);
                if (i4 == 0) {
                    this.f8452b = 1;
                    if (py0.f(this.f8453c, this) == aVar) {
                        return aVar;
                    }
                }
                return vf.r.f34459a;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f8452b;
                cf.n5.y(obj);
                if (i10 == 0) {
                    this.f8452b = 1;
                    if (py0.j(this.f8453c, this) == aVar2) {
                        return aVar2;
                    }
                }
                return vf.r.f34459a;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f8452b;
                cf.n5.y(obj);
                if (i11 == 0) {
                    this.f8452b = 1;
                    if (py0.h(this.f8453c, this) == aVar3) {
                        return aVar3;
                    }
                }
                return vf.r.f34459a;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f8452b;
                cf.n5.y(obj);
                if (i12 == 0) {
                    this.f8452b = 1;
                    if (py0.d(this.f8453c, this) == aVar4) {
                        return aVar4;
                    }
                }
                return vf.r.f34459a;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f8452b;
                cf.n5.y(obj);
                if (i13 == 0) {
                    this.f8452b = 1;
                    if (py0.i(this.f8453c, this) == aVar5) {
                        return aVar5;
                    }
                }
                return vf.r.f34459a;
            default:
                bg.a aVar6 = bg.a.f2840a;
                int i14 = this.f8452b;
                cf.n5.y(obj);
                if (i14 == 0) {
                    this.f8452b = 1;
                    if (py0.g(this.f8453c, this) == aVar6) {
                        return aVar6;
                    }
                }
                return vf.r.f34459a;
        }
    }
}
