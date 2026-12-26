package f6;

import java.util.Arrays;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f21639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e6.g f21640c;

    public o(Object obj, t tVar, e6.g gVar) {
        this.f21638a = obj;
        this.f21639b = tVar;
        this.f21640c = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (obj instanceof o) {
                o oVar = (o) obj;
                Object obj2 = oVar.f21638a;
                this.f21639b.getClass();
                Object obj3 = this.f21638a;
                if (obj3 == obj2) {
                    zA = true;
                } else if ((obj3 instanceof p6.i) && (obj2 instanceof p6.i)) {
                    p6.i iVar = (p6.i) obj3;
                    p6.i iVar2 = (p6.i) obj2;
                    if (kotlin.jvm.internal.m.a(iVar.f29677a, iVar2.f29677a) && iVar.f29678b.equals(iVar2.f29678b) && iVar.f29680d == iVar2.f29680d && kotlin.jvm.internal.m.a(iVar.f29682f, iVar2.f29682f) && kotlin.jvm.internal.m.a(iVar.f29684h, iVar2.f29684h) && iVar.j == iVar2.j && iVar.f29686k == iVar2.f29686k && iVar.f29687l == iVar2.f29687l && iVar.f29688m == iVar2.f29688m && iVar.f29689n == iVar2.f29689n && iVar.f29690o == iVar2.f29690o && iVar.f29691p == iVar2.f29691p && iVar.f29697v.equals(iVar2.f29697v) && iVar.f29698w == iVar2.f29698w && iVar.f29681e == iVar2.f29681e && iVar.f29699x.equals(iVar2.f29699x)) {
                        zA = true;
                    } else {
                        zA = false;
                    }
                } else {
                    zA = kotlin.jvm.internal.m.a(obj3, obj2);
                }
                if (!zA || !this.f21640c.equals(oVar.f21640c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        this.f21639b.getClass();
        Object obj = this.f21638a;
        if (obj instanceof p6.i) {
            p6.i iVar = (p6.i) obj;
            iHashCode = iVar.f29699x.f29718a.hashCode() + ((iVar.f29681e.hashCode() + ((iVar.f29698w.hashCode() + ((iVar.f29697v.hashCode() + ((iVar.f29691p.hashCode() + ((iVar.f29690o.hashCode() + ((iVar.f29689n.hashCode() + f0.f(f0.f(f0.f(f0.f((com.google.android.recaptcha.internal.a.e(iVar.f29682f, (iVar.f29680d.hashCode() + ((iVar.f29678b.hashCode() + (iVar.f29677a.hashCode() * 31)) * 923521)) * 961, 31) + Arrays.hashCode(iVar.f29684h.f28950a)) * 31, 31, iVar.j), 31, iVar.f29686k), 31, iVar.f29687l), 31, iVar.f29688m)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return this.f21640c.hashCode() + (iHashCode * 31);
    }
}
