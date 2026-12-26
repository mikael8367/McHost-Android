package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements e, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f35155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f35156b;

    public f(float f10) {
        this.f35155a = f10;
        this.f35156b = f10;
    }

    @Override // x.e, x.g
    public final float a() {
        return this.f35156b;
    }

    @Override // x.e
    public final void b(m2.b bVar, int i4, int[] iArr, m2.l lVar, int[] iArr2) {
        int i10;
        int iMin;
        if (iArr.length == 0) {
            return;
        }
        int iD0 = bVar.d0(this.f35155a);
        boolean z2 = lVar == m2.l.f28119b;
        d dVar = i.f35174a;
        if (z2) {
            i10 = 0;
            iMin = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i11 = iArr[length];
                int iMin2 = Math.min(i10, i4 - i11);
                iArr2[length] = iMin2;
                iMin = Math.min(iD0, (i4 - iMin2) - i11);
                i10 = iArr2[length] + i11 + iMin;
            }
        } else {
            int length2 = iArr.length;
            int i12 = 0;
            i10 = 0;
            iMin = 0;
            int i13 = 0;
            while (i12 < length2) {
                int i14 = iArr[i12];
                int iMin3 = Math.min(i10, i4 - i14);
                iArr2[i13] = iMin3;
                int iMin4 = Math.min(iD0, (i4 - iMin3) - i14);
                int i15 = iArr2[i13] + i14 + iMin4;
                i12++;
                iMin = iMin4;
                i10 = i15;
                i13++;
            }
        }
        int i16 = i10 - iMin;
        if (i16 < i4) {
            int iC = s.f0.c(1, lVar != m2.l.f28118a ? (-1.0f) * (-1) : -1.0f, (i4 - i16) / 2.0f);
            int length3 = iArr2.length;
            for (int i17 = 0; i17 < length3; i17++) {
                iArr2[i17] = iArr2[i17] + iC;
            }
        }
    }

    @Override // x.g
    public final void c(q1.j0 j0Var, int i4, int[] iArr, int[] iArr2) {
        b(j0Var, i4, iArr, m2.l.f28118a, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f) || !m2.e.a(this.f35155a, ((f) obj).f35155a)) {
            return false;
        }
        Object obj2 = h.f35162b;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return h.f35162b.hashCode() + s.f0.f(Float.hashCode(this.f35155a) * 31, 31, true);
    }

    public final String toString() {
        StringBuilder sbR = s.f0.r("", "Arrangement#spacedAligned(");
        sbR.append((Object) m2.e.b(this.f35155a));
        sbR.append(", ");
        sbR.append(h.f35162b);
        sbR.append(')');
        return sbR.toString();
    }
}
