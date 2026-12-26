package be;

import com.google.android.gms.internal.ads.oa0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends oa0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2298e;

    public e(c cVar, boolean z2) {
        super(cVar);
        this.f2298e = z2;
    }

    public final a C() {
        a[] aVarArr = (a[]) this.f11259c;
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (a aVar : aVarArr) {
            if (aVar != null) {
                aVar.b();
                int i4 = aVar.f2283e % 30;
                int i10 = aVar.f2284f;
                if (!this.f2298e) {
                    i10 += 2;
                }
                int i11 = i10 % 3;
                if (i11 == 0) {
                    bVar2.b((i4 * 3) + 1);
                } else if (i11 == 1) {
                    bVar4.b(i4 / 3);
                    bVar3.b(i4 % 3);
                } else if (i11 == 2) {
                    bVar.b(i4 + 1);
                }
            }
        }
        if (bVar.a().length == 0 || bVar2.a().length == 0 || bVar3.a().length == 0 || bVar4.a().length == 0 || bVar.a()[0] <= 0 || bVar2.a()[0] + bVar3.a()[0] < 3 || bVar2.a()[0] + bVar3.a()[0] > 90) {
            return null;
        }
        a aVar2 = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0], 0);
        D(aVarArr, aVar2);
        return aVar2;
    }

    public final void D(a[] aVarArr, a aVar) {
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            a aVar2 = aVarArr[i4];
            if (aVar2 != null) {
                int i10 = aVar2.f2283e % 30;
                int i11 = aVar2.f2284f;
                if (i11 > aVar.f2284f) {
                    aVarArr[i4] = null;
                } else {
                    if (!this.f2298e) {
                        i11 += 2;
                    }
                    int i12 = i11 % 3;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 == 2 && i10 + 1 != aVar.f2280b) {
                                aVarArr[i4] = null;
                            }
                        } else if (i10 / 3 != aVar.f2281c || i10 % 3 != aVar.f2283e) {
                            aVarArr[i4] = null;
                        }
                    } else if ((i10 * 3) + 1 != aVar.f2282d) {
                        aVarArr[i4] = null;
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.oa0
    public final String toString() {
        return "IsLeft: " + this.f2298e + '\n' + super.toString();
    }
}
