package cf;

import java.util.Comparator;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r3 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4738a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4740c;

    public r3(HashSet hashSet, String str) {
        this.f4739b = hashSet;
        this.f4740c = str;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z2;
        int i4 = this.f4738a;
        Object obj3 = this.f4739b;
        Object obj4 = this.f4740c;
        switch (i4) {
            case 0:
                String str = (String) obj4;
                q3 q3Var = (q3) obj;
                HashSet hashSet = (HashSet) obj3;
                boolean z8 = false;
                if (hashSet.contains(q3Var.f4659a)) {
                    z2 = false;
                } else {
                    t3 t3Var = t3.f4887a;
                    if (t3.a(q3Var.f4660b, str)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                q3 q3Var2 = (q3) obj2;
                if (!hashSet.contains(q3Var2.f4659a)) {
                    t3 t3Var2 = t3.f4887a;
                    if (!t3.a(q3Var2.f4660b, str)) {
                        z8 = true;
                    }
                }
                return jg.i(boolValueOf, Boolean.valueOf(z8));
            default:
                te.k kVar = (te.k) obj4;
                se.u uVar = (se.u) obj3;
                return Float.compare(kVar.a((se.u) obj2, uVar), kVar.a((se.u) obj, uVar));
        }
    }

    public r3(te.k kVar, se.u uVar) {
        this.f4740c = kVar;
        this.f4739b = uVar;
    }
}
