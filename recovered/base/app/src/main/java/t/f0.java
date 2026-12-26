package t;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a8.g f32373a;

    public f0(a8.g gVar) {
        this.f32373a = gVar;
    }

    @Override // t.s, t.h
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final u8.m a(c1 c1Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a8.g gVar = this.f32373a;
        q.m mVar = (q.m) gVar.f296c;
        int[] iArr = mVar.f30087b;
        Object[] objArr = mVar.f30088c;
        long[] jArr = mVar.f30086a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j = jArr[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8;
                    int i11 = 8 - ((~(i4 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((255 & j) < 128) {
                            int i13 = (i4 << 3) + i12;
                            int i14 = iArr[i13];
                            e0 e0Var = (e0) objArr[i13];
                            linkedHashMap.put(Integer.valueOf(i14), new vf.g(c1Var.f32354a.invoke(e0Var.f32370a), e0Var.f32371b));
                        }
                        j >>= i10;
                        i12++;
                        i10 = i10;
                    }
                    if (i11 != i10) {
                        break;
                    }
                }
                if (i4 == length) {
                    break;
                }
                i4++;
            }
        }
        return new u8.m(linkedHashMap, gVar.f295b);
    }
}
