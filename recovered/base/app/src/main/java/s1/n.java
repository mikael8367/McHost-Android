package s1;

import com.google.android.gms.internal.ads.c10;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends x0.n {
    public final int J = f.m(this);
    public x0.n K;

    @Override // x0.n
    public final void q0() {
        super.q0();
        for (x0.n nVar = this.K; nVar != null; nVar = nVar.f35306f) {
            nVar.y0(this.D);
            if (!nVar.I) {
                nVar.q0();
            }
        }
    }

    @Override // x0.n
    public final void r0() {
        for (x0.n nVar = this.K; nVar != null; nVar = nVar.f35306f) {
            nVar.r0();
        }
        super.r0();
    }

    @Override // x0.n
    public final void v0() {
        super.v0();
        for (x0.n nVar = this.K; nVar != null; nVar = nVar.f35306f) {
            nVar.v0();
        }
    }

    @Override // x0.n
    public final void w0() {
        for (x0.n nVar = this.K; nVar != null; nVar = nVar.f35306f) {
            nVar.w0();
        }
        super.w0();
    }

    @Override // x0.n
    public final void x0() {
        super.x0();
        for (x0.n nVar = this.K; nVar != null; nVar = nVar.f35306f) {
            nVar.x0();
        }
    }

    @Override // x0.n
    public final void y0(w0 w0Var) {
        this.D = w0Var;
        for (x0.n nVar = this.K; nVar != null; nVar = nVar.f35306f) {
            nVar.y0(w0Var);
        }
    }

    public final void z0(x0.n nVar) {
        x0.n nVar2;
        x0.n nVar3 = nVar.f35301a;
        if (nVar3 != nVar) {
            x0.n nVar4 = nVar.f35305e;
            if (nVar3 != this.f35301a || !kotlin.jvm.internal.m.a(nVar4, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (nVar3.I) {
            throw new IllegalStateException("Cannot delegate to an already attached node");
        }
        nVar3.f35301a = this.f35301a;
        int i4 = this.f35303c;
        int iN = f.n(nVar3);
        nVar3.f35303c = iN;
        int i10 = this.f35303c;
        int i11 = iN & 2;
        if (i11 != 0 && (i10 & 2) != 0 && !(this instanceof y)) {
            throw new IllegalStateException(("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + nVar3).toString());
        }
        nVar3.f35306f = this.K;
        this.K = nVar3;
        nVar3.f35305e = this;
        int i12 = iN | i10;
        this.f35303c = i12;
        if (i10 != i12) {
            x0.n nVar5 = this.f35301a;
            if (nVar5 == this) {
                this.f35304d = i12;
            }
            if (this.I) {
                x0.n nVar6 = this;
                while (nVar6 != null) {
                    i12 |= nVar6.f35303c;
                    nVar6.f35303c = i12;
                    if (nVar6 == nVar5) {
                        break;
                    } else {
                        nVar6 = nVar6.f35305e;
                    }
                }
                int i13 = i12 | ((nVar6 == null || (nVar2 = nVar6.f35306f) == null) ? 0 : nVar2.f35304d);
                while (nVar6 != null) {
                    i13 |= nVar6.f35303c;
                    nVar6.f35304d = i13;
                    nVar6 = nVar6.f35305e;
                }
            }
        }
        if (this.I) {
            if (i11 == 0 || (i4 & 2) != 0) {
                y0(this.D);
            } else {
                c10 c10Var = f.A(this).S;
                this.f35301a.y0(null);
                c10Var.h();
            }
            nVar3.q0();
            nVar3.w0();
            f.h(nVar3);
        }
    }
}
