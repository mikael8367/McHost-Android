package r4;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class x extends v implements Iterable, lg.a {
    public static final /* synthetic */ int I = 0;
    public final q.v E;
    public int F;
    public String G;
    public String H;

    public x(z zVar) {
        super(zVar);
        this.E = new q.v(0);
    }

    @Override // r4.v
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof x) || !super.equals(obj)) {
            return false;
        }
        q.v vVar = this.E;
        int iG = vVar.g();
        x xVar = (x) obj;
        q.v vVar2 = xVar.E;
        if (iG != vVar2.g() || this.F != xVar.F) {
            return false;
        }
        for (v vVar3 : (rg.a) rg.l.B(new kotlin.jvm.internal.b(vVar, 2))) {
            if (!vVar3.equals(vVar2.d(vVar3.f31393f))) {
                return false;
            }
        }
        return true;
    }

    @Override // r4.v
    public final u f(ze.f fVar) {
        u uVarF = super.f(fVar);
        ArrayList arrayList = new ArrayList();
        w wVar = new w(this);
        while (wVar.hasNext()) {
            u uVarF2 = ((v) wVar.next()).f(fVar);
            if (uVarF2 != null) {
                arrayList.add(uVarF2);
            }
        }
        return (u) wf.m.v0(wf.l.H(new u[]{uVarF, (u) wf.m.v0(arrayList)}));
    }

    public final v g(int i4, boolean z2) {
        x xVar;
        v vVar = (v) this.E.d(i4);
        if (vVar != null) {
            return vVar;
        }
        if (!z2 || (xVar = this.f31389b) == null) {
            return null;
        }
        return xVar.g(i4, true);
    }

    public final v h(String route, boolean z2) {
        x xVar;
        Object next;
        kotlin.jvm.internal.m.f(route, "route");
        int iHashCode = "android-app://androidx.navigation/".concat(route).hashCode();
        q.v vVar = this.E;
        v vVar2 = (v) vVar.d(iHashCode);
        if (vVar2 == null) {
            Iterator it = ((rg.a) rg.l.B(new kotlin.jvm.internal.b(vVar, 2))).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((v) next).e(route) == null);
            vVar2 = (v) next;
        }
        if (vVar2 != null) {
            return vVar2;
        }
        if (!z2 || (xVar = this.f31389b) == null || sg.k.s0(route)) {
            return null;
        }
        return xVar.h(route, true);
    }

    @Override // r4.v
    public final int hashCode() {
        int iE = this.F;
        q.v vVar = this.E;
        int iG = vVar.g();
        for (int i4 = 0; i4 < iG; i4++) {
            iE = (((iE * 31) + vVar.e(i4)) * 31) + ((v) vVar.h(i4)).hashCode();
        }
        return iE;
    }

    public final u i(ze.f fVar) {
        return super.f(fVar);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new w(this);
    }

    @Override // r4.v
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        String str = this.H;
        v vVarH = (str == null || sg.k.s0(str)) ? null : h(str, true);
        if (vVarH == null) {
            vVarH = g(this.F, true);
        }
        sb2.append(" startDestination=");
        if (vVarH == null) {
            String str2 = this.H;
            if (str2 != null) {
                sb2.append(str2);
            } else {
                String str3 = this.G;
                if (str3 != null) {
                    sb2.append(str3);
                } else {
                    sb2.append("0x" + Integer.toHexString(this.F));
                }
            }
        } else {
            sb2.append("{");
            sb2.append(vVarH.toString());
            sb2.append("}");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "sb.toString()");
        return string;
    }
}
