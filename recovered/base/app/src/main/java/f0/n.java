package f0;

import af.x1;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f21391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f21392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f21395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f21396f;

    public n(Map map, List list, int i4, int i10, boolean z2, s sVar) {
        this.f21391a = map;
        this.f21392b = list;
        this.f21393c = i4;
        this.f21394d = i10;
        this.f21395e = z2;
        this.f21396f = sVar;
        if (list.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + list.size() + '.').toString());
    }

    public static void n(xf.e eVar, s sVar, q qVar, int i4, int i10) {
        s sVar2;
        if (sVar.f21441c) {
            sVar2 = new s(qVar.a(i10), qVar.a(i4), i10 > i4);
        } else {
            sVar2 = new s(qVar.a(i4), qVar.a(i10), i4 > i10);
        }
        if (i4 <= i10) {
            eVar.put(Long.valueOf(qVar.f21424a), sVar2);
        } else {
            throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + sVar2).toString());
        }
    }

    @Override // f0.m0
    public final boolean a() {
        return this.f21395e;
    }

    @Override // f0.m0
    public final q b() {
        return this.f21395e ? j() : g();
    }

    @Override // f0.m0
    public final s c() {
        return this.f21396f;
    }

    @Override // f0.m0
    public final q d() {
        return i() == 1 ? g() : j();
    }

    @Override // f0.m0
    public final int e() {
        return this.f21394d;
    }

    @Override // f0.m0
    public final void f(kg.c cVar) {
        int iO = o(d().f21424a);
        int iO2 = o((i() == 1 ? j() : g()).f21424a);
        int i4 = iO + 1;
        if (i4 >= iO2) {
            return;
        }
        while (i4 < iO2) {
            cVar.invoke(this.f21392b.get(i4));
            i4++;
        }
    }

    @Override // f0.m0
    public final q g() {
        return (q) this.f21392b.get(p(this.f21394d, false));
    }

    @Override // f0.m0
    public final Map h(s sVar) {
        r rVar = sVar.f21439a;
        boolean z2 = sVar.f21441c;
        long j = rVar.f21434c;
        int i4 = rVar.f21433b;
        r rVar2 = sVar.f21440b;
        long j10 = rVar2.f21434c;
        int i10 = rVar2.f21433b;
        if (j != j10) {
            xf.e eVar = new xf.e();
            n(eVar, sVar, d(), (z2 ? rVar2 : rVar).f21433b, d().f21429f.f155a.f146a.f79a.length());
            f(new x1(this, eVar, sVar));
            if (!z2) {
                rVar = rVar2;
            }
            n(eVar, sVar, i() == 1 ? j() : g(), 0, rVar.f21433b);
            return eVar.c();
        }
        if ((z2 && i4 >= i10) || (!z2 && i4 <= i10)) {
            return wf.a0.k0(new vf.g(Long.valueOf(j), sVar));
        }
        throw new IllegalStateException(("unexpectedly miss-crossed selection: " + sVar).toString());
    }

    @Override // f0.m0
    public final int i() {
        int i4 = this.f21393c;
        int i10 = this.f21394d;
        if (i4 < i10) {
            return 2;
        }
        if (i4 > i10) {
            return 1;
        }
        return ((q) this.f21392b.get(i4 / 2)).b();
    }

    @Override // f0.m0
    public final q j() {
        return (q) this.f21392b.get(p(this.f21393c, true));
    }

    @Override // f0.m0
    public final int k() {
        return this.f21393c;
    }

    @Override // f0.m0
    public final boolean l(m0 m0Var) {
        if (this.f21396f != null && m0Var != null && (m0Var instanceof n)) {
            n nVar = (n) m0Var;
            List list = nVar.f21392b;
            if (this.f21395e == nVar.f21395e && this.f21393c == nVar.f21393c && this.f21394d == nVar.f21394d) {
                List list2 = this.f21392b;
                if (list2.size() == list.size()) {
                    int size = list2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        q qVar = (q) list2.get(i4);
                        q qVar2 = (q) list.get(i4);
                        if (qVar.f21424a != qVar2.f21424a || qVar.f21426c != qVar2.f21426c || qVar.f21427d != qVar2.f21427d) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // f0.m0
    public final int m() {
        return this.f21392b.size();
    }

    public final int o(long j) {
        Object obj = this.f21391a.get(Long.valueOf(j));
        if (obj != null) {
            return ((Number) obj).intValue();
        }
        throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "Invalid selectableId: ").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i4, boolean z2) {
        int iD = t.f.d(i());
        boolean z8 = z2;
        if (iD == 0) {
            z8 = !z2 ? 1 : 0;
        } else if (iD != 1) {
            if (iD != 2) {
                throw new bb.m(false);
            }
        }
        return (i4 - (!z8)) / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb2.append(this.f21395e);
        sb2.append(", startPosition=");
        boolean z2 = true;
        float f10 = 2;
        sb2.append((this.f21393c + 1) / f10);
        sb2.append(", endPosition=");
        sb2.append((this.f21394d + 1) / f10);
        sb2.append(", crossed=");
        sb2.append(com.google.android.recaptcha.internal.a.v(i()));
        sb2.append(", infos=");
        StringBuilder sb3 = new StringBuilder("[\n\t");
        List list = this.f21392b;
        int size = list.size();
        int i4 = 0;
        while (i4 < size) {
            q qVar = (q) list.get(i4);
            if (z2) {
                z2 = false;
            } else {
                sb3.append(",\n\t");
            }
            StringBuilder sb4 = new StringBuilder();
            i4++;
            sb4.append(i4);
            sb4.append(" -> ");
            sb4.append(qVar);
            sb3.append(sb4.toString());
        }
        sb3.append("\n]");
        String string = sb3.toString();
        kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
        sb2.append(string);
        sb2.append(')');
        return sb2.toString();
    }
}
