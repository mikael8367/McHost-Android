package v;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.z f33856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33858c;

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33857b = obj;
        this.f33858c |= Integer.MIN_VALUE;
        return i0.d(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, this);
    }
}
