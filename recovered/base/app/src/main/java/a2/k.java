package a2;

import android.text.Layout;
import cf.e1;
import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;
import s1.h0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f86b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f87c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f88d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f89e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j, float[] fArr, kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.z zVar) {
        super(1);
        this.f86b = j;
        this.f87c = fArr;
        this.f88d = a0Var;
        this.f89e = zVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        float[] fArr;
        int i4;
        boolean z2;
        float fA;
        float fA2;
        switch (this.f85a) {
            case 0:
                n nVar = (n) obj;
                float[] fArr2 = (float[]) this.f87c;
                kotlin.jvm.internal.a0 a0Var = (kotlin.jvm.internal.a0) this.f88d;
                kotlin.jvm.internal.z zVar = (kotlin.jvm.internal.z) this.f89e;
                int i10 = nVar.f101b;
                b bVar = nVar.f100a;
                int iD = nVar.f102c;
                long j = this.f86b;
                int iE = i10 > a0.e(j) ? nVar.f101b : a0.e(j);
                if (iD >= a0.d(j)) {
                    iD = a0.d(j);
                }
                long jB = e1.b(nVar.a(iE), nVar.a(iD));
                int i11 = a0Var.f26120a;
                b2.x xVar = bVar.f56d;
                int iE2 = a0.e(jB);
                int iD2 = a0.d(jB);
                Layout layout = xVar.f1898c;
                int length = layout.getText().length();
                if (iE2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0");
                }
                if (iE2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length");
                }
                if (iD2 <= iE2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset");
                }
                if (iD2 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i11 < (iD2 - iE2) * 4) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(iE2);
                int lineForOffset2 = layout.getLineForOffset(iD2 - 1);
                b2.e eVar = new b2.e(xVar);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int i12 = i11;
                        int iE3 = xVar.e(lineForOffset);
                        int iMax = Math.max(iE2, lineStart);
                        int iMin = Math.min(iD2, iE3);
                        float f10 = xVar.f(lineForOffset);
                        float fD = xVar.d(lineForOffset);
                        fArr = fArr2;
                        b2.x xVar2 = xVar;
                        boolean z8 = false;
                        boolean z10 = layout.getParagraphDirection(lineForOffset) == 1;
                        int i13 = iMax;
                        int i14 = i12;
                        while (i13 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i13);
                            if (!z10 || zIsRtlCharAt) {
                                i4 = iMin;
                                if (z10 && zIsRtlCharAt) {
                                    z8 = false;
                                    float fA3 = eVar.a(i13, false, false, false);
                                    z2 = z10;
                                    fA = eVar.a(i13 + 1, true, true, false);
                                    fA2 = fA3;
                                } else {
                                    z2 = z10;
                                    z8 = false;
                                    if (z2 || !zIsRtlCharAt) {
                                        fA = eVar.a(i13, false, false, false);
                                        fA2 = eVar.a(i13 + 1, true, true, false);
                                    } else {
                                        fA2 = eVar.a(i13, false, false, true);
                                        fA = eVar.a(i13 + 1, true, true, true);
                                    }
                                }
                                fArr[i14] = fA;
                                fArr[i14 + 1] = f10;
                                fArr[i14 + 2] = fA2;
                                fArr[i14 + 3] = fD;
                                i14 += 4;
                                i13++;
                                z10 = z2;
                                iMin = i4;
                            } else {
                                i4 = iMin;
                                fA = eVar.a(i13, z8, z8, true);
                                z2 = z10;
                                fA2 = eVar.a(i13 + 1, true, true, true);
                            }
                            z8 = false;
                            fArr[i14] = fA;
                            fArr[i14 + 1] = f10;
                            fArr[i14 + 2] = fA2;
                            fArr[i14 + 3] = fD;
                            i14 += 4;
                            i13++;
                            z10 = z2;
                            iMin = i4;
                        }
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i11 = i14;
                            fArr2 = fArr;
                            xVar = xVar2;
                        }
                    }
                } else {
                    fArr = fArr2;
                }
                int iC = (a0.c(jB) * 4) + a0Var.f26120a;
                for (int i15 = a0Var.f26120a; i15 < iC; i15 += 4) {
                    int i16 = i15 + 1;
                    float f11 = fArr[i16];
                    float f12 = zVar.f26134a;
                    fArr[i16] = f11 + f12;
                    int i17 = i15 + 3;
                    fArr[i17] = fArr[i17] + f12;
                }
                a0Var.f26120a = iC;
                zVar.f26134a = bVar.b() + zVar.f26134a;
                return vf.r.f34459a;
            default:
                h0 h0Var = (h0) obj;
                h0Var.a();
                c1.d dVar = (c1.d) this.f87c;
                float f13 = dVar.f2942a;
                float f14 = dVar.f2943b;
                kotlin.jvm.internal.c0 c0Var = (kotlin.jvm.internal.c0) this.f88d;
                d1.m mVar = (d1.m) this.f89e;
                f1.b bVar2 = h0Var.f31833a;
                ((r8.i) bVar2.f21508b.f16406b).m(f13, f14);
                f1.d.I(h0Var, (d1.f) c0Var.f26126a, 0L, this.f86b, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, mVar, 0, 890);
                ((r8.i) bVar2.f21508b.f16406b).m(-f13, -f14);
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(c1.d dVar, kotlin.jvm.internal.c0 c0Var, long j, d1.m mVar) {
        super(1);
        this.f87c = dVar;
        this.f88d = c0Var;
        this.f86b = j;
        this.f89e = mVar;
    }
}
