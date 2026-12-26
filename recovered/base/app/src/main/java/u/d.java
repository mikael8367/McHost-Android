package u;

import af.x2;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import cf.j3;
import cf.n5;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f33058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c1.c f33059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EdgeEffect f33060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EdgeEffect f33061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f33062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f33063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f33064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EdgeEffect f33065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EdgeEffect f33066i;
    public final EdgeEffect j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EdgeEffect f33067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f33068l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l0.x0 f33069m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f33070n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f33071o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f33072p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public n1.p f33073q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final x0.o f33074r;

    public d(Context context, c1 c1Var) {
        this.f33058a = c1Var;
        EdgeEffect edgeEffectE = ea.z.e(context);
        this.f33060c = edgeEffectE;
        EdgeEffect edgeEffectE2 = ea.z.e(context);
        this.f33061d = edgeEffectE2;
        EdgeEffect edgeEffectE3 = ea.z.e(context);
        this.f33062e = edgeEffectE3;
        EdgeEffect edgeEffectE4 = ea.z.e(context);
        this.f33063f = edgeEffectE4;
        List listF = th.F(edgeEffectE3, edgeEffectE, edgeEffectE4, edgeEffectE2);
        this.f33064g = listF;
        this.f33065h = ea.z.e(context);
        this.f33066i = ea.z.e(context);
        this.j = ea.z.e(context);
        this.f33067k = ea.z.e(context);
        int size = listF.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((EdgeEffect) listF.get(i4)).setColor(d1.h0.u(this.f33058a.f33056a));
        }
        this.f33068l = -1;
        this.f33069m = l0.p.K(0);
        this.f33070n = true;
        this.f33072p = c1.f.f2954b;
        this.f33074r = q1.v0.i(n1.x.a(g.f33086a, vf.r.f34459a, new qf.q0(this, (ag.c) null, 6)), new c(this, 0)).j(new z(this));
    }

    @Override // u.e1
    public final x0.o a() {
        return this.f33074r;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x010a  */
    @Override // u.e1
    public final long b(long j, int i4, d0.n1 n1Var) {
        EdgeEffect edgeEffect;
        long jA;
        float fM;
        float fK;
        float f10;
        boolean z2;
        boolean zIsFinished;
        boolean z8;
        boolean z10;
        float fB;
        if (c1.f.e(this.f33072p)) {
            return ((c1.c) n1Var.invoke(new c1.c(j))).f2940a;
        }
        boolean z11 = this.f33071o;
        float f11 = 2.0f;
        EdgeEffect edgeEffect2 = this.f33061d;
        EdgeEffect edgeEffect3 = this.f33060c;
        EdgeEffect edgeEffect4 = this.f33063f;
        EdgeEffect edgeEffect5 = this.f33062e;
        h hVar = h.f33088a;
        if (z11) {
            f11 = 2.0f;
            edgeEffect = edgeEffect2;
        } else {
            long j10 = this.f33072p;
            long jA2 = d9.a.a(c1.f.d(j10) / 2.0f, c1.f.b(j10) / 2.0f);
            int i10 = Build.VERSION.SDK_INT;
            if ((i10 >= 31 ? hVar.b(edgeEffect5) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                k(c1.c.f2936b, jA2);
            }
            if ((i10 >= 31 ? hVar.b(edgeEffect4) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                l(c1.c.f2936b, jA2);
            }
            if ((i10 >= 31 ? hVar.b(edgeEffect3) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                m(c1.c.f2936b, jA2);
            }
            if (i10 >= 31) {
                edgeEffect = edgeEffect2;
                fB = hVar.b(edgeEffect);
            } else {
                edgeEffect = edgeEffect2;
                fB = 0.0f;
            }
            if (fB != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                j(c1.c.f2936b, jA2);
            }
            this.f33071o = true;
        }
        c1.c cVar = this.f33059b;
        if (cVar != null) {
            jA = cVar.f2940a;
        } else {
            long j11 = this.f33072p;
            jA = d9.a.a(c1.f.d(j11) / f11, c1.f.b(j11) / f11);
        }
        if (c1.c.e(j) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            int i11 = Build.VERSION.SDK_INT;
            if ((i11 >= 31 ? hVar.b(edgeEffect3) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if ((i11 >= 31 ? hVar.b(edgeEffect) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    fM = 0.0f;
                } else {
                    fM = j(j, jA);
                    if ((i11 >= 31 ? hVar.b(edgeEffect) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        edgeEffect.onRelease();
                    }
                }
            } else {
                fM = m(j, jA);
                if ((i11 >= 31 ? hVar.b(edgeEffect3) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    edgeEffect3.onRelease();
                }
            }
        } else {
            fM = 0.0f;
        }
        if (c1.c.d(j) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            int i12 = Build.VERSION.SDK_INT;
            if ((i12 >= 31 ? hVar.b(edgeEffect5) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if ((i12 >= 31 ? hVar.b(edgeEffect4) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    f10 = 0.0f;
                } else {
                    fK = l(j, jA);
                    if ((i12 >= 31 ? hVar.b(edgeEffect4) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        edgeEffect4.onRelease();
                    }
                }
            } else {
                fK = k(j, jA);
                if ((i12 >= 31 ? hVar.b(edgeEffect5) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    edgeEffect5.onRelease();
                }
            }
            f10 = fK;
        } else {
            f10 = 0.0f;
        }
        long jA3 = d9.a.a(f10, fM);
        if (!c1.c.b(jA3, c1.c.f2936b)) {
            i();
        }
        long jF = c1.c.f(j, jA3);
        long j12 = ((c1.c) n1Var.invoke(new c1.c(jF))).f2940a;
        long jF2 = c1.c.f(jF, j12);
        boolean z12 = true;
        if (i4 != 1) {
            z2 = false;
        } else {
            if (c1.c.d(jF2) > 0.5f) {
                k(jF2, jA);
            } else {
                if (c1.c.d(jF2) < -0.5f) {
                    l(jF2, jA);
                } else {
                    z8 = false;
                }
                if (c1.c.e(jF2) > 0.5f) {
                    m(jF2, jA);
                } else {
                    if (c1.c.e(jF2) < -0.5f) {
                        j(jF2, jA);
                    } else {
                        z10 = false;
                    }
                    if (!z8 || z10) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                z10 = true;
                if (z8) {
                }
                z2 = true;
            }
            z8 = true;
            if (c1.c.e(jF2) > 0.5f) {
                m(jF2, jA);
            } else {
                if (c1.c.e(jF2) < -0.5f) {
                    j(jF2, jA);
                } else {
                    z10 = false;
                }
                if (z8) {
                }
                z2 = true;
            }
            z10 = true;
            if (z8) {
            }
            z2 = true;
        }
        if (edgeEffect5.isFinished() || c1.c.d(j) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            zIsFinished = false;
        } else {
            float fD = c1.c.d(j);
            if (edgeEffect5 instanceof j0) {
                j0 j0Var = (j0) edgeEffect5;
                float f12 = j0Var.f33098b + fD;
                j0Var.f33098b = f12;
                if (Math.abs(f12) > j0Var.f33097a) {
                    j0Var.onRelease();
                }
            } else {
                edgeEffect5.onRelease();
            }
            zIsFinished = edgeEffect5.isFinished();
        }
        if (!edgeEffect4.isFinished() && c1.c.d(j) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float fD2 = c1.c.d(j);
            if (edgeEffect4 instanceof j0) {
                j0 j0Var2 = (j0) edgeEffect4;
                float f13 = j0Var2.f33098b + fD2;
                j0Var2.f33098b = f13;
                if (Math.abs(f13) > j0Var2.f33097a) {
                    j0Var2.onRelease();
                }
            } else {
                edgeEffect4.onRelease();
            }
            zIsFinished = zIsFinished || edgeEffect4.isFinished();
        }
        if (!edgeEffect3.isFinished() && c1.c.e(j) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float fE = c1.c.e(j);
            if (edgeEffect3 instanceof j0) {
                j0 j0Var3 = (j0) edgeEffect3;
                float f14 = j0Var3.f33098b + fE;
                j0Var3.f33098b = f14;
                if (Math.abs(f14) > j0Var3.f33097a) {
                    j0Var3.onRelease();
                }
            } else {
                edgeEffect3.onRelease();
            }
            zIsFinished = zIsFinished || edgeEffect3.isFinished();
        }
        if (!edgeEffect.isFinished() && c1.c.e(j) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float fE2 = c1.c.e(j);
            if (edgeEffect instanceof j0) {
                j0 j0Var4 = (j0) edgeEffect;
                float f15 = j0Var4.f33098b + fE2;
                j0Var4.f33098b = f15;
                if (Math.abs(f15) > j0Var4.f33097a) {
                    j0Var4.onRelease();
                }
            } else {
                edgeEffect.onRelease();
            }
            zIsFinished = zIsFinished || edgeEffect.isFinished();
        }
        if (!zIsFinished && !z2) {
            z12 = false;
        }
        if (z12) {
            i();
        }
        return c1.c.g(jA3, j12);
    }

    @Override // u.e1
    public final boolean c() {
        List list = this.f33064g;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (!((Build.VERSION.SDK_INT >= 31 ? h.f33088a.b((EdgeEffect) list.get(i4)) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x0108  */
    /* JADX WARN: Code duplicated, block: B:74:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x0116  */
    /* JADX WARN: Code duplicated, block: B:77:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x013e  */
    @Override // u.e1
    public final Object d(long j, v.n1 n1Var, ag.c cVar) {
        b bVar;
        float fB;
        int i4;
        EdgeEffect edgeEffect;
        float fB2;
        int i10;
        float fC;
        int i11;
        EdgeEffect edgeEffect2;
        float fB3;
        int i12;
        long jD;
        d dVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i13 = bVar.f33052e;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                bVar.f33052e = i13 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, (cg.c) cVar);
            }
        } else {
            bVar = new b(this, (cg.c) cVar);
        }
        Object objInvoke = bVar.f33050c;
        Object obj = bg.a.f2840a;
        int i14 = bVar.f33052e;
        vf.r rVar = vf.r.f34459a;
        if (i14 == 0) {
            n5.y(objInvoke);
            if (c1.f.e(this.f33072p)) {
                Object pVar = new m2.p(j);
                bVar.f33052e = 1;
                if (n1Var.invoke(pVar, bVar) != obj) {
                    return rVar;
                }
            } else {
                float fB4 = m2.p.b(j);
                h hVar = h.f33088a;
                if (fB4 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    int i15 = Build.VERSION.SDK_INT;
                    EdgeEffect edgeEffect3 = this.f33062e;
                    if ((i15 >= 31 ? hVar.b(edgeEffect3) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        int iQ = x2.q(m2.p.b(j));
                        if (i15 >= 31 || edgeEffect3.isFinished()) {
                            edgeEffect3.onAbsorb(iQ);
                        }
                        fB = m2.p.b(j);
                    } else if (m2.p.b(j) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        i4 = Build.VERSION.SDK_INT;
                        edgeEffect = this.f33063f;
                        if (i4 >= 31) {
                            fB2 = hVar.b(edgeEffect);
                        } else {
                            fB2 = 0.0f;
                        }
                        if (fB2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            fB = 0.0f;
                        } else {
                            i10 = -x2.q(m2.p.b(j));
                            if (i4 < 31 || edgeEffect.isFinished()) {
                                edgeEffect.onAbsorb(i10);
                            }
                            fB = m2.p.b(j);
                        }
                    } else {
                        fB = 0.0f;
                    }
                } else if (m2.p.b(j) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    i4 = Build.VERSION.SDK_INT;
                    edgeEffect = this.f33063f;
                    if (i4 >= 31) {
                        fB2 = hVar.b(edgeEffect);
                    } else {
                        fB2 = 0.0f;
                    }
                    if (fB2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        fB = 0.0f;
                    } else {
                        i10 = -x2.q(m2.p.b(j));
                        if (i4 < 31) {
                            edgeEffect.onAbsorb(i10);
                        } else {
                            edgeEffect.onAbsorb(i10);
                        }
                        fB = m2.p.b(j);
                    }
                } else {
                    fB = 0.0f;
                }
                if (m2.p.c(j) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    int i16 = Build.VERSION.SDK_INT;
                    EdgeEffect edgeEffect4 = this.f33060c;
                    if ((i16 >= 31 ? hVar.b(edgeEffect4) : 0.0f) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        int iQ2 = x2.q(m2.p.c(j));
                        if (i16 >= 31 || edgeEffect4.isFinished()) {
                            edgeEffect4.onAbsorb(iQ2);
                        }
                        fC = m2.p.c(j);
                    } else if (m2.p.c(j) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        i11 = Build.VERSION.SDK_INT;
                        edgeEffect2 = this.f33061d;
                        if (i11 >= 31) {
                            fB3 = hVar.b(edgeEffect2);
                        } else {
                            fB3 = 0.0f;
                        }
                        if (fB3 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            fC = 0.0f;
                        } else {
                            i12 = -x2.q(m2.p.c(j));
                            if (i11 < 31 || edgeEffect2.isFinished()) {
                                edgeEffect2.onAbsorb(i12);
                            }
                            fC = m2.p.c(j);
                        }
                    } else {
                        fC = 0.0f;
                    }
                } else if (m2.p.c(j) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    i11 = Build.VERSION.SDK_INT;
                    edgeEffect2 = this.f33061d;
                    if (i11 >= 31) {
                        fB3 = hVar.b(edgeEffect2);
                    } else {
                        fB3 = 0.0f;
                    }
                    if (fB3 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        fC = 0.0f;
                    } else {
                        i12 = -x2.q(m2.p.c(j));
                        if (i11 < 31) {
                            edgeEffect2.onAbsorb(i12);
                        } else {
                            edgeEffect2.onAbsorb(i12);
                        }
                        fC = m2.p.c(j);
                    }
                } else {
                    fC = 0.0f;
                }
                long jA = j3.a(fB, fC);
                if (jA != m2.p.f28126b) {
                    i();
                }
                jD = m2.p.d(j, jA);
                Object pVar2 = new m2.p(jD);
                bVar.f33048a = this;
                bVar.f33049b = jD;
                bVar.f33052e = 2;
                objInvoke = n1Var.invoke(pVar2, bVar);
                if (objInvoke != obj) {
                    dVar = this;
                }
            }
            return obj;
        }
        if (i14 == 1) {
            n5.y(objInvoke);
            return rVar;
        }
        if (i14 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jD = bVar.f33049b;
        dVar = bVar.f33048a;
        n5.y(objInvoke);
        long jD2 = m2.p.d(jD, ((m2.p) objInvoke).f28128a);
        dVar.f33071o = false;
        if (m2.p.b(jD2) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            EdgeEffect edgeEffect5 = dVar.f33062e;
            int iQ3 = x2.q(m2.p.b(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect5.isFinished()) {
                edgeEffect5.onAbsorb(iQ3);
            }
        } else if (m2.p.b(jD2) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            EdgeEffect edgeEffect6 = dVar.f33063f;
            int i17 = -x2.q(m2.p.b(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect6.isFinished()) {
                edgeEffect6.onAbsorb(i17);
            }
        }
        if (m2.p.c(jD2) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            EdgeEffect edgeEffect7 = dVar.f33060c;
            int iQ4 = x2.q(m2.p.c(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect7.isFinished()) {
                edgeEffect7.onAbsorb(iQ4);
            }
        } else if (m2.p.c(jD2) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            EdgeEffect edgeEffect8 = dVar.f33061d;
            int i18 = -x2.q(m2.p.c(jD2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect8.isFinished()) {
                edgeEffect8.onAbsorb(i18);
            }
        }
        if (jD2 != m2.p.f28126b) {
            dVar.i();
        }
        dVar.e();
        return rVar;
    }

    public final void e() {
        List list = this.f33064g;
        int size = list.size();
        boolean z2 = false;
        for (int i4 = 0; i4 < size; i4++) {
            EdgeEffect edgeEffect = (EdgeEffect) list.get(i4);
            edgeEffect.onRelease();
            z2 = edgeEffect.isFinished() || z2;
        }
        if (z2) {
            i();
        }
    }

    public final boolean f(s1.h0 h0Var, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-c1.f.d(this.f33072p), (-c1.f.b(this.f33072p)) + h0Var.W(this.f33058a.f33057b.f35255d));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean g(s1.h0 h0Var, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-c1.f.b(this.f33072p), h0Var.W(this.f33058a.f33057b.b(h0Var.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean h(s1.h0 h0Var, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iQ = x2.q(c1.f.d(this.f33072p));
        float fC = this.f33058a.f33057b.c(h0Var.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, h0Var.W(fC) + (-iQ));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final void i() {
        if (this.f33070n) {
            int i4 = this.f33068l;
            l0.x0 x0Var = this.f33069m;
            if (i4 == x0Var.h()) {
                x0Var.i(x0Var.h() + 1);
            }
        }
    }

    public final float j(long j, long j10) {
        float fD = c1.c.d(j10) / c1.f.d(this.f33072p);
        float fC = -(c1.c.e(j) / c1.f.b(this.f33072p));
        float f10 = 1 - fD;
        int i4 = Build.VERSION.SDK_INT;
        h hVar = h.f33088a;
        EdgeEffect edgeEffect = this.f33061d;
        if (i4 >= 31) {
            fC = hVar.c(edgeEffect, fC, f10);
        } else {
            edgeEffect.onPull(fC, f10);
        }
        return (Build.VERSION.SDK_INT >= 31 ? hVar.b(edgeEffect) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? c1.f.b(this.f33072p) * (-fC) : c1.c.e(j);
    }

    public final float k(long j, long j10) {
        float fE = c1.c.e(j10) / c1.f.b(this.f33072p);
        float fD = c1.c.d(j) / c1.f.d(this.f33072p);
        float f10 = 1 - fE;
        int i4 = Build.VERSION.SDK_INT;
        h hVar = h.f33088a;
        EdgeEffect edgeEffect = this.f33062e;
        if (i4 >= 31) {
            fD = hVar.c(edgeEffect, fD, f10);
        } else {
            edgeEffect.onPull(fD, f10);
        }
        return (Build.VERSION.SDK_INT >= 31 ? hVar.b(edgeEffect) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? c1.f.d(this.f33072p) * fD : c1.c.d(j);
    }

    public final float l(long j, long j10) {
        float fE = c1.c.e(j10) / c1.f.b(this.f33072p);
        float fC = -(c1.c.d(j) / c1.f.d(this.f33072p));
        int i4 = Build.VERSION.SDK_INT;
        h hVar = h.f33088a;
        EdgeEffect edgeEffect = this.f33063f;
        if (i4 >= 31) {
            fC = hVar.c(edgeEffect, fC, fE);
        } else {
            edgeEffect.onPull(fC, fE);
        }
        return (Build.VERSION.SDK_INT >= 31 ? hVar.b(edgeEffect) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? c1.f.d(this.f33072p) * (-fC) : c1.c.d(j);
    }

    public final float m(long j, long j10) {
        float fD = c1.c.d(j10) / c1.f.d(this.f33072p);
        float fE = c1.c.e(j) / c1.f.b(this.f33072p);
        int i4 = Build.VERSION.SDK_INT;
        h hVar = h.f33088a;
        EdgeEffect edgeEffect = this.f33060c;
        if (i4 >= 31) {
            fE = hVar.c(edgeEffect, fE, fD);
        } else {
            edgeEffect.onPull(fE, fD);
        }
        return (Build.VERSION.SDK_INT >= 31 ? hVar.b(edgeEffect) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? c1.f.b(this.f33072p) * fE : c1.c.e(j);
    }
}
