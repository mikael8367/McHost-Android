package m0;

import java.util.ArrayList;
import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f28056c = new n(1, 0, 2);

    @Override // m0.z
    public final void a(androidx.datastore.preferences.protobuf.k kVar, k9.e eVar, w1 w1Var, we.d dVar) throws Throwable {
        l0.c cVar;
        int iC;
        int iE = kVar.e(0);
        Throwable th2 = null;
        if (w1Var.f26459m != 0) {
            l0.p.z("Cannot move a group while inserting");
            throw null;
        }
        if (iE < 0) {
            l0.p.z("Parameter offset is out of bounds");
            throw null;
        }
        if (iE == 0) {
            return;
        }
        int i4 = w1Var.f26464r;
        int i10 = w1Var.f26466t;
        int i11 = w1Var.f26465s;
        int i12 = i4;
        while (iE > 0) {
            i12 += w1Var.f26449b[(w1Var.n(i12) * 5) + 3];
            if (i12 > i11) {
                l0.p.z("Parameter offset is out of bounds");
                throw null;
            }
            iE--;
        }
        int i13 = w1Var.f26449b[(w1Var.n(i12) * 5) + 3];
        int i14 = w1Var.f26455h;
        int iF = w1Var.f(w1Var.f26449b, w1Var.n(i12));
        int i15 = i12 + i13;
        int iF2 = w1Var.f(w1Var.f26449b, w1Var.n(i15));
        int i16 = iF2 - iF;
        w1Var.q(i16, Math.max(w1Var.f26464r - 1, 0));
        w1Var.p(i13);
        int[] iArr = w1Var.f26449b;
        int iN = w1Var.n(i15) * 5;
        wf.l.x(w1Var.n(i4) * 5, iN, (i13 * 5) + iN, iArr, iArr);
        if (i16 > 0) {
            Object[] objArr = w1Var.f26450c;
            wf.l.y(i14, w1Var.g(iF + i16), w1Var.g(iF2 + i16), objArr, objArr);
        }
        int i17 = iF + i16;
        int i18 = i17 - i14;
        int i19 = w1Var.j;
        int i20 = w1Var.f26457k;
        int length = w1Var.f26450c.length;
        int i21 = w1Var.f26458l;
        int i22 = i4 + i13;
        int i23 = i4;
        while (i23 < i22) {
            Throwable th3 = th2;
            int iN2 = w1Var.n(i23);
            int i24 = i23;
            int iF3 = w1Var.f(iArr, iN2) - i18;
            int i25 = i18;
            if (iF3 > (i21 < iN2 ? 0 : i19)) {
                iF3 = -(((length - i20) - iF3) + 1);
            }
            int i26 = w1Var.j;
            int i27 = w1Var.f26457k;
            int length2 = w1Var.f26450c.length;
            if (iF3 > i26) {
                iF3 = -(((length2 - i27) - iF3) + 1);
            }
            iArr[(iN2 * 5) + 4] = iF3;
            i23 = i24 + 1;
            th2 = th3;
            i18 = i25;
        }
        Throwable th4 = th2;
        int i28 = i15 + i13;
        int iM = w1Var.m();
        int iQ = l0.p.q(w1Var.f26451d, i15, iM);
        ArrayList arrayList = new ArrayList();
        if (iQ >= 0) {
            while (iQ < w1Var.f26451d.size() && (iC = w1Var.c((cVar = (l0.c) w1Var.f26451d.get(iQ)))) >= i15 && iC < i28) {
                arrayList.add(cVar);
                w1Var.f26451d.remove(iQ);
            }
        }
        int i29 = i4 - i15;
        int size = arrayList.size();
        for (int i30 = 0; i30 < size; i30++) {
            l0.c cVar2 = (l0.c) arrayList.get(i30);
            int iC2 = w1Var.c(cVar2) + i29;
            if (iC2 >= w1Var.f26453f) {
                cVar2.f26240a = -(iM - iC2);
            } else {
                cVar2.f26240a = iC2;
            }
            w1Var.f26451d.add(l0.p.q(w1Var.f26451d, iC2, iM), cVar2);
        }
        if (w1Var.y(i15, i13)) {
            l0.p.z("Unexpectedly removed anchors");
            throw th4;
        }
        w1Var.k(i10, w1Var.f26465s, i4);
        if (i16 > 0) {
            w1Var.z(i17, i16, i15 - 1);
        }
    }

    @Override // m0.z
    public final String b(int i4) {
        return i4 == 0 ? "offset" : super.b(i4);
    }
}
