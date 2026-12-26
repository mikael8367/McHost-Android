package cf;

import com.google.android.gms.internal.ads.rt1;
import com.google.android.gms.internal.ads.st1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class dk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3554b;

    public dk(int i4, int i10) {
        this.f3553a = i4 == 0 ? Collections.EMPTY_LIST : new ArrayList(i4);
        this.f3554b = i10 == 0 ? Collections.EMPTY_LIST : new ArrayList(i10);
    }

    public m6 a(u8 source) {
        kotlin.jvm.internal.m.f(source, "source");
        Object obj = null;
        boolean z2 = false;
        for (Object obj2 : this.f3553a) {
            if (((m6) obj2).f() == source) {
                if (z2) {
                    throw new IllegalArgumentException("Collection contains more than one matching element.");
                }
                z2 = true;
                obj = obj2;
            }
        }
        if (z2) {
            return (m6) obj;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public void b(rt1 rt1Var) {
        this.f3553a.add(rt1Var);
    }

    public void c(rt1 rt1Var) {
        this.f3554b.add(rt1Var);
    }

    public st1 d() {
        return new st1(this.f3553a, this.f3554b);
    }

    public dk(List list) {
        u8 u8Var = u8.f4991a;
        this.f3553a = list;
        this.f3554b = wf.t.f35060a;
        ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((m6) it.next()).f());
        }
        if (wf.m.f0(arrayList).size() == this.f3553a.size()) {
            List list2 = this.f3554b;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            if (!it2.hasNext()) {
                if (wf.m.f0(arrayList2).size() == arrayList2.size()) {
                    List list3 = this.f3554b;
                    ArrayList arrayList3 = new ArrayList(wf.n.T(list3, 10));
                    Iterator it3 = list3.iterator();
                    if (!it3.hasNext()) {
                        if (wf.m.f0(arrayList3).size() != this.f3554b.size()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        return;
                    }
                    throw s.f0.l(it3);
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw s.f0.l(it2);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
