package ef;

import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.Iterator;
import java.util.List;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f20960b;

    public /* synthetic */ g(int i4, List list) {
        this.f20959a = 0;
        this.f20960b = list;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[LOOP:0: B:21:0x0060->B:33:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf A[LOOP:2: B:39:0x009f->B:50:0x00cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0032 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0032 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00c3 A[SYNTHETIC] */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Object next;
        String str;
        vf.g gVar;
        String str2;
        vf.g gVar2;
        Object next2;
        String str3;
        String str4;
        int i4 = this.f20959a;
        vf.r rVar = vf.r.f34459a;
        List list = this.f20960b;
        switch (i4) {
            case 0:
                ((Integer) obj2).getClass();
                a.d(list, (l0.o) obj, l0.p.X(1));
                return rVar;
            case 1:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVarO = a2.o(androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 420, 1), a2.l(oVar));
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(10);
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarO);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    oVar.W(-324909458);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        a7.b((String) it.next(), null, of.k.f28743u, 0L, null, null, 0L, null, cf.g1.j(18), 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 6, 64506);
                    }
                    l.c.w(oVar, false, false, true, false);
                    oVar.s(false);
                }
                return rVar;
            default:
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.m.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                if (list.size() == 1) {
                    String str5 = (String) wf.m.D0(list);
                    int iQ0 = sg.k.q0(DelimitedRangesSequence, str5, iIntValue, false, 4);
                    gVar2 = iQ0 < 0 ? null : new vf.g(Integer.valueOf(iQ0), str5);
                } else {
                    int i11 = iIntValue >= 0 ? iIntValue : 0;
                    pg.g gVar3 = new pg.g(i11, DelimitedRangesSequence.length(), 1);
                    boolean z2 = DelimitedRangesSequence instanceof String;
                    int i12 = gVar3.f29949c;
                    int i13 = gVar3.f29948b;
                    if (z2) {
                        if ((i12 > 0 && i11 <= i13) || (i12 < 0 && i13 <= i11)) {
                            int i14 = i11;
                            while (true) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        gVar = new vf.g(Integer.valueOf(i14), str3);
                                        gVar2 = gVar;
                                    } else if (i14 != i13) {
                                        i14 += i12;
                                    }
                                } while (!sg.r.S(0, i14, str4.length(), str4, (String) DelimitedRangesSequence, false));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    gVar = new vf.g(Integer.valueOf(i14), str3);
                                    gVar2 = gVar;
                                } else if (i14 != i13) {
                                    i14 += i12;
                                }
                            }
                        }
                    } else {
                        if ((i12 > 0 && i11 <= i13) || (i12 < 0 && i13 <= i11)) {
                            int i15 = i11;
                            while (true) {
                                Iterator it3 = list.iterator();
                                do {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        str2 = (String) next;
                                    } else {
                                        next = null;
                                    }
                                    str = (String) next;
                                    if (str != null) {
                                        gVar = new vf.g(Integer.valueOf(i15), str);
                                        gVar2 = gVar;
                                    } else if (i15 != i13) {
                                        i15 += i12;
                                    }
                                } while (!sg.k.A0(str2, 0, DelimitedRangesSequence, i15, str2.length(), false));
                                str = (String) next;
                                if (str != null) {
                                    gVar = new vf.g(Integer.valueOf(i15), str);
                                    gVar2 = gVar;
                                } else if (i15 != i13) {
                                    i15 += i12;
                                }
                            }
                        }
                    }
                }
                if (gVar2 != null) {
                    return new vf.g(gVar2.f34445a, Integer.valueOf(((String) gVar2.f34446b).length()));
                }
                return null;
        }
    }

    public /* synthetic */ g(List list, int i4, byte b10) {
        this.f20959a = i4;
        this.f20960b = list;
    }
}
