package e5;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.room.c0;
import androidx.room.m0;
import bb.m;
import cf.bf;
import cf.cc;
import cf.f7;
import cf.fd;
import cf.h7;
import cf.h9;
import cf.l3;
import cf.m6;
import cf.n5;
import cf.qj;
import cf.th;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.w00;
import com.google.android.gms.tasks.Task;
import com.unity3d.services.UnityAdsConstants;
import ef.q1;
import ef.z1;
import f0.j0;
import f0.z0;
import f6.x;
import gf.l2;
import gf.u1;
import gf.z;
import j0.e2;
import j0.g6;
import j0.h2;
import j0.o5;
import j0.p5;
import j0.r5;
import j0.s;
import j0.v5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kf.h0;
import kotlin.jvm.internal.n;
import l0.a1;
import l0.f1;
import l0.i2;
import l0.t0;
import l0.w0;
import n1.a0;
import org.json.JSONException;
import org.json.JSONObject;
import q2.u;
import qf.h3;
import qf.i0;
import qf.p1;
import qf.r1;
import qf.s1;
import qf.u2;
import qf.w3;
import t1.u0;
import u.x0;
import ug.b2;
import ug.e0;
import ug.p0;
import v.x1;
import vf.r;
import xg.h1;
import y.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i4, w0 w0Var, w0 w0Var2, ag.c cVar) {
        super(2, cVar);
        this.f20662a = 27;
        this.f20663b = i4;
        this.f20664c = w0Var;
        this.f20665d = w0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a9 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:13:0x002b, B:29:0x009f, B:31:0x00a9, B:7:0x001b, B:16:0x0034, B:18:0x0038, B:20:0x0057, B:21:0x005c, B:24:0x008a, B:26:0x0092, B:34:0x00c3, B:36:0x00c7, B:38:0x00d0, B:39:0x00d2, B:46:0x00e7, B:42:0x00de, B:49:0x011f, B:50:0x0125), top: B:53:0x0013 }] */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c0, code lost:
    
        if (((gf.l2) r2).O(r11, r0, false, false, false) == r8) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object j(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.a.j(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081 A[Catch: all -> 0x006b, CancellationException -> 0x006e, Exception -> 0x00e8, PHI: r15
      0x0081: PHI (r15v10 java.lang.Object) = (r15v8 java.lang.Object), (r15v15 java.lang.Object) binds: [B:37:0x007e, B:20:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x006b, blocks: (B:48:0x00bb, B:51:0x00e8, B:58:0x0100, B:61:0x0105, B:57:0x00fc, B:65:0x010b, B:67:0x0113, B:74:0x0126, B:77:0x012b, B:73:0x0122, B:81:0x0131, B:82:0x0142, B:45:0x009f, B:42:0x0090, B:39:0x0081, B:36:0x0072, B:28:0x0064, B:70:0x011c, B:54:0x00f6), top: B:90:0x000e, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090 A[Catch: all -> 0x006b, CancellationException -> 0x006e, Exception -> 0x00e8, PHI: r15
      0x0090: PHI (r15v11 java.lang.Object) = (r15v10 java.lang.Object), (r15v16 java.lang.Object) binds: [B:40:0x008d, B:19:0x0039] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x006b, blocks: (B:48:0x00bb, B:51:0x00e8, B:58:0x0100, B:61:0x0105, B:57:0x00fc, B:65:0x010b, B:67:0x0113, B:74:0x0126, B:77:0x012b, B:73:0x0122, B:81:0x0131, B:82:0x0142, B:45:0x009f, B:42:0x0090, B:39:0x0081, B:36:0x0072, B:28:0x0064, B:70:0x011c, B:54:0x00f6), top: B:90:0x000e, inners: #1, #5 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x009f A[Catch: all -> 0x006b, CancellationException -> 0x006e, Exception -> 0x00e8, PHI: r15
      0x009f: PHI (r15v12 java.lang.Object) = (r15v11 java.lang.Object), (r15v17 java.lang.Object) binds: [B:43:0x009c, B:18:0x0033] A[DONT_GENERATE, DONT_INLINE], TryCatch #6 {all -> 0x006b, blocks: (B:48:0x00bb, B:51:0x00e8, B:58:0x0100, B:61:0x0105, B:57:0x00fc, B:65:0x010b, B:67:0x0113, B:74:0x0126, B:77:0x012b, B:73:0x0122, B:81:0x0131, B:82:0x0142, B:45:0x009f, B:42:0x0090, B:39:0x0081, B:36:0x0072, B:28:0x0064, B:70:0x011c, B:54:0x00f6), top: B:90:0x000e, inners: #1, #5 }] */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b8, code lost:
    
        if (r9 == r10) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object k(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.a.k(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (ug.e0.n(8000, r14) == r3) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object l(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.String r0 = "lastShown"
            java.lang.Object r1 = r14.f20664c
            android.content.SharedPreferences r1 = (android.content.SharedPreferences) r1
            java.lang.Object r2 = r14.f20665d
            l0.t0 r2 = (l0.t0) r2
            bg.a r3 = bg.a.f2840a
            int r4 = r14.f20663b
            r5 = 2
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L29
            if (r4 == r7) goto L25
            if (r4 != r5) goto L1d
            cf.n5.y(r15)     // Catch: java.lang.Throwable -> L1b
            goto L6b
        L1b:
            r15 = move-exception
            goto L74
        L1d:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L25:
            cf.n5.y(r15)     // Catch: java.lang.Throwable -> L1b
            goto L37
        L29:
            cf.n5.y(r15)
            r14.f20663b = r7     // Catch: java.lang.Throwable -> L1b
            r8 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r15 = ug.e0.n(r8, r14)     // Catch: java.lang.Throwable -> L1b
            if (r15 != r3) goto L37
            goto L6a
        L37:
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1b
            r10 = 0
            long r12 = r1.getLong(r0, r10)     // Catch: java.lang.Throwable -> L1b
            int r15 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r15 == 0) goto L52
            int r15 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r15 < 0) goto L6e
            long r10 = r8 - r12
            r12 = 604800000(0x240c8400, double:2.988109026E-315)
            int r15 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r15 < 0) goto L6e
        L52:
            android.content.SharedPreferences$Editor r15 = r1.edit()     // Catch: java.lang.Throwable -> L1b
            android.content.SharedPreferences$Editor r15 = r15.putLong(r0, r8)     // Catch: java.lang.Throwable -> L1b
            r15.apply()     // Catch: java.lang.Throwable -> L1b
            hf.a.e(r2, r7)     // Catch: java.lang.Throwable -> L1b
            r14.f20663b = r5     // Catch: java.lang.Throwable -> L1b
            r0 = 8000(0x1f40, double:3.9525E-320)
            java.lang.Object r15 = ug.e0.n(r0, r14)     // Catch: java.lang.Throwable -> L1b
            if (r15 != r3) goto L6b
        L6a:
            return r3
        L6b:
            hf.a.e(r2, r6)     // Catch: java.lang.Throwable -> L1b
        L6e:
            hf.a.e(r2, r6)
            vf.r r15 = vf.r.f34459a
            return r15
        L74:
            hf.a.e(r2, r6)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.a.l(java.lang.Object):java.lang.Object");
    }

    private final Object m(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            t.b bVar = (t.b) ((com.google.android.gms.common.api.internal.j) this.f20664c).f6009c;
            Float f10 = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            t.h hVar = (t.h) this.f20665d;
            this.f20663b = 1;
            if (t.b.c(bVar, f10, hVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    private final Object n(Object obj) throws Throwable {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        r rVar = r.f34459a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return rVar;
        }
        n5.y(obj);
        h2 h2Var = (h2) this.f20664c;
        e2 e2Var = (e2) this.f20665d;
        float f10 = e2Var.f24075a;
        float f11 = e2Var.f24076b;
        float f12 = e2Var.f24078d;
        float f13 = e2Var.f24077c;
        this.f20663b = 1;
        h2Var.f24176a = f10;
        h2Var.f24177b = f11;
        h2Var.f24178c = f12;
        h2Var.f24179d = f13;
        Object objB = h2Var.b(this);
        if (objB != aVar) {
            objB = rVar;
        }
        return objB == aVar ? aVar : rVar;
    }

    private final Object o(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            h2 h2Var = (h2) this.f20664c;
            w.j jVar = (w.j) this.f20665d;
            this.f20663b = 1;
            if (h2Var.a(jVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    private final Object p(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            a0 a0Var = (a0) this.f20664c;
            z0 z0Var = new z0(3, (kg.a) this.f20665d);
            this.f20663b = 1;
            if (x1.d(a0Var, null, null, z0Var, this, 7) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    private final Object q(Object obj) {
        r5 r5Var = (r5) this.f20665d;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            a0 a0Var = (a0) this.f20664c;
            p5 p5Var = new p5(r5Var, null, 0);
            o5 o5Var = new o5(r5Var, 1);
            this.f20663b = 1;
            if (x1.d(a0Var, null, p5Var, o5Var, this, 3) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    private final Object r(Object obj) {
        r5 r5Var = (r5) this.f20664c;
        a1 a1Var = r5Var.E;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            a1Var.setValue(Boolean.TRUE);
            u.z0 z0Var = r5Var.J;
            s sVar = r5Var.I;
            v.c cVar = (v.c) this.f20665d;
            this.f20663b = 1;
            z0Var.getClass();
            if (e0.m(new fd(x0.f33183b, z0Var, cVar, sVar, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        a1Var.setValue(Boolean.FALSE);
        return r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    private final Object s(Object obj) {
        long j;
        v5 v5Var = (v5) this.f20664c;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            if (v5Var != null) {
                int i10 = v5Var.f24655a.f24693b;
                t1.e eVar = (t1.e) this.f20665d;
                int iD = t.f.d(i10);
                long j10 = Long.MAX_VALUE;
                if (iD == 0) {
                    j = 4000;
                } else if (iD == 1) {
                    j = 10000;
                } else {
                    if (iD != 2) {
                        throw new m(false);
                    }
                    j = Long.MAX_VALUE;
                }
                if (eVar == null) {
                    j10 = j;
                } else {
                    AccessibilityManager accessibilityManager = ((t1.g) eVar).f32571a;
                    if (j < 2147483647L && Build.VERSION.SDK_INT >= 29) {
                        int iA = u0.f32716a.a(accessibilityManager, (int) j, 3);
                        if (iA != Integer.MAX_VALUE) {
                            j10 = iA;
                        }
                    } else {
                        j10 = j;
                    }
                }
                this.f20663b = 1;
                if (e0.n(j10, this) == aVar) {
                    return aVar;
                }
            }
            return r.f34459a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(obj);
        ug.m mVar = v5Var.f24656b;
        if (mVar.isActive()) {
            mVar.resumeWith(g6.f24163a);
        }
        return r.f34459a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r0.e(r7, r8) == r2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (t.b.c(r0, r8, r1, r7) == r2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object t(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f20665d
            t.b r0 = (t.b) r0
            java.lang.Object r1 = r7.f20664c
            jf.i r1 = (jf.i) r1
            bg.a r2 = bg.a.f2840a
            int r3 = r7.f20663b
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L20
            if (r3 == r5) goto L14
            if (r3 != r4) goto L18
        L14:
            cf.n5.y(r8)
            goto L54
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            cf.n5.y(r8)
            jf.d r8 = r1.f25034a
            jf.d r3 = jf.d.f25020c
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r8 != r3) goto L39
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r6)
            r7.f20663b = r5
            java.lang.Object r8 = r0.e(r7, r8)
            if (r8 != r2) goto L54
            goto L53
        L39:
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r6)
            r3 = 140(0x8c, float:1.96E-43)
            int r1 = r1.a(r3)
            r3 = 0
            r5 = 6
            r6 = 0
            t.b1 r1 = t.c.p(r1, r3, r6, r5)
            r7.f20663b = r4
            java.lang.Object r8 = t.b.c(r0, r8, r1, r7)
            if (r8 != r2) goto L54
        L53:
            return r2
        L54:
            vf.r r8 = vf.r.f34459a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.a.t(java.lang.Object):java.lang.Object");
    }

    private final Object u(Object obj) {
        z1 z1Var = (z1) this.f20664c;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            b2 b2VarG = z1Var.g();
            this.f20663b = 1;
            if (b2VarG.join(this) != aVar) {
            }
            return aVar;
        }
        if (i4 != 1 && i4 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(obj);
        while (((q1) z1Var.f21226f.getValue()).f21088a) {
            this.f20663b = 2;
            if (e0.n(200L, this) == aVar) {
                return aVar;
            }
        }
        t0 t0Var = (t0) this.f20665d;
        i2 i2Var = h0.f25966a;
        t0Var.setValue(Boolean.TRUE);
        return r.f34459a;
    }

    private final Object v(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            xg.g gVar = (xg.g) this.f20664c;
            l0.e2 e2Var = new l0.e2((f1) this.f20665d, 1);
            this.f20663b = 1;
            if (gVar.collect(e2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    private final Object w(Object obj) {
        List list = (List) this.f20664c;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f20663b;
        if (i4 == 0) {
            n5.y(obj);
            if (!list.isEmpty()) {
                v vVar = (v) this.f20665d;
                int size = list.size() - 1;
                this.f20663b = 1;
                u0.m mVar = v.A;
                if (vVar.f(size, 0, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    private final Object x(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        w0 w0Var = (w0) this.f20664c;
        List list = lf.g6.f26972a;
        w0Var.i(l3.m(w0Var.h(), 2.0f, Math.min(this.f20663b, ((w0) this.f20665d).h())));
        return r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Code duplicated, block: B:15:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:16:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object y(java.lang.Object r9) {
        /*
            r8 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r8.f20663b
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f20664c
            ug.c0 r1 = (ug.c0) r1
            cf.n5.y(r9)
            goto L48
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            cf.n5.y(r9)
            java.lang.Object r9 = r8.f20664c
            ug.c0 r9 = (ug.c0) r9
            r1 = r9
        L21:
            boolean r9 = ug.e0.z(r1)
            if (r9 == 0) goto L6a
            q2.c r9 = q2.c.f30260c
            r8.f20664c = r1
            r8.f20663b = r2
            ag.h r3 = r8.getContext()
            t1.k1 r4 = t1.k1.f32597a
            ag.f r3 = r3.get(r4)
            if (r3 != 0) goto L64
            ag.h r3 = r8.getContext()
            l0.p0 r3 = l0.p.G(r3)
            java.lang.Object r9 = r3.X(r9, r8)
            if (r9 != r0) goto L48
            return r0
        L48:
            java.lang.Object r9 = r8.f20665d
            q2.u r9 = (q2.u) r9
            int[] r3 = r9.V
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.H
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L60
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L60:
            r9.k()
            goto L21
        L64:
            java.lang.ClassCastException r9 = new java.lang.ClassCastException
            r9.<init>()
            throw r9
        L6a:
            vf.r r9 = vf.r.f34459a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.a.y(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20662a) {
            case 0:
                return new a((m0) this.f20664c, (c0) this.f20665d, cVar, 0);
            case 1:
                return new a(cVar, (m0) this.f20664c, (kg.c) this.f20665d);
            case 2:
                return new a((e6.i) this.f20664c, (p6.i) this.f20665d, cVar, 2);
            case 3:
                return new a((p) this.f20664c, (z1) this.f20665d, cVar, 3);
            case 4:
                return new a((z1) this.f20664c, (String) this.f20665d, cVar, 4);
            case 5:
                a aVar = new a((n) this.f20665d, cVar);
                aVar.f20664c = obj;
                return aVar;
            case 6:
                a aVar2 = new a((f6.l) this.f20665d, cVar, 6);
                aVar2.f20664c = obj;
                return aVar2;
            case 7:
                a aVar3 = new a((gd.c) this.f20665d, cVar, 7);
                aVar3.f20664c = obj;
                return aVar3;
            case 8:
                a aVar4 = new a((gf.l) this.f20665d, cVar, 8);
                aVar4.f20664c = obj;
                return aVar4;
            case 9:
                return new a((cc) this.f20664c, (gf.l) this.f20665d, cVar, 9);
            case 10:
                a aVar5 = new a((z) this.f20665d, cVar, 10);
                aVar5.f20664c = obj;
                return aVar5;
            case 11:
                return new a((u2) this.f20664c, (l2) this.f20665d, cVar, 11);
            case 12:
                return new a((l2) this.f20664c, (w00) this.f20665d, cVar, 12);
            case 13:
                return new a((l2) this.f20664c, (b5.d) this.f20665d, cVar, 13);
            case 14:
                a aVar6 = new a((u1) this.f20665d, cVar, 14);
                aVar6.f20664c = obj;
                return aVar6;
            case 15:
                return new a((SharedPreferences) this.f20664c, (t0) this.f20665d, cVar, 15);
            case 16:
                return new a((com.google.android.gms.common.api.internal.j) this.f20664c, (t.h) this.f20665d, cVar, 16);
            case 17:
                return new a((h2) this.f20664c, (e2) this.f20665d, cVar, 17);
            case 18:
                return new a((h2) this.f20664c, (w.j) this.f20665d, cVar, 18);
            case 19:
                a aVar7 = new a((kg.a) this.f20665d, cVar, 19);
                aVar7.f20664c = obj;
                return aVar7;
            case 20:
                a aVar8 = new a((r5) this.f20665d, cVar, 20);
                aVar8.f20664c = obj;
                return aVar8;
            case 21:
                return new a((r5) this.f20664c, (v.c) this.f20665d, cVar, 21);
            case 22:
                return new a((v5) this.f20664c, (t1.e) this.f20665d, cVar, 22);
            case 23:
                return new a((jf.i) this.f20664c, (t.b) this.f20665d, cVar, 23);
            case 24:
                return new a((z1) this.f20664c, (t0) this.f20665d, cVar, 24);
            case 25:
                return new a((xg.g) this.f20664c, (f1) this.f20665d, cVar, 25);
            case 26:
                return new a((List) this.f20664c, (v) this.f20665d, cVar, 26);
            case 27:
                return new a(this.f20663b, (w0) this.f20664c, (w0) this.f20665d, cVar);
            case 28:
                a aVar9 = new a((u) this.f20665d, cVar, 28);
                aVar9.f20664c = obj;
                return aVar9;
            default:
                return new a((i0) this.f20664c, (za.m) this.f20665d, cVar, 29);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Exception {
        switch (this.f20662a) {
            case 0:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 1:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 2:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 3:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 4:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 5:
                return ((a) create((a0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 6:
                return ((a) create((p6.i) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 7:
                return ((a) create((JSONObject) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 8:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 9:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 10:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 11:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 12:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 13:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 14:
                return ((a) create((w3) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 15:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 16:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 17:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 18:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 19:
                return ((a) create((a0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 20:
                return ((a) create((a0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 21:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 22:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 23:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 24:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 25:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 26:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 27:
                a aVar = (a) create((ug.c0) obj, (ag.c) obj2);
                r rVar = r.f34459a;
                aVar.invokeSuspend(rVar);
                return rVar;
            case 28:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            default:
                return ((a) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0168  */
    /* JADX WARN: Code duplicated, block: B:119:0x0190  */
    /* JADX WARN: Code duplicated, block: B:179:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:348:0x05f3 A[PHI: r0
      0x05f3: PHI (r0v80 java.lang.String) = (r0v72 java.lang.String), (r0v86 java.lang.String) binds: [B:361:0x0611, B:346:0x05f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:407:0x06d5 A[PHI: r0
      0x06d5: PHI (r0v33 java.lang.String) = (r0v30 java.lang.String), (r0v47 java.lang.String), (r0v57 java.lang.String) binds: [B:436:0x0719, B:423:0x06fc, B:405:0x06d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:414:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:421:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:424:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:427:0x0705  */
    /* JADX WARN: Code duplicated, block: B:434:0x0716  */
    /* JADX WARN: Code duplicated, block: B:437:0x071b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0114  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v9, types: [g1.b] */
    /* JADX WARN: Type inference failed for: r6v14, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Object value;
        Object value2;
        q1 q1Var;
        String str;
        Context context;
        Object objI;
        boolean z2;
        Object obj2;
        String str2;
        Object value3;
        Context context2;
        Object objI2;
        boolean z8;
        Object obj3;
        Object objI3;
        Object value4;
        Object objA;
        Object value5;
        q1 q1Var2;
        String str3;
        String str4;
        Object objI4;
        String str5;
        Object value6;
        Object objI5;
        Object objM;
        Boolean bool;
        Double d10;
        Integer num;
        Integer num2;
        Double d11;
        Boolean bool2;
        Object objI6;
        Object objJ;
        Object objI7;
        Object next;
        Object objC;
        Object objU;
        String str6;
        Object objI8;
        String str7;
        Object objI9;
        String str8;
        Object objI10;
        int i4 = 0;
        ?? r7 = 0;
        num = null;
        num = null;
        Integer num3 = null;
        int i10 = 1;
        switch (this.f20662a) {
            case 0:
                m0 m0Var = (m0) this.f20664c;
                bg.a aVar = bg.a.f2840a;
                int i11 = this.f20663b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                af.l2 l2Var = new af.l2((m0Var.inCompatibilityMode() && m0Var.inTransaction()) ? false : true, m0Var, null, (c0) this.f20665d);
                this.f20663b = 1;
                Object objUseConnection = m0Var.useConnection(false, l2Var, this);
                return objUseConnection == aVar ? aVar : objUseConnection;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i12 = this.f20663b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                m0 m0Var2 = (m0) this.f20664c;
                c cVar = new c(m0Var2, r7, (kg.c) this.f20665d, i10);
                this.f20663b = 1;
                Object objUseConnection2 = m0Var2.useConnection(false, cVar, this);
                return objUseConnection2 == aVar2 ? aVar2 : objUseConnection2;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i13 = this.f20663b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                e6.i iVar = (e6.i) this.f20664c;
                p6.i iVar2 = (p6.i) this.f20665d;
                this.f20663b = 1;
                Object objA2 = e6.i.a(iVar, iVar2, 1, this);
                return objA2 == aVar3 ? aVar3 : objA2;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i14 = this.f20663b;
                if (i14 == 0) {
                    n5.y(obj);
                    p pVar = (p) this.f20664c;
                    o oVar = o.f1482e;
                    d6.h hVar = new d6.h((z1) this.f20665d, r7, 3);
                    this.f20663b = 1;
                    if (androidx.lifecycle.t0.k(pVar, oVar, hVar, this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return r.f34459a;
            case 4:
                r rVar = r.f34459a;
                bg.a aVar5 = bg.a.f2840a;
                int i15 = this.f20663b;
                try {
                    try {
                        if (i15 == 0) {
                            n5.y(obj);
                            if (((q1) ((z1) this.f20664c).f21226f.getValue()).f21089b) {
                                return rVar;
                            }
                            h1 h1Var = ((z1) this.f20664c).f21226f;
                            do {
                                value4 = h1Var.getValue();
                            } while (!h1Var.i(value4, q1.a((q1) value4, false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524029)));
                            r1 r1Var = ((z1) this.f20664c).f21224d;
                            String str9 = (String) this.f20665d;
                            this.f20663b = 1;
                            objA = r1Var.a(str9, this);
                            if (objA == aVar5) {
                                return aVar5;
                            }
                        } else {
                            if (i15 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            n5.y(obj);
                            objA = obj;
                        }
                        p1 p1Var = (p1) objA;
                        h1 h1Var2 = ((z1) this.f20664c).f21226f;
                        do {
                            value5 = h1Var2.getValue();
                            q1Var2 = (q1) value5;
                            str3 = p1Var.f30899a;
                            if (sg.k.s0(str3)) {
                                str4 = "Custom address removed.";
                                Context context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    try {
                                        objI5 = context3.getString(R.string.shop_address_removed);
                                    } catch (Throwable th2) {
                                        objI5 = n5.i(th2);
                                    }
                                    boolean z10 = objI5 instanceof vf.h;
                                    Object obj4 = objI5;
                                    if (z10) {
                                        obj4 = null;
                                    }
                                    str5 = (String) obj4;
                                    if (str5 != null) {
                                        str4 = str5;
                                    }
                                }
                            } else {
                                str4 = "Address saved. It will be used the next time you play over the internet.";
                                Context context4 = qf.c.f30553c;
                                if (context4 != null) {
                                    try {
                                        objI4 = context4.getString(R.string.shop_address_saved);
                                    } catch (Throwable th3) {
                                        objI4 = n5.i(th3);
                                    }
                                    boolean z11 = objI4 instanceof vf.h;
                                    Object obj5 = objI4;
                                    if (z11) {
                                        obj5 = null;
                                    }
                                    str5 = (String) obj5;
                                    if (str5 != null) {
                                        str4 = str5;
                                    }
                                }
                            }
                            break;
                        } while (!h1Var2.i(value5, q1.a(q1Var2, false, false, null, null, null, false, false, 0, str4, str3, null, 0, null, null, null, false, null, 0L, 521471)));
                        h1 h1Var3 = ((z1) this.f20664c).f21226f;
                        do {
                            value6 = h1Var3.getValue();
                        } while (!h1Var3.i(value6, q1.a((q1) value6, false, false, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285)));
                        return rVar;
                    } catch (Exception e10) {
                        if (e10 instanceof CancellationException) {
                            throw e10;
                        }
                        s1 s1Var = e10 instanceof s1 ? (s1) e10 : null;
                        String str10 = s1Var != null ? s1Var.f30997a : null;
                        h1 h1Var4 = ((z1) this.f20664c).f21226f;
                        do {
                            value2 = h1Var4.getValue();
                            q1Var = (q1) value2;
                            if (str10 == null) {
                                str = "Could not save the address. Try again.";
                                context = qf.c.f30553c;
                                if (context != null) {
                                    try {
                                        objI = context.getString(R.string.shop_address_error);
                                    } catch (Throwable th4) {
                                        objI = n5.i(th4);
                                    }
                                    z2 = objI instanceof vf.h;
                                    obj2 = objI;
                                    if (z2) {
                                        obj2 = null;
                                    }
                                    str2 = (String) obj2;
                                    if (str2 != null) {
                                        str = str2;
                                    }
                                }
                                break;
                            } else {
                                int iHashCode = str10.hashCode();
                                if (iHashCode != -659701636) {
                                    if (iHashCode != 891500652) {
                                        if (iHashCode != 892539699 || !str10.equals("ADDRESS_RESERVED")) {
                                        }
                                        str = "This address is already taken. Try another one.";
                                        context2 = qf.c.f30553c;
                                        if (context2 != null) {
                                            try {
                                                objI2 = context2.getString(R.string.shop_address_taken);
                                            } catch (Throwable th5) {
                                                objI2 = n5.i(th5);
                                            }
                                            z8 = objI2 instanceof vf.h;
                                            obj3 = objI2;
                                            if (z8) {
                                                obj3 = null;
                                            }
                                            str2 = (String) obj3;
                                            if (str2 == null) {
                                                str = str2;
                                            }
                                        }
                                        break;
                                    } else if (str10.equals("ADDRESS_INVALID")) {
                                        str = "Use 3–20 letters, numbers or dashes.";
                                        Context context5 = qf.c.f30553c;
                                        if (context5 != null) {
                                            try {
                                                objI3 = context5.getString(R.string.shop_address_invalid);
                                            } catch (Throwable th6) {
                                                objI3 = n5.i(th6);
                                            }
                                            boolean z12 = objI3 instanceof vf.h;
                                            Object obj6 = objI3;
                                            if (z12) {
                                                obj6 = null;
                                            }
                                            str2 = (String) obj6;
                                            if (str2 != null) {
                                                str = str2;
                                            }
                                        }
                                        break;
                                    }
                                    str = "Could not save the address. Try again.";
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI = context.getString(R.string.shop_address_error);
                                        z2 = objI instanceof vf.h;
                                        obj2 = objI;
                                        if (z2) {
                                            obj2 = null;
                                        }
                                        str2 = (String) obj2;
                                        if (str2 != null) {
                                            str = str2;
                                        }
                                    }
                                } else {
                                    if (!str10.equals("ADDRESS_TAKEN")) {
                                        str = "Could not save the address. Try again.";
                                        context = qf.c.f30553c;
                                        if (context != null) {
                                            objI = context.getString(R.string.shop_address_error);
                                            z2 = objI instanceof vf.h;
                                            obj2 = objI;
                                            if (z2) {
                                                obj2 = null;
                                            }
                                            str2 = (String) obj2;
                                            if (str2 != null) {
                                                str = str2;
                                            }
                                        }
                                    }
                                    str = "This address is already taken. Try another one.";
                                    context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        objI2 = context2.getString(R.string.shop_address_taken);
                                        z8 = objI2 instanceof vf.h;
                                        obj3 = objI2;
                                        if (z8) {
                                            obj3 = null;
                                        }
                                        str2 = (String) obj3;
                                        if (str2 == null) {
                                            str = str2;
                                        }
                                    }
                                }
                            }
                        } while (!h1Var4.i(value2, q1.a(q1Var, false, false, null, null, null, false, false, 0, str, null, null, 0, null, null, null, false, null, 0L, 524031)));
                        h1 h1Var5 = ((z1) this.f20664c).f21226f;
                        do {
                            value3 = h1Var5.getValue();
                        } while (!h1Var5.i(value3, q1.a((q1) value3, false, false, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285)));
                        return rVar;
                    }
                } catch (Throwable th7) {
                    h1 h1Var6 = ((z1) this.f20664c).f21226f;
                    do {
                        value = h1Var6.getValue();
                    } while (!h1Var6.i(value, q1.a((q1) value, false, false, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285)));
                    throw th7;
                }
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                int i16 = this.f20663b;
                if (i16 == 0) {
                    n5.y(obj);
                    a0 a0Var = (a0) this.f20664c;
                    j0 j0Var = new j0((n) this.f20665d, null);
                    this.f20663b = 1;
                    if (a0Var.z0(j0Var, this) == aVar6) {
                        return aVar6;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return r.f34459a;
            case 6:
                f6.l lVar = (f6.l) this.f20665d;
                bg.a aVar7 = bg.a.f2840a;
                int i17 = this.f20663b;
                if (i17 == 0) {
                    n5.y(obj);
                    p6.i iVar3 = (p6.i) this.f20664c;
                    e6.g gVar = (e6.g) lVar.O.getValue();
                    p6.h hVarA = p6.i.a(iVar3);
                    hVarA.f29664d = new xc.c(lVar, 9);
                    hVarA.f29674o = null;
                    hVarA.f29675p = null;
                    hVarA.f29676q = null;
                    p6.d dVar = iVar3.f29700y;
                    if (dVar.f29652a == null) {
                        hVarA.f29672m = new q5.j(lVar, 12);
                        hVarA.f29674o = null;
                        hVarA.f29675p = null;
                        hVarA.f29676q = null;
                    }
                    if (dVar.f29653b == null) {
                        q1.j jVar = lVar.J;
                        q6.e eVar = x.f21651b;
                        hVarA.f29673n = kotlin.jvm.internal.m.a(jVar, q1.i.f30187b) ? true : kotlin.jvm.internal.m.a(jVar, q1.i.f30188c) ? q6.f.f30360b : q6.f.f30359a;
                    }
                    if (dVar.f29655d != q6.d.f30355a) {
                        hVarA.f29665e = q6.d.f30356b;
                    }
                    p6.i iVarA = hVarA.a();
                    this.f20664c = lVar;
                    this.f20663b = 1;
                    e6.i iVar4 = (e6.i) gVar;
                    iVar4.getClass();
                    objM = e0.m(new a0.j(iVarA, iVar4, (ag.c) r7, 21), this);
                    if (objM == aVar7) {
                        return aVar7;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    lVar = (f6.l) this.f20664c;
                    n5.y(obj);
                    objM = obj;
                }
                p6.j jVar2 = (p6.j) objM;
                lVar.getClass();
                if (jVar2 instanceof p6.o) {
                    p6.o oVar2 = (p6.o) jVar2;
                    return new f6.h(lVar.j(oVar2.f29719a), oVar2);
                }
                if (!(jVar2 instanceof p6.e)) {
                    throw new m(false);
                }
                p6.e eVar2 = (p6.e) jVar2;
                Drawable drawable = eVar2.f29656a;
                return new f6.f(drawable != null ? lVar.j(drawable) : 0, eVar2);
            case 7:
                gd.c cVar2 = (gd.c) this.f20665d;
                bg.a aVar8 = bg.a.f2840a;
                int i18 = this.f20663b;
                if (i18 == 0) {
                    n5.y(obj);
                    JSONObject jSONObject = (JSONObject) this.f20664c;
                    Log.d("FirebaseSessions", "Fetched settings: " + jSONObject);
                    if (jSONObject.has("app_quality")) {
                        Object obj7 = jSONObject.get("app_quality");
                        kotlin.jvm.internal.m.d(obj7, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject2 = (JSONObject) obj7;
                        try {
                            bool2 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                            try {
                                d11 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                                try {
                                    num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                                    try {
                                        if (jSONObject2.has("cache_duration")) {
                                            num3 = (Integer) jSONObject2.get("cache_duration");
                                        }
                                    } catch (JSONException e11) {
                                        e = e11;
                                        cg.f.b(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    }
                                } catch (JSONException e12) {
                                    e = e12;
                                    num2 = null;
                                }
                            } catch (JSONException e13) {
                                e = e13;
                                num2 = null;
                                d11 = null;
                            }
                        } catch (JSONException e14) {
                            e = e14;
                            num2 = null;
                            d11 = null;
                            bool2 = null;
                        }
                        num = num2;
                        d10 = d11;
                        bool = bool2;
                    } else {
                        bool = null;
                        d10 = null;
                        num = null;
                    }
                    gd.m mVar = cVar2.f22243e;
                    gd.g gVar2 = new gd.g(bool, d10, num, new Integer(num3 != null ? num3.intValue() : gd.c.f22237g), new Long(cVar2.f22239a.a().f19639c));
                    this.f20663b = 1;
                    if (mVar.c(gVar2, this) == aVar8) {
                        return aVar8;
                    }
                    break;
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return r.f34459a;
            case 8:
                gf.l lVar2 = (gf.l) this.f20665d;
                bg.a aVar9 = bg.a.f2840a;
                int i19 = this.f20663b;
                try {
                    if (i19 == 0) {
                        n5.y(obj);
                        h9 h9Var = lVar2.f22534a;
                        this.f20664c = null;
                        this.f20663b = 1;
                        objJ = h9Var.j(this);
                        if (objJ == aVar9) {
                            return aVar9;
                        }
                    } else {
                        if (i19 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        objJ = obj;
                    }
                    objI6 = (List) objJ;
                    break;
                } catch (Throwable th8) {
                    objI6 = n5.i(th8);
                }
                boolean z13 = objI6 instanceof vf.h;
                Object obj8 = objI6;
                if (z13) {
                    obj8 = null;
                }
                List list = (List) obj8;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
                    for (Object obj9 : list) {
                        int i20 = i4 + 1;
                        if (i4 < 0) {
                            th.N();
                            throw null;
                        }
                        arrayList.add(new vf.g(l.c.e(i4, "tested:"), th.E((String) obj9)));
                        i4 = i20;
                    }
                    gf.l.a(lVar2, arrayList);
                }
                return r.f34459a;
            case 9:
                bg.a aVar10 = bg.a.f2840a;
                int i21 = this.f20663b;
                try {
                    if (i21 == 0) {
                        n5.y(obj);
                        List list2 = ((cc) this.f20664c).f3402f;
                        gf.l lVar3 = (gf.l) this.f20665d;
                        Iterator it = list2.iterator();
                        do {
                            if (!it.hasNext()) {
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            next = it.next();
                        } while (lVar3.f22538e.a(((qj) next).f4717a).b() != bf.f3311a);
                        qj qjVar = (qj) next;
                        m6 m6VarA = ((gf.l) this.f20665d).f22538e.a(qjVar.f4717a);
                        this.f20663b = 1;
                        objC = m6VarA.c(qjVar, this);
                        if (objC == aVar10) {
                            return aVar10;
                        }
                    } else {
                        if (i21 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        objC = obj;
                    }
                    h1 h1Var7 = ((gf.l) this.f20665d).f22540g;
                    gf.j jVarA = gf.j.a((gf.j) h1Var7.getValue(), null, null, null, false, null, false, 0, null, (List) objC, null, false, null, null, false, null, 64255);
                    h1Var7.getClass();
                    h1Var7.k(null, jVarA);
                } catch (CancellationException e15) {
                    throw e15;
                } catch (Exception e16) {
                    h1 h1Var8 = ((gf.l) this.f20665d).f22540g;
                    gf.j jVar3 = (gf.j) h1Var8.getValue();
                    String message = e16.getMessage();
                    if (message == null) {
                        Context context6 = qf.c.f30553c;
                        if (context6 != null) {
                            try {
                                objI7 = context6.getString(R.string.t_0c96a8920a);
                            } catch (Throwable th9) {
                                objI7 = n5.i(th9);
                            }
                            boolean z14 = objI7 instanceof vf.h;
                            Object obj10 = objI7;
                            if (z14) {
                                obj10 = null;
                            }
                            message = (String) obj10;
                            if (message == null) {
                                message = "Cannot load releases.";
                            }
                        } else {
                            message = "Cannot load releases.";
                        }
                    }
                    gf.j jVarA2 = gf.j.a(jVar3, null, null, null, false, message, false, 0, null, null, null, false, null, null, false, null, 64495);
                    h1Var8.getClass();
                    h1Var8.k(null, jVarA2);
                    break;
                }
                return r.f34459a;
            case 10:
                r rVar2 = r.f34459a;
                z zVar = (z) this.f20665d;
                ug.c0 c0Var = (ug.c0) this.f20664c;
                bg.a aVar11 = bg.a.f2840a;
                int i22 = this.f20663b;
                if (i22 == 0) {
                    n5.y(obj);
                    h7 h7Var = zVar.f22872h;
                    this.f20664c = c0Var;
                    this.f20663b = 1;
                    h7Var.getClass();
                    bh.e eVar3 = p0.f33590a;
                    Object objP = e0.P(bh.d.f2868b, new f7(h7Var, null), this);
                    if (objP != aVar11) {
                        objP = rVar2;
                    }
                    if (objP != aVar11) {
                    }
                    return aVar11;
                }
                if (i22 != 1) {
                    if (i22 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar2;
                }
                n5.y(obj);
                b5.l lVarB = zVar.f22865a.b();
                androidx.room.l lVar4 = new androidx.room.l(4, zVar, c0Var);
                this.f20664c = null;
                this.f20663b = 2;
                if (lVarB.collect(lVar4, this) != aVar11) {
                    return rVar2;
                }
                return aVar11;
            case 11:
                return j(obj);
            case 12:
                r rVar3 = r.f34459a;
                bg.a aVar12 = bg.a.f2840a;
                int i23 = this.f20663b;
                if (i23 == 0) {
                    n5.y(obj);
                    l2 l2Var2 = (l2) this.f20664c;
                    this.f20663b = 1;
                    Set set = l2.Q1;
                    objU = l2Var2.U(false, true, this);
                    if (objU == aVar12) {
                        return aVar12;
                    }
                } else {
                    if (i23 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    objU = obj;
                }
                if (kotlin.jvm.internal.m.a(objU, Boolean.TRUE)) {
                    l2 l2Var3 = (l2) this.f20664c;
                    Context context7 = qf.c.f30553c;
                    if (context7 != null) {
                        try {
                            objI10 = context7.getString(R.string.b109_already_premium);
                        } catch (Throwable th10) {
                            objI10 = n5.i(th10);
                        }
                        str8 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str8 == null) {
                            str8 = "Premium is already active on this account.";
                        }
                        break;
                    } else {
                        str8 = "Premium is already active on this account.";
                    }
                    h3 h3Var = new h3(str8);
                    Set set2 = l2.Q1;
                    l2Var3.X(h3Var);
                    ((l2) this.f20664c).d0();
                    return rVar3;
                }
                Activity activity = (Activity) ((WeakReference) ((w00) this.f20665d).f14026c).get();
                Activity activity2 = (activity == null || activity.isFinishing() || activity.isDestroyed()) ? null : activity;
                if (activity2 == null) {
                    l2 l2Var4 = (l2) this.f20664c;
                    Context context8 = qf.c.f30553c;
                    if (context8 != null) {
                        try {
                            objI9 = context8.getString(R.string.b109_tap_again);
                        } catch (Throwable th11) {
                            objI9 = n5.i(th11);
                        }
                        str7 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str7 == null) {
                            str7 = "Signed in. Tap the plan again to continue.";
                        }
                        break;
                    } else {
                        str7 = "Signed in. Tap the plan again to continue.";
                    }
                    Set set3 = l2.Q1;
                    l2Var4.h0(str7);
                    return rVar3;
                }
                l2 l2Var5 = (l2) this.f20664c;
                Context context9 = qf.c.f30553c;
                if (context9 != null) {
                    try {
                        objI8 = context9.getString(R.string.b109_resuming);
                    } catch (Throwable th12) {
                        objI8 = n5.i(th12);
                    }
                    str6 = (String) (objI8 instanceof vf.h ? null : objI8);
                    if (str6 == null) {
                        str6 = "Signed in. Opening Google Play to finish the purchase…";
                    }
                    break;
                } else {
                    str6 = "Signed in. Opening Google Play to finish the purchase…";
                }
                Set set4 = l2.Q1;
                l2Var5.h0(str6);
                ((l2) this.f20664c).i("[McHost] Signed in: continuing the Premium purchase.");
                l2.T((l2) this.f20664c, activity2, (String) ((w00) this.f20665d).f14025b);
                return rVar3;
            case 13:
                return k(obj);
            case 14:
                w3 w3Var = (w3) this.f20664c;
                bg.a aVar13 = bg.a.f2840a;
                int i24 = this.f20663b;
                if (i24 == 0) {
                    n5.y(obj);
                    boolean z15 = qf.z.f31155a;
                    qf.z.c(w3Var.f31094f, w3Var.f31095g);
                    u1 u1Var = (u1) this.f20665d;
                    this.f20664c = null;
                    this.f20663b = 1;
                    if (u1Var.invoke(w3Var, this) == aVar13) {
                        return aVar13;
                    }
                } else {
                    if (i24 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return r.f34459a;
            case 15:
                return l(obj);
            case 16:
                return m(obj);
            case 17:
                return n(obj);
            case 18:
                return o(obj);
            case 19:
                return p(obj);
            case 20:
                return q(obj);
            case 21:
                return r(obj);
            case 22:
                return s(obj);
            case 23:
                return t(obj);
            case 24:
                return u(obj);
            case 25:
                return v(obj);
            case 26:
                return w(obj);
            case 27:
                return x(obj);
            case 28:
                return y(obj);
            default:
                bg.a aVar14 = bg.a.f2840a;
                int i25 = this.f20663b;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                Task taskC = ((i0) this.f20664c).f30702b.c((za.m) this.f20665d);
                kotlin.jvm.internal.m.e(taskC, "signInWithCredential(...)");
                this.f20663b = 1;
                Object objD = s5.r.d(taskC, this);
                return objD == aVar14 ? aVar14 : objD;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ag.c cVar, m0 m0Var, kg.c cVar2) {
        super(2, cVar);
        this.f20662a = 1;
        this.f20664c = m0Var;
        this.f20665d = cVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20662a = i4;
        this.f20665d = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20662a = i4;
        this.f20664c = obj;
        this.f20665d = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f20662a = 5;
        this.f20665d = (n) cVar;
    }
}
