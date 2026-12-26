package e5;

import androidx.room.b1;
import androidx.room.c1;
import androidx.room.m0;
import b5.e0;
import cf.n5;
import kotlin.jvm.internal.m;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends cg.i implements kg.e {
    public final /* synthetic */ kg.c C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b1 f20690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f20694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f20695f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ag.c cVar, m0 m0Var, kg.c cVar2, boolean z2, boolean z8) {
        super(2, cVar);
        this.f20693d = z2;
        this.f20694e = z8;
        this.f20695f = m0Var;
        this.C = cVar2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        g gVar = new g(cVar, this.f20695f, this.C, this.f20693d, this.f20694e);
        gVar.f20692c = obj;
        return gVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((c1) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009e A[DONT_INVERT, PHI: r1 r11
      0x009e: PHI (r1v11 androidx.room.c1) = (r1v8 androidx.room.c1), (r1v17 androidx.room.c1) binds: [B:34:0x009b, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r11v17 java.lang.Object) = (r11v15 java.lang.Object), (r11v0 java.lang.Object) binds: [B:34:0x009b, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3 A[RETURN] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        b1 b1Var;
        c1 c1Var;
        b1 b1Var2;
        c1 c1Var2;
        c1 c1Var3;
        Boolean boolC;
        Object obj2;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20691b;
        kg.c cVar = this.C;
        m0 m0Var = this.f20695f;
        boolean z2 = this.f20694e;
        if (i4 == 0) {
            n5.y(obj);
            c1 c1Var4 = (c1) this.f20692c;
            if (!this.f20693d) {
                m.d(c1Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return cVar.invoke(((e0) c1Var4).b());
            }
            b1Var = z2 ? b1.f1573a : b1.f1574b;
            if (z2) {
                b1 b1Var3 = b1Var;
                c1Var = c1Var4;
                b1Var2 = b1Var3;
                f fVar = new f((ag.c) null, cVar);
                this.f20692c = c1Var;
                this.f20690a = null;
                this.f20691b = 3;
                obj = c1Var.a(b1Var2, fVar, this);
                if (obj != aVar) {
                    if (z2) {
                        return obj;
                    }
                    this.f20692c = obj;
                    this.f20691b = 4;
                    boolC = c1Var.c(this);
                    if (boolC != aVar) {
                        obj2 = obj;
                        obj = boolC;
                        if (!((Boolean) obj).booleanValue()) {
                            androidx.room.j invalidationTracker = m0Var.getInvalidationTracker();
                            invalidationTracker.f1641c.e(invalidationTracker.f1644f, invalidationTracker.f1645g);
                        }
                        return obj2;
                    }
                }
            } else {
                this.f20692c = c1Var4;
                this.f20690a = b1Var;
                this.f20691b = 1;
                Boolean boolC2 = c1Var4.c(this);
                if (boolC2 != aVar) {
                    c1Var2 = c1Var4;
                    obj = boolC2;
                }
            }
            return aVar;
        }
        if (i4 == 1) {
            b1Var = this.f20690a;
            c1Var2 = (c1) this.f20692c;
            n5.y(obj);
        } else {
            if (i4 == 2) {
                b1Var = this.f20690a;
                c1Var3 = (c1) this.f20692c;
                n5.y(obj);
                b1Var2 = b1Var;
                c1Var = c1Var3;
                f fVar2 = new f((ag.c) null, cVar);
                this.f20692c = c1Var;
                this.f20690a = null;
                this.f20691b = 3;
                obj = c1Var.a(b1Var2, fVar2, this);
                if (obj != aVar) {
                    if (z2) {
                        return obj;
                    }
                    this.f20692c = obj;
                    this.f20691b = 4;
                    boolC = c1Var.c(this);
                    if (boolC != aVar) {
                        obj2 = obj;
                        obj = boolC;
                    }
                }
                return aVar;
            }
            if (i4 == 3) {
                c1Var = (c1) this.f20692c;
                n5.y(obj);
                if (z2) {
                    return obj;
                }
                this.f20692c = obj;
                this.f20691b = 4;
                boolC = c1Var.c(this);
                if (boolC != aVar) {
                    obj2 = obj;
                    obj = boolC;
                }
                return aVar;
            }
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f20692c;
            n5.y(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            androidx.room.j invalidationTracker2 = m0Var.getInvalidationTracker();
            invalidationTracker2.f1641c.e(invalidationTracker2.f1644f, invalidationTracker2.f1645g);
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            b1Var2 = b1Var;
            c1Var = c1Var2;
            f fVar3 = new f((ag.c) null, cVar);
            this.f20692c = c1Var;
            this.f20690a = null;
            this.f20691b = 3;
            obj = c1Var.a(b1Var2, fVar3, this);
            if (obj != aVar) {
                if (z2) {
                    return obj;
                }
                this.f20692c = obj;
                this.f20691b = 4;
                boolC = c1Var.c(this);
                if (boolC != aVar) {
                    obj2 = obj;
                    obj = boolC;
                    if (!((Boolean) obj).booleanValue()) {
                        androidx.room.j invalidationTracker3 = m0Var.getInvalidationTracker();
                        invalidationTracker3.f1641c.e(invalidationTracker3.f1644f, invalidationTracker3.f1645g);
                    }
                    return obj2;
                }
            }
        } else {
            androidx.room.j invalidationTracker4 = m0Var.getInvalidationTracker();
            this.f20692c = c1Var2;
            this.f20690a = b1Var;
            this.f20691b = 2;
            if (invalidationTracker4.a(this) != aVar) {
                c1Var3 = c1Var2;
                b1Var2 = b1Var;
                c1Var = c1Var3;
                f fVar4 = new f((ag.c) null, cVar);
                this.f20692c = c1Var;
                this.f20690a = null;
                this.f20691b = 3;
                obj = c1Var.a(b1Var2, fVar4, this);
                if (obj != aVar) {
                    if (z2) {
                        return obj;
                    }
                    this.f20692c = obj;
                    this.f20691b = 4;
                    boolC = c1Var.c(this);
                    if (boolC != aVar) {
                        obj2 = obj;
                        obj = boolC;
                        if (!((Boolean) obj).booleanValue()) {
                            androidx.room.j invalidationTracker5 = m0Var.getInvalidationTracker();
                            invalidationTracker5.f1641c.e(invalidationTracker5.f1644f, invalidationTracker5.f1645g);
                        }
                        return obj2;
                    }
                }
            }
        }
        return aVar;
    }
}
