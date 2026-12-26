package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f27179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f27181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27182f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(w3.x xVar, int i4, ag.c cVar, int i10) {
        super(2, cVar);
        this.f27177a = i10;
        this.f27182f = xVar;
        this.f27180d = i4;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f27177a) {
            case 0:
                m0 m0Var = new m0(this.f27179c, this.f27180d, (a0.f) this.f27182f, cVar);
                m0Var.f27181e = obj;
                return m0Var;
            case 1:
                m0 m0Var2 = new m0((w3.x) this.f27182f, this.f27180d, cVar, 1);
                m0Var2.f27179c = ((Boolean) obj).booleanValue();
                return m0Var2;
            default:
                m0 m0Var3 = new m0((w3.x) this.f27182f, this.f27180d, cVar, 2);
                m0Var3.f27179c = ((Boolean) obj).booleanValue();
                return m0Var3;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27177a) {
            case 0:
                return ((m0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((m0) create(bool, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((m0) create(bool2, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        int iIntValue;
        boolean z2;
        w3.y0 r0Var;
        ?? r7;
        ?? r10;
        boolean z8;
        Object obj2;
        int iIntValue2;
        int iHashCode;
        switch (this.f27177a) {
            case 0:
                ug.c0 c0Var = (ug.c0) this.f27181e;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f27178b;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            cf.n5.y(obj);
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            cf.n5.y(obj);
                        }
                        return vf.r.f34459a;
                    }
                    cf.n5.y(obj);
                    if (this.f27179c) {
                        long j = ((long) this.f27180d) + 40;
                        this.f27181e = c0Var;
                        this.f27178b = 1;
                        if (ug.e0.n(j, this) == aVar) {
                            return aVar;
                        }
                    }
                    return vf.r.f34459a;
                    a0.f fVar = (a0.f) this.f27182f;
                    this.f27181e = null;
                    this.f27178b = 2;
                    if (fVar.a(null, this) == aVar) {
                        return aVar;
                    }
                    break;
                } catch (Throwable th3) {
                    cf.n5.i(th3);
                }
                return vf.r.f34459a;
            case 1:
                w3.x xVar = (w3.x) this.f27182f;
                bg.a aVar2 = bg.a.f2840a;
                ?? r11 = this.f27178b;
                try {
                    if (r11 == 0) {
                        cf.n5.y(obj);
                        boolean z10 = this.f27179c;
                        this.f27179c = z10;
                        this.f27178b = 1;
                        obj = w3.x.f(xVar, z10, this);
                        r11 = z10;
                        if (obj == aVar2) {
                            return aVar2;
                        }
                    } else {
                        if (r11 != 1) {
                            if (r11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z2 = this.f27179c;
                            th2 = (Throwable) this.f27181e;
                            cf.n5.y(obj);
                            iIntValue = ((Number) obj).intValue();
                            r10 = z2;
                            r0Var = new w3.r0(iIntValue, th2);
                            r7 = r10;
                            return new vf.g(r0Var, Boolean.valueOf((boolean) r7));
                        }
                        boolean z11 = this.f27179c;
                        cf.n5.y(obj);
                        r11 = z11;
                    }
                    r0Var = (w3.y0) obj;
                    r7 = r11;
                    break;
                } catch (Throwable th4) {
                    if (r11 != 0) {
                        w3.i0 i0VarG = xVar.g();
                        this.f27181e = th4;
                        this.f27179c = r11;
                        this.f27178b = 2;
                        Object objD = i0VarG.d(this);
                        if (objD == aVar2) {
                            return aVar2;
                        }
                        th2 = th4;
                        obj = objD;
                        z2 = r11 == true ? 1 : 0;
                    } else {
                        th2 = th4;
                        iIntValue = this.f27180d;
                        r10 = r11;
                    }
                    r0Var = new w3.r0(iIntValue, th2);
                    r7 = r10;
                    return new vf.g(r0Var, Boolean.valueOf((boolean) r7));
                }
                return new vf.g(r0Var, Boolean.valueOf((boolean) r7));
            default:
                w3.x xVar2 = (w3.x) this.f27182f;
                Object dVar = bg.a.f2840a;
                int i10 = this.f27178b;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    z8 = this.f27179c;
                    this.f27179c = z8;
                    this.f27178b = 1;
                    obj = xVar2.i(this);
                    if (obj != dVar) {
                    }
                    return dVar;
                }
                if (i10 == 1) {
                    z8 = this.f27179c;
                    cf.n5.y(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f27181e;
                    cf.n5.y(obj);
                }
                iIntValue2 = ((Number) obj).intValue();
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                dVar = new w3.d(obj2, iHashCode, iIntValue2);
                return dVar;
                if (z8) {
                    w3.i0 i0VarG2 = xVar2.g();
                    this.f27181e = obj;
                    this.f27178b = 2;
                    Object objD2 = i0VarG2.d(this);
                    if (objD2 != dVar) {
                        obj2 = obj;
                        obj = objD2;
                        iIntValue2 = ((Number) obj).intValue();
                        if (obj2 != null) {
                            iHashCode = obj2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        dVar = new w3.d(obj2, iHashCode, iIntValue2);
                    }
                } else {
                    obj2 = obj;
                    iIntValue2 = this.f27180d;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    dVar = new w3.d(obj2, iHashCode, iIntValue2);
                }
                return dVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(boolean z2, int i4, a0.f fVar, ag.c cVar) {
        super(2, cVar);
        this.f27177a = 0;
        this.f27179c = z2;
        this.f27180d = i4;
        this.f27182f = fVar;
    }
}
