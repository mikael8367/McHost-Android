package f0;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import android.view.ActionMode;
import cf.ii;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import d0.a2;
import d0.c2;
import d0.d2;
import d0.z1;
import java.util.ArrayList;
import java.util.List;
import t1.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f21361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g2.o f21362b = d2.f19010a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.c f21363c = p0.f21420e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z1 f21364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0.a1 f21365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g2.d0 f21366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t1.y0 f21367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b2 f21368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j1.a f21369i;
    public b1.k j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l0.a1 f21370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f21371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f21372m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f21373n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l0.a1 f21374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final l0.a1 f21375p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21376q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g2.u f21377r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h1 f21378s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j1 f21379t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final q5.j f21380u;

    public k1(c2 c2Var) {
        this.f21361a = c2Var;
        g2.u uVar = new g2.u((String) null, 0L, 7);
        l0.o0 o0Var = l0.o0.f26392e;
        this.f21365e = l0.p.M(uVar, o0Var);
        this.f21366f = g2.c0.f21826a;
        this.f21370k = l0.p.M(Boolean.TRUE, o0Var);
        long j = c1.c.f2936b;
        this.f21371l = j;
        this.f21373n = j;
        this.f21374o = l0.p.M(null, o0Var);
        this.f21375p = l0.p.M(null, o0Var);
        this.f21376q = -1;
        this.f21377r = new g2.u((String) null, 0L, 7);
        this.f21379t = new j1(this, 1);
        this.f21380u = new q5.j(this, 10);
    }

    public static final long a(k1 k1Var, g2.u uVar, long j, boolean z2, boolean z8, t tVar, boolean z10) {
        a2 a2VarD;
        long j10;
        s sVar;
        j1.a aVar;
        int i4;
        z1 z1Var = k1Var.f21364d;
        if (z1Var == null || (a2VarD = z1Var.d()) == null) {
            return a2.a0.f50b;
        }
        g2.o oVar = k1Var.f21362b;
        long j11 = uVar.f21873b;
        a2.g gVar = uVar.f21872a;
        int i10 = a2.a0.f51c;
        long jB = cf.e1.b(oVar.e((int) (j11 >> 32)), k1Var.f21362b.e((int) (j11 & 4294967295L)));
        int iB = a2VarD.b(false, j);
        int i11 = (z8 || z2) ? iB : (int) (jB >> 32);
        int i12 = (!z8 || z2) ? iB : (int) (jB & 4294967295L);
        h1 h1Var = k1Var.f21378s;
        int i13 = (z2 || h1Var == null || (i4 = k1Var.f21376q) == -1) ? -1 : i4;
        a2.y yVar = a2VarD.f18967a;
        if (z2) {
            j10 = 4294967295L;
            sVar = null;
        } else {
            j10 = 4294967295L;
            int i14 = (int) (jB >> 32);
            r rVar = new r(y0.u(yVar, i14), i14, 1L);
            int i15 = (int) (jB & 4294967295L);
            sVar = new s(rVar, new r(y0.u(yVar, i15), i15, 1L), a2.a0.f(jB));
        }
        h1 h1Var2 = new h1(z8, 1, 1, sVar, new q(1L, 1, i11, i12, i13, yVar));
        if (!h1Var2.l(h1Var)) {
            return j11;
        }
        k1Var.f21378s = h1Var2;
        k1Var.f21376q = iB;
        s sVarA = tVar.a(h1Var2);
        long jB2 = cf.e1.b(k1Var.f21362b.b(sVarA.f21439a.f21433b), k1Var.f21362b.b(sVarA.f21440b.f21433b));
        if (a2.a0.a(jB2, j11)) {
            return j11;
        }
        boolean z11 = a2.a0.f(jB2) != a2.a0.f(j11) && a2.a0.a(cf.e1.b((int) (jB2 & j10), (int) (jB2 >> 32)), j11);
        boolean z12 = a2.a0.b(jB2) && a2.a0.b(j11);
        if (z10 && gVar.f79a.length() > 0 && !z11 && !z12 && (aVar = k1Var.f21369i) != null) {
            ((j1.b) aVar).a();
        }
        g2.u uVarC = c(gVar, jB2);
        k1Var.f21363c.invoke(uVarC);
        k1Var.l(a2.a0.b(uVarC.f21873b) ? d0.s0.f19200c : d0.s0.f19199b);
        z1 z1Var2 = k1Var.f21364d;
        if (z1Var2 != null) {
            z1Var2.f19283q.setValue(Boolean.valueOf(z10));
        }
        z1 z1Var3 = k1Var.f21364d;
        if (z1Var3 != null) {
            z1Var3.f19279m.setValue(Boolean.valueOf(y0.w(k1Var, true)));
        }
        z1 z1Var4 = k1Var.f21364d;
        if (z1Var4 == null) {
            return jB2;
        }
        z1Var4.f19280n.setValue(Boolean.valueOf(y0.w(k1Var, false)));
        return jB2;
    }

    public static g2.u c(a2.g gVar, long j) {
        return new g2.u(gVar, j, (a2.a0) null);
    }

    public final void b(boolean z2) {
        if (a2.a0.b(i().f21873b)) {
            return;
        }
        t1.y0 y0Var = this.f21367g;
        if (y0Var != null) {
            ((t1.h) y0Var).a(ii.n(i()));
        }
        if (z2) {
            int iD = a2.a0.d(i().f21873b);
            this.f21363c.invoke(c(i().f21872a, cf.e1.b(iD, iD)));
            l(d0.s0.f19198a);
        }
    }

    public final void d() {
        if (a2.a0.b(i().f21873b)) {
            return;
        }
        t1.y0 y0Var = this.f21367g;
        if (y0Var != null) {
            ((t1.h) y0Var).a(ii.n(i()));
        }
        a2.g gVarP = ii.p(i(), i().f21872a.f79a.length());
        a2.g gVarO = ii.o(i(), i().f21872a.f79a.length());
        a2.d dVar = new a2.d(gVarP);
        dVar.b(gVarO);
        a2.g gVarC = dVar.c();
        int iE = a2.a0.e(i().f21873b);
        this.f21363c.invoke(c(gVarC, cf.e1.b(iE, iE)));
        l(d0.s0.f19198a);
        this.f21361a.f18997e = true;
    }

    public final void e(c1.c cVar) {
        if (!a2.a0.b(i().f21873b)) {
            z1 z1Var = this.f21364d;
            a2 a2VarD = z1Var != null ? z1Var.d() : null;
            int iD = (cVar == null || a2VarD == null) ? a2.a0.d(i().f21873b) : this.f21362b.b(a2VarD.b(true, cVar.f2940a));
            this.f21363c.invoke(g2.u.a(i(), null, cf.e1.b(iD, iD), 5));
        }
        l((cVar == null || i().f21872a.f79a.length() <= 0) ? d0.s0.f19198a : d0.s0.f19200c);
        n(false);
    }

    public final void f(boolean z2) {
        b1.k kVar;
        z1 z1Var = this.f21364d;
        if (z1Var != null && !z1Var.b() && (kVar = this.j) != null) {
            kVar.a();
        }
        this.f21377r = i();
        n(z2);
        l(d0.s0.f19199b);
    }

    public final c1.c g() {
        return (c1.c) this.f21375p.getValue();
    }

    public final long h(boolean z2) {
        a2 a2VarD;
        long j;
        z1 z1Var = this.f21364d;
        if (z1Var == null || (a2VarD = z1Var.d()) == null) {
            return c1.c.f2938d;
        }
        a2.y yVar = a2VarD.f18967a;
        z1 z1Var2 = this.f21364d;
        a2.g gVar = z1Var2 != null ? (a2.g) z1Var2.f19268a.f19065b : null;
        if (gVar == null) {
            return c1.c.f2938d;
        }
        if (!kotlin.jvm.internal.m.a(gVar.f79a, yVar.f155a.f146a.f79a)) {
            return c1.c.f2938d;
        }
        g2.u uVarI = i();
        if (z2) {
            long j10 = uVarI.f21873b;
            int i4 = a2.a0.f51c;
            j = j10 >> 32;
        } else {
            long j11 = uVarI.f21873b;
            int i10 = a2.a0.f51c;
            j = j11 & 4294967295L;
        }
        return y0.t(yVar, this.f21362b.e((int) j), z2, a2.a0.f(i().f21873b));
    }

    public final g2.u i() {
        return (g2.u) this.f21365e.getValue();
    }

    public final void j() {
        b2 b2Var = this.f21368h;
        if ((b2Var != null ? ((t1.o0) b2Var).f32630d : 0) != 1 || b2Var == null) {
            return;
        }
        t1.o0 o0Var = (t1.o0) b2Var;
        o0Var.f32630d = 2;
        ActionMode actionMode = o0Var.f32628b;
        if (actionMode != null) {
            actionMode.finish();
        }
        o0Var.f32628b = null;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    public final void k() {
        int i4;
        Spanned spanned;
        char c10;
        int i10;
        t1.y0 y0Var = this.f21367g;
        if (y0Var != null) {
            ClipData primaryClip = ((t1.h) y0Var).f32582a.getPrimaryClip();
            a2.g gVar = null;
            if (primaryClip == null || primaryClip.getItemCount() <= 0) {
                gVar = null;
            } else {
                int i11 = 0;
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt != null ? itemAt.getText() : null;
                if (text != null) {
                    char c11 = 6;
                    if (text instanceof Spanned) {
                        Spanned spanned2 = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned2.getSpans(0, text.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        kotlin.jvm.internal.m.f(annotationArr, "<this>");
                        int length = annotationArr.length - 1;
                        if (length >= 0) {
                            int i12 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i12];
                                if (kotlin.jvm.internal.m.a(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned2.getSpanStart(annotation);
                                    int spanEnd = spanned2.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    Parcel parcelObtain = Parcel.obtain();
                                    byte[] bArrDecode = Base64.decode(value, i11);
                                    parcelObtain.unmarshall(bArrDecode, i11, bArrDecode.length);
                                    parcelObtain.setDataPosition(i11);
                                    long j = d1.u.f19349g;
                                    long j10 = j;
                                    long jM = m2.n.f28123c;
                                    long jM2 = jM;
                                    f2.s sVar = null;
                                    f2.o oVar = null;
                                    f2.p pVar = null;
                                    String string = null;
                                    l2.a aVar = null;
                                    l2.p pVar2 = null;
                                    l2.j jVar = null;
                                    d1.l0 l0Var = null;
                                    while (true) {
                                        if (parcelObtain.dataAvail() > 1) {
                                            byte b10 = parcelObtain.readByte();
                                            if (b10 != 1) {
                                                i4 = i11;
                                                spanned = spanned2;
                                                int i13 = 2;
                                                if (b10 != 2) {
                                                    i12 = i12;
                                                    if (b10 == 3) {
                                                        if (parcelObtain.dataAvail() < 4) {
                                                            c10 = 6;
                                                            break;
                                                        }
                                                        sVar = new f2.s(parcelObtain.readInt());
                                                        i11 = i4;
                                                        spanned2 = spanned;
                                                        i12 = i12;
                                                        c11 = 6;
                                                    } else if (b10 == 4) {
                                                        if (parcelObtain.dataAvail() < 1) {
                                                            c10 = 6;
                                                            break;
                                                        }
                                                        byte b11 = parcelObtain.readByte();
                                                        oVar = new f2.o((b11 != 0 && b11 == 1) ? 1 : i4);
                                                        i11 = i4;
                                                        spanned2 = spanned;
                                                        i12 = i12;
                                                        c11 = 6;
                                                    } else if (b10 != 5) {
                                                        c10 = 6;
                                                        if (b10 == 6) {
                                                            string = parcelObtain.readString();
                                                        } else if (b10 == 7) {
                                                            if (parcelObtain.dataAvail() < 5) {
                                                                break;
                                                            }
                                                            byte b12 = parcelObtain.readByte();
                                                            long j11 = b12 == 1 ? 4294967296L : b12 == 2 ? 8589934592L : 0L;
                                                            jM2 = m2.o.a(j11, 0L) ? m2.n.f28123c : cf.g1.m(parcelObtain.readFloat(), j11);
                                                        } else if (b10 == 8) {
                                                            if (parcelObtain.dataAvail() < 4) {
                                                                break;
                                                            } else {
                                                                aVar = new l2.a(parcelObtain.readFloat());
                                                            }
                                                        } else if (b10 == 9) {
                                                            if (parcelObtain.dataAvail() < 8) {
                                                                break;
                                                            } else {
                                                                pVar2 = new l2.p(parcelObtain.readFloat(), parcelObtain.readFloat());
                                                            }
                                                        } else if (b10 == 10) {
                                                            if (parcelObtain.dataAvail() < 8) {
                                                                break;
                                                            }
                                                            j10 = parcelObtain.readLong();
                                                            int i14 = d1.u.f19350h;
                                                        } else if (b10 == 11) {
                                                            if (parcelObtain.dataAvail() < 4) {
                                                                break;
                                                            }
                                                            int i15 = parcelObtain.readInt();
                                                            int i16 = (i15 & 2) != 0 ? 1 : i4;
                                                            int i17 = (i15 & 1) != 0 ? 1 : i4;
                                                            l2.j jVar2 = l2.j.f26518d;
                                                            l2.j jVar3 = l2.j.f26517c;
                                                            if (i16 != 0 && i17 != 0) {
                                                                List listF = th.F(jVar2, jVar3);
                                                                Integer numValueOf = Integer.valueOf(i4);
                                                                int size = listF.size();
                                                                for (int i18 = i4; i18 < size; i18++) {
                                                                    numValueOf = Integer.valueOf(numValueOf.intValue() | ((l2.j) listF.get(i18)).f26519a);
                                                                }
                                                                jVar = new l2.j(numValueOf.intValue());
                                                            } else if (i16 != 0) {
                                                                jVar = jVar2;
                                                            } else {
                                                                jVar = i17 != 0 ? jVar3 : l2.j.f26516b;
                                                            }
                                                        } else if (b10 == 12) {
                                                            if (parcelObtain.dataAvail() < 20) {
                                                                break;
                                                            }
                                                            long j12 = parcelObtain.readLong();
                                                            int i19 = d1.u.f19350h;
                                                            c11 = 6;
                                                            i11 = i4;
                                                            spanned2 = spanned;
                                                            i12 = i12;
                                                            l0Var = new d1.l0(parcelObtain.readFloat(), j12, d9.a.a(parcelObtain.readFloat(), parcelObtain.readFloat()));
                                                        }
                                                        c11 = 6;
                                                        i11 = i4;
                                                        spanned2 = spanned;
                                                        i12 = i12;
                                                    } else {
                                                        if (parcelObtain.dataAvail() < 1) {
                                                            c10 = 6;
                                                            break;
                                                        }
                                                        byte b13 = parcelObtain.readByte();
                                                        if (b13 == 0) {
                                                            i13 = i4;
                                                        } else if (b13 == 1) {
                                                            i13 = 1;
                                                        } else if (b13 == 3) {
                                                            i13 = 3;
                                                        } else if (b13 != 2) {
                                                            i13 = i4;
                                                        }
                                                        pVar = new f2.p(i13);
                                                        i11 = i4;
                                                        spanned2 = spanned;
                                                        i12 = i12;
                                                        c11 = 6;
                                                    }
                                                } else {
                                                    if (parcelObtain.dataAvail() < 5) {
                                                        i12 = i12;
                                                        c10 = 6;
                                                        break;
                                                    }
                                                    byte b14 = parcelObtain.readByte();
                                                    long j13 = b14 == 1 ? 4294967296L : b14 == 2 ? 8589934592L : 0L;
                                                    jM = m2.o.a(j13, 0L) ? m2.n.f28123c : cf.g1.m(parcelObtain.readFloat(), j13);
                                                    i11 = i4;
                                                    spanned2 = spanned;
                                                    i12 = i12;
                                                    c11 = 6;
                                                }
                                            } else if (parcelObtain.dataAvail() >= 8) {
                                                j = parcelObtain.readLong();
                                                int i20 = d1.u.f19350h;
                                            }
                                        }
                                        i4 = i11;
                                        spanned = spanned2;
                                        c10 = c11;
                                        i12 = i12;
                                        break;
                                    }
                                    arrayList.add(new a2.e(new a2.v(j, jM, sVar, oVar, pVar, (f2.i) null, string, jM2, aVar, pVar2, (h2.b) null, j10, jVar, l0Var, 49152), spanStart, spanEnd));
                                    i10 = i12;
                                } else {
                                    i4 = i11;
                                    spanned = spanned2;
                                    c10 = c11;
                                    i10 = i12;
                                }
                                if (i10 == length) {
                                    break;
                                }
                                i12 = i10 + 1;
                                c11 = c10;
                                i11 = i4;
                                spanned2 = spanned;
                            }
                        }
                        gVar = new a2.g(4, text.toString(), arrayList);
                    } else {
                        gVar = new a2.g(6, text.toString(), null);
                    }
                }
            }
            if (gVar == null) {
                return;
            }
            a2.d dVar = new a2.d(ii.p(i(), i().f21872a.f79a.length()));
            dVar.b(gVar);
            a2.g gVarC = dVar.c();
            a2.g gVarO = ii.o(i(), i().f21872a.f79a.length());
            a2.d dVar2 = new a2.d(gVarC);
            dVar2.b(gVarO);
            a2.g gVarC2 = dVar2.c();
            int length2 = gVar.f79a.length() + a2.a0.e(i().f21873b);
            this.f21363c.invoke(c(gVarC2, cf.e1.b(length2, length2)));
            l(d0.s0.f19198a);
            this.f21361a.f18997e = true;
        }
    }

    public final void l(d0.s0 s0Var) {
        z1 z1Var = this.f21364d;
        if (z1Var != null) {
            if (z1Var.a() == s0Var) {
                z1Var = null;
            }
            if (z1Var != null) {
                z1Var.f19277k.setValue(s0Var);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:76:0x0197  */
    public final void m() {
        d0.h0 h0Var;
        c1.d dVar;
        float fE;
        q1.r rVarC;
        q1.r rVarC2;
        q1.r rVarC3;
        q1.r rVarC4;
        t1.y0 y0Var;
        z1 z1Var = this.f21364d;
        if (z1Var == null || ((Boolean) z1Var.f19283q.getValue()).booleanValue()) {
            boolean z2 = this.f21366f instanceof g2.p;
            d0.h0 h0Var2 = (a2.a0.b(i().f21873b) || z2) ? null : new d0.h0(this, 4);
            boolean zB = a2.a0.b(i().f21873b);
            l0.a1 a1Var = this.f21370k;
            d0.h0 h0Var3 = (zB || !((Boolean) a1Var.getValue()).booleanValue() || z2) ? null : new d0.h0(this, 5);
            if (!((Boolean) a1Var.getValue()).booleanValue() || (y0Var = this.f21367g) == null) {
                h0Var = null;
            } else {
                ClipDescription primaryClipDescription = ((t1.h) y0Var).f32582a.getPrimaryClipDescription();
                if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                    h0Var = new d0.h0(this, 6);
                } else {
                    h0Var = null;
                }
            }
            d0.h0 h0Var4 = a2.a0.c(i().f21873b) != i().f21872a.f79a.length() ? new d0.h0(this, 7) : null;
            b2 b2Var = this.f21368h;
            if (b2Var != null) {
                z1 z1Var2 = this.f21364d;
                if (z1Var2 == null) {
                    h0Var2 = h0Var2;
                    h0Var = h0Var;
                    dVar = c1.d.f2941e;
                } else {
                    z1 z1Var3 = z1Var2.f19282p ? null : z1Var2;
                    if (z1Var3 != null) {
                        int iE = this.f21362b.e((int) (i().f21873b >> 32));
                        int iE2 = this.f21362b.e((int) (i().f21873b & 4294967295L));
                        z1 z1Var4 = this.f21364d;
                        long jQ = (z1Var4 == null || (rVarC4 = z1Var4.c()) == null) ? c1.c.f2936b : rVarC4.Q(h(true));
                        z1 z1Var5 = this.f21364d;
                        long jQ2 = (z1Var5 == null || (rVarC3 = z1Var5.c()) == null) ? c1.c.f2936b : rVarC3.Q(h(false));
                        z1 z1Var6 = this.f21364d;
                        float fE2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (z1Var6 == null || (rVarC2 = z1Var6.c()) == null) {
                            fE = 0.0f;
                        } else {
                            a2 a2VarD = z1Var3.d();
                            fE = c1.c.e(rVarC2.Q(d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, a2VarD != null ? a2VarD.f18967a.c(iE).f2943b : 0.0f)));
                        }
                        z1 z1Var7 = this.f21364d;
                        if (z1Var7 != null && (rVarC = z1Var7.c()) != null) {
                            a2 a2VarD2 = z1Var3.d();
                            fE2 = c1.c.e(rVarC.Q(d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, a2VarD2 != null ? a2VarD2.f18967a.c(iE2).f2943b : 0.0f)));
                        }
                        dVar = new c1.d(Math.min(c1.c.d(jQ), c1.c.d(jQ2)), Math.min(fE, fE2), Math.max(c1.c.d(jQ), c1.c.d(jQ2)), (((m2.b) z1Var3.f19268a.f19067d).b() * 25) + Math.max(c1.c.e(jQ), c1.c.e(jQ2)));
                    } else {
                        h0Var2 = h0Var2;
                        h0Var = h0Var;
                        dVar = c1.d.f2941e;
                    }
                }
                ((t1.o0) b2Var).a(dVar, h0Var2, h0Var, h0Var3, h0Var4);
            }
        }
    }

    public final void n(boolean z2) {
        z1 z1Var = this.f21364d;
        if (z1Var != null) {
            z1Var.f19278l.setValue(Boolean.valueOf(z2));
        }
        if (z2) {
            m();
        } else {
            j();
        }
    }
}
