package t1;

import af.x2;
import com.google.android.gms.internal.ads.qi;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends qi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static c f32521f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a2.y f32522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y1.n f32523e;

    @Override // com.google.android.gms.internal.ads.qi
    public final int[] a(int i4) {
        int iH;
        if (e().length() <= 0 || i4 >= e().length()) {
            return null;
        }
        try {
            y1.n nVar = this.f32523e;
            if (nVar == null) {
                kotlin.jvm.internal.m.l("node");
                throw null;
            }
            int iQ = x2.q(nVar.e().c());
            if (i4 <= 0) {
                i4 = 0;
            }
            a2.y yVar = this.f32522d;
            if (yVar == null) {
                kotlin.jvm.internal.m.l("layoutResult");
                throw null;
            }
            int iG = yVar.g(i4);
            a2.y yVar2 = this.f32522d;
            if (yVar2 == null) {
                kotlin.jvm.internal.m.l("layoutResult");
                throw null;
            }
            float fL = yVar2.l(iG) + iQ;
            a2.y yVar3 = this.f32522d;
            if (yVar3 == null) {
                kotlin.jvm.internal.m.l("layoutResult");
                throw null;
            }
            if (yVar3 == null) {
                kotlin.jvm.internal.m.l("layoutResult");
                throw null;
            }
            if (fL < yVar3.l(yVar3.f156b.f95f - 1)) {
                a2.y yVar4 = this.f32522d;
                if (yVar4 == null) {
                    kotlin.jvm.internal.m.l("layoutResult");
                    throw null;
                }
                iH = yVar4.h(fL);
            } else {
                a2.y yVar5 = this.f32522d;
                if (yVar5 == null) {
                    kotlin.jvm.internal.m.l("layoutResult");
                    throw null;
                }
                iH = yVar5.f156b.f95f;
            }
            return b(i4, s(iH - 1, l2.h.f26512a) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final int[] g(int i4) {
        int iH;
        if (e().length() <= 0 || i4 <= 0) {
            return null;
        }
        try {
            y1.n nVar = this.f32523e;
            if (nVar == null) {
                kotlin.jvm.internal.m.l("node");
                throw null;
            }
            int iQ = x2.q(nVar.e().c());
            int length = e().length();
            if (length <= i4) {
                i4 = length;
            }
            a2.y yVar = this.f32522d;
            if (yVar == null) {
                kotlin.jvm.internal.m.l("layoutResult");
                throw null;
            }
            int iG = yVar.g(i4);
            a2.y yVar2 = this.f32522d;
            if (yVar2 == null) {
                kotlin.jvm.internal.m.l("layoutResult");
                throw null;
            }
            float fL = yVar2.l(iG) - iQ;
            if (fL > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                a2.y yVar3 = this.f32522d;
                if (yVar3 == null) {
                    kotlin.jvm.internal.m.l("layoutResult");
                    throw null;
                }
                iH = yVar3.h(fL);
            } else {
                iH = 0;
            }
            if (i4 == e().length() && iH < iG) {
                iH++;
            }
            return b(s(iH, l2.h.f26513b), i4);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int s(int i4, l2.h hVar) {
        a2.y yVar = this.f32522d;
        if (yVar == null) {
            kotlin.jvm.internal.m.l("layoutResult");
            throw null;
        }
        int iK = yVar.k(i4);
        a2.y yVar2 = this.f32522d;
        if (yVar2 == null) {
            kotlin.jvm.internal.m.l("layoutResult");
            throw null;
        }
        if (hVar != yVar2.n(iK)) {
            a2.y yVar3 = this.f32522d;
            if (yVar3 != null) {
                return yVar3.k(i4);
            }
            kotlin.jvm.internal.m.l("layoutResult");
            throw null;
        }
        a2.y yVar4 = this.f32522d;
        if (yVar4 != null) {
            return yVar4.f(i4, false) - 1;
        }
        kotlin.jvm.internal.m.l("layoutResult");
        throw null;
    }
}
