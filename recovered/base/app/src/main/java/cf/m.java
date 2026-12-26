package cf;

import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RealCall f4288c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i4, ag.c cVar, RealCall realCall) {
        super(2, cVar);
        this.f4286a = i4;
        this.f4288c = realCall;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4286a) {
            case 0:
                return new m(0, cVar, this.f4288c);
            case 1:
                return new m(1, cVar, this.f4288c);
            case 2:
                return new m(2, cVar, this.f4288c);
            case 3:
                return new m(3, cVar, this.f4288c);
            case 4:
                return new m(4, cVar, this.f4288c);
            case 5:
                return new m(5, cVar, this.f4288c);
            case 6:
                return new m(6, cVar, this.f4288c);
            default:
                return new m(7, cVar, this.f4288c);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f4286a) {
            case 0:
                ((m) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            case 1:
                ((m) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            case 2:
                ((m) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            case 3:
                ((m) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            case 4:
                ((m) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            case 5:
                ((m) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            case 6:
                ((m) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            default:
                ((m) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
        }
        return bg.a.f2840a;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f4286a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f4287b;
                try {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f4287b = 1;
                    ug.e0.i(this);
                    return aVar;
                } catch (Throwable th2) {
                    this.f4288c.cancel();
                    throw th2;
                }
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f4287b;
                try {
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f4287b = 1;
                    ug.e0.i(this);
                    return aVar2;
                } catch (Throwable th3) {
                    this.f4288c.cancel();
                    throw th3;
                }
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f4287b;
                try {
                    if (i11 != 0) {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f4287b = 1;
                    ug.e0.i(this);
                    return aVar3;
                } catch (Throwable th4) {
                    this.f4288c.cancel();
                    throw th4;
                }
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f4287b;
                try {
                    if (i12 != 0) {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f4287b = 1;
                    ug.e0.i(this);
                    return aVar4;
                } catch (Throwable th5) {
                    this.f4288c.cancel();
                    throw th5;
                }
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f4287b;
                try {
                    if (i13 != 0) {
                        if (i13 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f4287b = 1;
                    ug.e0.i(this);
                    return aVar5;
                } catch (Throwable th6) {
                    this.f4288c.cancel();
                    throw th6;
                }
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                int i14 = this.f4287b;
                try {
                    if (i14 != 0) {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f4287b = 1;
                    ug.e0.i(this);
                    return aVar6;
                } catch (Throwable th7) {
                    this.f4288c.cancel();
                    throw th7;
                }
            case 6:
                bg.a aVar7 = bg.a.f2840a;
                int i15 = this.f4287b;
                try {
                    if (i15 != 0) {
                        if (i15 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f4287b = 1;
                    ug.e0.i(this);
                    return aVar7;
                } catch (Throwable th8) {
                    this.f4288c.cancel();
                    throw th8;
                }
            default:
                bg.a aVar8 = bg.a.f2840a;
                int i16 = this.f4287b;
                try {
                    if (i16 != 0) {
                        if (i16 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        throw new bb.m(18, (byte) 0);
                    }
                    n5.y(obj);
                    this.f4287b = 1;
                    ug.e0.i(this);
                    return aVar8;
                } catch (Throwable th9) {
                    this.f4288c.cancel();
                    throw th9;
                }
        }
    }
}
