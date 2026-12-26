package e5;

import androidx.room.b1;
import androidx.room.c1;
import androidx.room.m0;
import androidx.room.o0;
import cf.n5;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b1 f20671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f20673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f20674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.c f20675f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(m0 m0Var, ag.c cVar, kg.c cVar2, int i4) {
        super(2, cVar);
        this.f20670a = i4;
        this.f20674e = m0Var;
        this.f20675f = cVar2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20670a) {
            case 0:
                c cVar2 = new c(this.f20674e, cVar, this.f20675f, 0);
                cVar2.f20673d = obj;
                return cVar2;
            default:
                c cVar3 = new c(this.f20674e, cVar, this.f20675f, 1);
                cVar3.f20673d = obj;
                return cVar3;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c1 c1Var = (c1) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20670a) {
            case 0:
                break;
        }
        return ((c) create(c1Var, cVar)).invokeSuspend(r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009b A[PHI: r1 r11
      0x009b: PHI (r1v21 androidx.room.c1) = (r1v18 androidx.room.c1), (r1v27 androidx.room.c1) binds: [B:32:0x0098, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r11v34 java.lang.Object) = (r11v32 java.lang.Object), (r11v0 java.lang.Object) binds: [B:32:0x0098, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x0156 A[PHI: r1 r11
      0x0156: PHI (r1v7 androidx.room.c1) = (r1v4 androidx.room.c1), (r1v13 androidx.room.c1) binds: [B:70:0x0153, B:54:0x00eb] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r11v13 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:70:0x0153, B:54:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0162  */
    /* JADX WARN: Code duplicated, block: B:78:0x016c  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        b1 b1Var;
        c1 c1Var;
        b1 b1Var2;
        c1 c1Var2;
        c1 c1Var3;
        Boolean boolC;
        b1 b1Var3;
        c1 c1Var4;
        b1 b1Var4;
        c1 c1Var5;
        c1 c1Var6;
        Boolean boolC2;
        switch (this.f20670a) {
            case 0:
                Object obj2 = bg.a.f2840a;
                int i4 = this.f20672c;
                m0 m0Var = this.f20674e;
                if (i4 == 0) {
                    n5.y(obj);
                    c1 c1Var7 = (c1) this.f20673d;
                    b1Var = b1.f1574b;
                    this.f20673d = c1Var7;
                    this.f20671b = b1Var;
                    this.f20672c = 1;
                    Boolean boolC3 = c1Var7.c(this);
                    if (boolC3 != obj2) {
                        c1Var = c1Var7;
                        obj = boolC3;
                    }
                    return obj2;
                }
                if (i4 == 1) {
                    b1Var = this.f20671b;
                    c1Var = (c1) this.f20673d;
                    n5.y(obj);
                } else {
                    if (i4 == 2) {
                        b1Var = this.f20671b;
                        c1Var3 = (c1) this.f20673d;
                        n5.y(obj);
                        b1Var2 = b1Var;
                        c1Var2 = c1Var3;
                        o0 o0Var = new o0((ag.c) null, this.f20675f, 1);
                        this.f20673d = c1Var2;
                        this.f20671b = null;
                        this.f20672c = 3;
                        obj = c1Var2.a(b1Var2, o0Var, this);
                        if (obj != obj2) {
                            this.f20673d = obj;
                            this.f20672c = 4;
                            boolC = c1Var2.c(this);
                            if (boolC != obj2) {
                                obj2 = obj;
                                obj = boolC;
                            }
                        }
                        return obj2;
                    }
                    if (i4 == 3) {
                        c1Var2 = (c1) this.f20673d;
                        n5.y(obj);
                        this.f20673d = obj;
                        this.f20672c = 4;
                        boolC = c1Var2.c(this);
                        if (boolC != obj2) {
                            obj2 = obj;
                            obj = boolC;
                        }
                        return obj2;
                    }
                    if (i4 != 4) {
                        if (i4 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        return obj;
                    }
                    obj2 = this.f20673d;
                    n5.y(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    androidx.room.j invalidationTracker = m0Var.getInvalidationTracker();
                    invalidationTracker.f1641c.e(invalidationTracker.f1644f, invalidationTracker.f1645g);
                }
                return obj2;
                if (((Boolean) obj).booleanValue()) {
                    b1Var2 = b1Var;
                    c1Var2 = c1Var;
                    o0 o0Var2 = new o0((ag.c) null, this.f20675f, 1);
                    this.f20673d = c1Var2;
                    this.f20671b = null;
                    this.f20672c = 3;
                    obj = c1Var2.a(b1Var2, o0Var2, this);
                    if (obj != obj2) {
                        this.f20673d = obj;
                        this.f20672c = 4;
                        boolC = c1Var2.c(this);
                        if (boolC != obj2) {
                            obj2 = obj;
                            obj = boolC;
                            if (!((Boolean) obj).booleanValue()) {
                                androidx.room.j invalidationTracker2 = m0Var.getInvalidationTracker();
                                invalidationTracker2.f1641c.e(invalidationTracker2.f1644f, invalidationTracker2.f1645g);
                            }
                        }
                    }
                } else {
                    androidx.room.j invalidationTracker3 = m0Var.getInvalidationTracker();
                    this.f20673d = c1Var;
                    this.f20671b = b1Var;
                    this.f20672c = 2;
                    if (invalidationTracker3.a(this) != obj2) {
                        c1Var3 = c1Var;
                        b1Var2 = b1Var;
                        c1Var2 = c1Var3;
                        o0 o0Var3 = new o0((ag.c) null, this.f20675f, 1);
                        this.f20673d = c1Var2;
                        this.f20671b = null;
                        this.f20672c = 3;
                        obj = c1Var2.a(b1Var2, o0Var3, this);
                        if (obj != obj2) {
                            this.f20673d = obj;
                            this.f20672c = 4;
                            boolC = c1Var2.c(this);
                            if (boolC != obj2) {
                                obj2 = obj;
                                obj = boolC;
                                if (!((Boolean) obj).booleanValue()) {
                                    androidx.room.j invalidationTracker4 = m0Var.getInvalidationTracker();
                                    invalidationTracker4.f1641c.e(invalidationTracker4.f1644f, invalidationTracker4.f1645g);
                                }
                            }
                        }
                    }
                }
                return obj2;
            default:
                Object obj3 = bg.a.f2840a;
                int i10 = this.f20672c;
                m0 m0Var2 = this.f20674e;
                if (i10 == 0) {
                    n5.y(obj);
                    c1 c1Var8 = (c1) this.f20673d;
                    b1Var3 = b1.f1574b;
                    this.f20673d = c1Var8;
                    this.f20671b = b1Var3;
                    this.f20672c = 1;
                    Boolean boolC4 = c1Var8.c(this);
                    if (boolC4 != obj3) {
                        c1Var4 = c1Var8;
                        obj = boolC4;
                    }
                    return obj3;
                }
                if (i10 == 1) {
                    b1Var3 = this.f20671b;
                    c1Var4 = (c1) this.f20673d;
                    n5.y(obj);
                } else {
                    if (i10 == 2) {
                        b1Var3 = this.f20671b;
                        c1Var6 = (c1) this.f20673d;
                        n5.y(obj);
                        b1Var4 = b1Var3;
                        c1Var5 = c1Var6;
                        o0 o0Var4 = new o0((ag.c) null, this.f20675f, 2);
                        this.f20673d = c1Var5;
                        this.f20671b = null;
                        this.f20672c = 3;
                        obj = c1Var5.a(b1Var4, o0Var4, this);
                        if (obj != obj3) {
                            this.f20673d = obj;
                            this.f20672c = 4;
                            boolC2 = c1Var5.c(this);
                            if (boolC2 != obj3) {
                                obj3 = obj;
                                obj = boolC2;
                            }
                        }
                        return obj3;
                    }
                    if (i10 == 3) {
                        c1Var5 = (c1) this.f20673d;
                        n5.y(obj);
                        this.f20673d = obj;
                        this.f20672c = 4;
                        boolC2 = c1Var5.c(this);
                        if (boolC2 != obj3) {
                            obj3 = obj;
                            obj = boolC2;
                        }
                        return obj3;
                    }
                    if (i10 != 4) {
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        return obj;
                    }
                    obj3 = this.f20673d;
                    n5.y(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    androidx.room.j invalidationTracker5 = m0Var2.getInvalidationTracker();
                    invalidationTracker5.f1641c.e(invalidationTracker5.f1644f, invalidationTracker5.f1645g);
                }
                return obj3;
                if (((Boolean) obj).booleanValue()) {
                    b1Var4 = b1Var3;
                    c1Var5 = c1Var4;
                    o0 o0Var5 = new o0((ag.c) null, this.f20675f, 2);
                    this.f20673d = c1Var5;
                    this.f20671b = null;
                    this.f20672c = 3;
                    obj = c1Var5.a(b1Var4, o0Var5, this);
                    if (obj != obj3) {
                        this.f20673d = obj;
                        this.f20672c = 4;
                        boolC2 = c1Var5.c(this);
                        if (boolC2 != obj3) {
                            obj3 = obj;
                            obj = boolC2;
                            if (!((Boolean) obj).booleanValue()) {
                                androidx.room.j invalidationTracker6 = m0Var2.getInvalidationTracker();
                                invalidationTracker6.f1641c.e(invalidationTracker6.f1644f, invalidationTracker6.f1645g);
                            }
                        }
                    }
                } else {
                    androidx.room.j invalidationTracker7 = m0Var2.getInvalidationTracker();
                    this.f20673d = c1Var4;
                    this.f20671b = b1Var3;
                    this.f20672c = 2;
                    if (invalidationTracker7.a(this) != obj3) {
                        c1Var6 = c1Var4;
                        b1Var4 = b1Var3;
                        c1Var5 = c1Var6;
                        o0 o0Var6 = new o0((ag.c) null, this.f20675f, 2);
                        this.f20673d = c1Var5;
                        this.f20671b = null;
                        this.f20672c = 3;
                        obj = c1Var5.a(b1Var4, o0Var6, this);
                        if (obj != obj3) {
                            this.f20673d = obj;
                            this.f20672c = 4;
                            boolC2 = c1Var5.c(this);
                            if (boolC2 != obj3) {
                                obj3 = obj;
                                obj = boolC2;
                                if (!((Boolean) obj).booleanValue()) {
                                    androidx.room.j invalidationTracker8 = m0Var2.getInvalidationTracker();
                                    invalidationTracker8.f1641c.e(invalidationTracker8.f1644f, invalidationTracker8.f1645g);
                                }
                            }
                        }
                    }
                }
                return obj3;
        }
    }
}
