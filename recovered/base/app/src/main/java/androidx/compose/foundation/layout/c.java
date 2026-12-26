package androidx.compose.foundation.layout;

import com.unity3d.services.UnityAdsConstants;
import d0.s;
import kotlin.jvm.internal.m;
import x0.f;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FillElement f1153a = new FillElement(2, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FillElement f1154b = new FillElement(1, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FillElement f1155c = new FillElement(3, 1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final WrapContentElement f1156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WrapContentElement f1157e;

    static {
        f fVar = x0.b.F;
        int i4 = 18;
        f1156d = new WrapContentElement(1, new s(fVar, i4), fVar);
        f fVar2 = x0.b.E;
        f1157e = new WrapContentElement(1, new s(fVar2, i4), fVar2);
    }

    public static final o a(o oVar, float f10, float f11) {
        return oVar.j(new UnspecifiedConstraintsElement(f10, f11));
    }

    public static /* synthetic */ o b(o oVar, float f10, float f11, int i4) {
        if ((i4 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i4 & 2) != 0) {
            f11 = Float.NaN;
        }
        return a(oVar, f10, f11);
    }

    public static final o c(o oVar, float f10) {
        return oVar.j(f10 == 1.0f ? f1154b : new FillElement(1, f10));
    }

    public static final o d(float f10) {
        return f10 == 1.0f ? f1155c : new FillElement(3, f10);
    }

    public static o f(o oVar) {
        return oVar.j(f1153a);
    }

    public static final o g(o oVar, float f10) {
        return oVar.j(new SizeElement(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, true, 5));
    }

    public static final o h(o oVar, float f10, float f11) {
        return oVar.j(new SizeElement(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, true, 5));
    }

    public static /* synthetic */ o i(o oVar, float f10, float f11, int i4) {
        if ((i4 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i4 & 2) != 0) {
            f11 = Float.NaN;
        }
        return h(oVar, f10, f11);
    }

    public static final o j(o oVar, float f10) {
        return oVar.j(new SizeElement(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, false, 5));
    }

    public static o k(o oVar, float f10, float f11) {
        return oVar.j(new SizeElement(f10, f11, Float.NaN, Float.NaN, false));
    }

    public static final o l(o oVar, float f10) {
        return oVar.j(new SizeElement(f10, f10, f10, f10, true));
    }

    public static final o m(o oVar, float f10, float f11) {
        return oVar.j(new SizeElement(f10, f11, f10, f11, true));
    }

    public static o n(o oVar, float f10, float f11, float f12, int i4) {
        return oVar.j(new SizeElement(f10, (i4 & 2) != 0 ? Float.NaN : f11, (i4 & 4) != 0 ? Float.NaN : f12, Float.NaN, true));
    }

    public static final o o(o oVar, float f10) {
        return oVar.j(new SizeElement(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, 10));
    }

    public static o p(o oVar, float f10) {
        return oVar.j(new SizeElement(Float.NaN, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, 10));
    }

    public static o q(o oVar) {
        WrapContentElement wrapContentElement;
        f fVar = x0.b.F;
        if (m.a(fVar, fVar)) {
            wrapContentElement = f1156d;
        } else {
            wrapContentElement = m.a(fVar, x0.b.E) ? f1157e : new WrapContentElement(1, new s(fVar, 18), fVar);
        }
        return oVar.j(wrapContentElement);
    }
}
