package a2;

import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f120b = 0;

    static {
        m2.o[] oVarArr = m2.n.f28122b;
        f119a = m2.n.f28123c;
    }

    public static final q a(q qVar, int i4, int i10, long j, l2.q qVar2, s sVar, l2.g gVar, int i11, int i12, l2.r rVar) {
        long j10;
        l2.q qVar3 = qVar2;
        s sVar2 = sVar;
        l2.g gVar2 = gVar;
        int i13 = i11;
        int i14 = i12;
        if (i4 == Integer.MIN_VALUE || i4 == qVar.f110a) {
            if (g1.l(j)) {
                j10 = j;
            } else {
                j10 = j;
                if (m2.n.a(j10, qVar.f112c)) {
                }
            }
            if ((qVar3 == null || qVar3.equals(qVar.f113d)) && ((i10 == Integer.MIN_VALUE || i10 == qVar.f111b) && ((sVar2 == null || sVar2.equals(qVar.f114e)) && ((gVar2 == null || gVar2.equals(qVar.f115f)) && ((i13 == 0 || i13 == qVar.f116g) && ((i14 == Integer.MIN_VALUE || i14 == qVar.f117h) && (rVar == null || rVar.equals(qVar.f118i)))))))) {
                return qVar;
            }
        } else {
            j10 = j;
        }
        long j11 = g1.l(j10) ? qVar.f112c : j10;
        if (qVar3 == null) {
            qVar3 = qVar.f113d;
        }
        if (i4 == Integer.MIN_VALUE) {
            i4 = qVar.f110a;
        }
        int i15 = i10 == Integer.MIN_VALUE ? qVar.f111b : i10;
        s sVar3 = qVar.f114e;
        if (sVar3 != null && sVar2 == null) {
            sVar2 = sVar3;
        }
        if (gVar2 == null) {
            gVar2 = qVar.f115f;
        }
        if (i13 == 0) {
            i13 = qVar.f116g;
        }
        if (i14 == Integer.MIN_VALUE) {
            i14 = qVar.f117h;
        }
        return new q(i4, i15, j11, qVar3, sVar2, gVar2, i13, i14, rVar == null ? qVar.f118i : rVar);
    }
}
