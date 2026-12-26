package x9;

import com.google.android.gms.internal.measurement.aa;
import com.google.android.gms.internal.measurement.ba;
import com.google.android.gms.internal.measurement.c8;
import com.google.android.gms.internal.measurement.f9;
import com.google.android.gms.internal.measurement.g9;
import com.google.android.gms.internal.measurement.i8;
import com.google.android.gms.internal.measurement.l9;
import com.google.android.gms.internal.measurement.m9;
import com.google.android.gms.internal.measurement.y9;
import com.google.android.gms.internal.measurement.z9;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z9 f35571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f35572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitSet f35573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q.e f35574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q.e f35575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f35576h;

    public h4(c cVar, String str, z9 z9Var, BitSet bitSet, BitSet bitSet2, q.e eVar, q.e eVar2) {
        this.f35576h = cVar;
        this.f35569a = str;
        this.f35572d = bitSet;
        this.f35573e = bitSet2;
        this.f35574f = eVar;
        this.f35575g = new q.e(0);
        for (Integer num : (q.b) eVar2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) eVar2.get(num));
            this.f35575g.put(num, arrayList);
        }
        this.f35570b = false;
        this.f35571c = z9Var;
    }

    public final void a(b bVar) {
        int iU;
        boolean z2;
        boolean z8;
        switch (bVar.f35380g) {
            case 0:
                iU = ((c8) bVar.f35382i).u();
                break;
            default:
                iU = ((i8) bVar.f35382i).u();
                break;
        }
        if (bVar.f35376c != null) {
            this.f35573e.set(iU, true);
        }
        Boolean bool = bVar.f35377d;
        if (bool != null) {
            this.f35572d.set(iU, bool.booleanValue());
        }
        if (bVar.f35378e != null) {
            Integer numValueOf = Integer.valueOf(iU);
            q.e eVar = this.f35574f;
            Long l10 = (Long) eVar.get(numValueOf);
            long jLongValue = bVar.f35378e.longValue() / 1000;
            if (l10 == null || jLongValue > l10.longValue()) {
                eVar.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (bVar.f35379f != null) {
            Integer numValueOf2 = Integer.valueOf(iU);
            q.e eVar2 = this.f35575g;
            List arrayList = (List) eVar2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                eVar2.put(numValueOf2, arrayList);
            }
            switch (bVar.f35380g) {
                case 0:
                    z2 = false;
                    break;
                default:
                    z2 = true;
                    break;
            }
            if (z2) {
                arrayList.clear();
            }
            com.google.android.gms.internal.measurement.y3.a();
            j1 j1Var = (j1) this.f35576h.f20791a;
            g gVar = j1Var.f35597d;
            d0 d0Var = e0.F0;
            String str = this.f35569a;
            if (gVar.K(str, d0Var)) {
                switch (bVar.f35380g) {
                    case 0:
                        z8 = ((c8) bVar.f35382i).z();
                        break;
                    default:
                        z8 = false;
                        break;
                }
                if (z8) {
                    arrayList.clear();
                }
            }
            com.google.android.gms.internal.measurement.y3.a();
            if (!j1Var.f35597d.K(str, d0Var)) {
                arrayList.add(Long.valueOf(bVar.f35379f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(bVar.f35379f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    public final g9 b(int i4) {
        ArrayList arrayList;
        List list;
        f9 f9VarA = g9.A();
        f9VarA.c();
        ((g9) f9VarA.f17106b).B(i4);
        f9VarA.c();
        ((g9) f9VarA.f17106b).E(this.f35570b);
        z9 z9Var = this.f35571c;
        if (z9Var != null) {
            f9VarA.c();
            ((g9) f9VarA.f17106b).D(z9Var);
        }
        y9 y9VarB = z9.B();
        ArrayList arrayListF0 = b4.f0(this.f35572d);
        y9VarB.c();
        ((z9) y9VarB.f17106b).F(arrayListF0);
        ArrayList arrayListF1 = b4.f0(this.f35573e);
        y9VarB.c();
        ((z9) y9VarB.f17106b).D(arrayListF1);
        q.e eVar = this.f35574f;
        if (eVar == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(eVar.f30119c);
            for (Integer num : (q.b) eVar.keySet()) {
                int iIntValue = num.intValue();
                Long l10 = (Long) eVar.get(num);
                if (l10 != null) {
                    l9 l9VarX = m9.x();
                    l9VarX.c();
                    ((m9) l9VarX.f17106b).y(iIntValue);
                    long jLongValue = l10.longValue();
                    l9VarX.c();
                    ((m9) l9VarX.f17106b).z(jLongValue);
                    arrayList2.add((m9) l9VarX.f());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            y9VarB.c();
            ((z9) y9VarB.f17106b).H(arrayList);
        }
        q.e eVar2 = this.f35575g;
        if (eVar2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(eVar2.f30119c);
            for (Integer num2 : (q.b) eVar2.keySet()) {
                aa aaVarY = ba.y();
                int iIntValue2 = num2.intValue();
                aaVarY.c();
                ((ba) aaVarY.f17106b).z(iIntValue2);
                List list2 = (List) eVar2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    aaVarY.c();
                    ((ba) aaVarY.f17106b).A(list2);
                }
                arrayList3.add((ba) aaVarY.f());
            }
            list = arrayList3;
        }
        y9VarB.c();
        ((z9) y9VarB.f17106b).J(list);
        f9VarA.c();
        ((g9) f9VarA.f17106b).C((z9) y9VarB.f());
        return (g9) f9VarA.f();
    }

    public h4(c cVar, String str) {
        this.f35576h = cVar;
        this.f35569a = str;
        this.f35570b = true;
        this.f35572d = new BitSet();
        this.f35573e = new BitSet();
        this.f35574f = new q.e(0);
        this.f35575g = new q.e(0);
    }
}
