package androidx.compose.foundation.text.modifiers;

import a2.b0;
import cf.e1;
import com.google.android.recaptcha.internal.a;
import e0.e;
import e0.p;
import f2.h;
import kj.d;
import kotlin.jvm.internal.m;
import s.f0;
import s1.f;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleElement extends s0 {
    public final int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f1172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f1173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1176f;

    public TextStringSimpleElement(String str, b0 b0Var, h hVar, int i4, boolean z2, int i10, int i11) {
        this.f1171a = str;
        this.f1172b = b0Var;
        this.f1173c = hVar;
        this.f1174d = i4;
        this.f1175e = z2;
        this.f1176f = i10;
        this.C = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return m.a(this.f1171a, textStringSimpleElement.f1171a) && m.a(this.f1172b, textStringSimpleElement.f1172b) && m.a(this.f1173c, textStringSimpleElement.f1173c) && this.f1174d == textStringSimpleElement.f1174d && this.f1175e == textStringSimpleElement.f1175e && this.f1176f == textStringSimpleElement.f1176f && this.C == textStringSimpleElement.C;
    }

    @Override // s1.s0
    public final n f() {
        return new p(this.f1171a, this.f1172b, this.f1173c, this.f1174d, this.f1175e, this.f1176f, this.C);
    }

    @Override // s1.s0
    public final int hashCode() {
        return (((f0.f(a.u(this.f1174d, (this.f1173c.hashCode() + ((this.f1172b.hashCode() + (this.f1171a.hashCode() * 31)) * 31)) * 31, 31), 31, this.f1175e) + this.f1176f) * 31) + this.C) * 31;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // s1.s0
    public final void m(n nVar) {
        boolean z2;
        String str;
        String str2;
        boolean z8;
        boolean z10;
        int i4;
        int i10;
        int i11;
        int i12;
        boolean z11;
        boolean z12;
        h hVar;
        h hVar2;
        int i13;
        int i14;
        p pVar = (p) nVar;
        pVar.getClass();
        b0 b0Var = pVar.K;
        boolean z13 = true;
        b0 b0Var2 = this.f1172b;
        if (b0Var2 != b0Var) {
            if (!b0Var2.f61a.b(b0Var.f61a)) {
                z2 = true;
            }
            str = pVar.J;
            str2 = this.f1171a;
            if (m.a(str, str2)) {
                z8 = false;
            } else {
                pVar.J = str2;
                pVar.T.setValue(null);
                z8 = true;
            }
            z10 = !pVar.K.c(b0Var2);
            pVar.K = b0Var2;
            i4 = pVar.P;
            i10 = this.C;
            if (i4 != i10) {
                pVar.P = i10;
                z10 = true;
            }
            i11 = pVar.O;
            i12 = this.f1176f;
            if (i11 != i12) {
                pVar.O = i12;
                z10 = true;
            }
            z11 = pVar.N;
            z12 = this.f1175e;
            if (z11 != z12) {
                pVar.N = z12;
                z10 = true;
            }
            hVar = pVar.L;
            hVar2 = this.f1173c;
            if (!m.a(hVar, hVar2)) {
                pVar.L = hVar2;
                z10 = true;
            }
            i13 = pVar.M;
            i14 = this.f1174d;
            if (i13 == i14) {
                z13 = z10;
            } else {
                pVar.M = i14;
            }
            if (pVar.I) {
                if (z8 || (z2 && pVar.S != null)) {
                    f.v(pVar);
                }
                if (z8 || z13) {
                    e eVarZ0 = pVar.z0();
                    String str3 = pVar.J;
                    b0 b0Var3 = pVar.K;
                    h hVar3 = pVar.L;
                    int i15 = pVar.M;
                    boolean z14 = pVar.N;
                    int i16 = pVar.O;
                    int i17 = pVar.P;
                    eVarZ0.f20386a = str3;
                    eVarZ0.f20387b = b0Var3;
                    eVarZ0.f20388c = hVar3;
                    eVarZ0.f20389d = i15;
                    eVarZ0.f20390e = z14;
                    eVarZ0.f20391f = i16;
                    eVarZ0.f20392g = i17;
                    eVarZ0.j = null;
                    eVarZ0.f20398n = null;
                    eVarZ0.f20399o = null;
                    eVarZ0.f20401q = -1;
                    eVarZ0.f20402r = -1;
                    eVarZ0.f20400p = d.j(0, 0);
                    eVarZ0.f20396l = e1.a(0, 0);
                    eVarZ0.f20395k = false;
                    f.u(pVar);
                    f.t(pVar);
                }
                if (z2) {
                    f.t(pVar);
                }
            }
            return;
        }
        b0Var2.getClass();
        z2 = false;
        str = pVar.J;
        str2 = this.f1171a;
        if (m.a(str, str2)) {
            z8 = false;
        } else {
            pVar.J = str2;
            pVar.T.setValue(null);
            z8 = true;
        }
        z10 = !pVar.K.c(b0Var2);
        pVar.K = b0Var2;
        i4 = pVar.P;
        i10 = this.C;
        if (i4 != i10) {
            pVar.P = i10;
            z10 = true;
        }
        i11 = pVar.O;
        i12 = this.f1176f;
        if (i11 != i12) {
            pVar.O = i12;
            z10 = true;
        }
        z11 = pVar.N;
        z12 = this.f1175e;
        if (z11 != z12) {
            pVar.N = z12;
            z10 = true;
        }
        hVar = pVar.L;
        hVar2 = this.f1173c;
        if (!m.a(hVar, hVar2)) {
            pVar.L = hVar2;
            z10 = true;
        }
        i13 = pVar.M;
        i14 = this.f1174d;
        if (i13 == i14) {
            z13 = z10;
        } else {
            pVar.M = i14;
        }
        if (pVar.I) {
            return;
        }
        if (z8) {
            f.v(pVar);
        } else {
            f.v(pVar);
        }
        if (z8) {
            e eVarZ1 = pVar.z0();
            String str4 = pVar.J;
            b0 b0Var4 = pVar.K;
            h hVar4 = pVar.L;
            int i18 = pVar.M;
            boolean z15 = pVar.N;
            int i19 = pVar.O;
            int i110 = pVar.P;
            eVarZ1.f20386a = str4;
            eVarZ1.f20387b = b0Var4;
            eVarZ1.f20388c = hVar4;
            eVarZ1.f20389d = i18;
            eVarZ1.f20390e = z15;
            eVarZ1.f20391f = i19;
            eVarZ1.f20392g = i110;
            eVarZ1.j = null;
            eVarZ1.f20398n = null;
            eVarZ1.f20399o = null;
            eVarZ1.f20401q = -1;
            eVarZ1.f20402r = -1;
            eVarZ1.f20400p = d.j(0, 0);
            eVarZ1.f20396l = e1.a(0, 0);
            eVarZ1.f20395k = false;
            f.u(pVar);
            f.t(pVar);
        } else {
            e eVarZ2 = pVar.z0();
            String str5 = pVar.J;
            b0 b0Var5 = pVar.K;
            h hVar5 = pVar.L;
            int i111 = pVar.M;
            boolean z16 = pVar.N;
            int i112 = pVar.O;
            int i113 = pVar.P;
            eVarZ2.f20386a = str5;
            eVarZ2.f20387b = b0Var5;
            eVarZ2.f20388c = hVar5;
            eVarZ2.f20389d = i111;
            eVarZ2.f20390e = z16;
            eVarZ2.f20391f = i112;
            eVarZ2.f20392g = i113;
            eVarZ2.j = null;
            eVarZ2.f20398n = null;
            eVarZ2.f20399o = null;
            eVarZ2.f20401q = -1;
            eVarZ2.f20402r = -1;
            eVarZ2.f20400p = d.j(0, 0);
            eVarZ2.f20396l = e1.a(0, 0);
            eVarZ2.f20395k = false;
            f.u(pVar);
            f.t(pVar);
        }
        if (z2) {
            f.t(pVar);
        }
    }
}
