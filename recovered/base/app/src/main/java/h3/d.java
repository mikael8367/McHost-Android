package h3;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import androidx.lifecycle.a0;
import com.unity3d.services.UnityAdsConstants;
import m.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements View.OnTouchListener {
    public static final int N = ViewConfiguration.getTapTimeout();
    public final int C;
    public final int D;
    public final float[] E;
    public final float[] F;
    public final float[] G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public final q0 M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f23086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f23087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f23088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a0 f23089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f23090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f23091f;

    public d(q0 q0Var) {
        a aVar = new a();
        aVar.f23081e = Long.MIN_VALUE;
        aVar.f23083g = -1L;
        aVar.f23082f = 0L;
        this.f23086a = aVar;
        this.f23087b = new AccelerateInterpolator();
        float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f23090e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f23091f = fArr2;
        float[] fArr3 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.E = fArr3;
        float[] fArr4 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.F = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.G = fArr5;
        this.f23088c = q0Var;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.C = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.D = N;
        aVar.f23077a = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        aVar.f23078b = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        this.M = q0Var;
    }

    public static float b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(float f10, float f11, float f12, int i4) {
        float fB;
        float interpolation;
        float fB2 = b(this.f23090e[i4] * f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f23091f[i4]);
        float fC = c(f11 - f10, fB2) - c(f10, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f23087b;
        if (fC >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if (fC > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            float f13 = this.E[i4];
            float f14 = this.F[i4];
            float f15 = this.G[i4];
            float f16 = f13 * f12;
            return fB > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? b(fB * f16, f14, f15) : -b((-fB) * f16, f14, f15);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f17 = this.E[i4];
        float f18 = this.F[i4];
        float f19 = this.G[i4];
        float f110 = f17 * f12;
        if (fB > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
        }
    }

    public final float c(float f10, float f11) {
        if (f11 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            int i4 = this.C;
            if (i4 == 0 || i4 == 1) {
                if (f10 < f11) {
                    if (f10 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        return 1.0f - (f10 / f11);
                    }
                    if (this.K && i4 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i4 == 2 && f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return f10 / (-f11);
            }
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final void d() {
        int i4 = 0;
        if (this.I) {
            this.K = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        a aVar = this.f23086a;
        int i10 = (int) (jCurrentAnimationTimeMillis - aVar.f23081e);
        int i11 = aVar.f23078b;
        if (i10 > i11) {
            i4 = i11;
        } else if (i10 >= 0) {
            i4 = i10;
        }
        aVar.f23085i = i4;
        aVar.f23084h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f23083g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        q0 q0Var;
        int count;
        a aVar = this.f23086a;
        float f10 = aVar.f23080d;
        int iAbs = (int) (f10 / Math.abs(f10));
        Math.abs(aVar.f23079c);
        if (iAbs != 0 && (count = (q0Var = this.M).getCount()) != 0) {
            int childCount = q0Var.getChildCount();
            int firstVisiblePosition = q0Var.getFirstVisiblePosition();
            int i4 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && q0Var.getChildAt(0).getTop() >= 0)) : !(i4 >= count && q0Var.getChildAt(childCount - 1).getBottom() <= q0Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.L
            r1 = 0
            if (r0 != 0) goto L7
            goto L7e
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7e
        L17:
            r7.d()
            return r1
        L1b:
            r7.J = r2
            r7.H = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            m.q0 r4 = r7.f23088c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r9, r8, r3, r2)
            h3.a r9 = r7.f23086a
            r9.f23079c = r0
            r9.f23080d = r8
            boolean r8 = r7.K
            if (r8 != 0) goto L7e
            boolean r8 = r7.e()
            if (r8 == 0) goto L7e
            androidx.lifecycle.a0 r8 = r7.f23089d
            if (r8 != 0) goto L62
            androidx.lifecycle.a0 r8 = new androidx.lifecycle.a0
            r9 = 12
            r8.<init>(r7, r9)
            r7.f23089d = r8
        L62:
            r7.K = r2
            r7.I = r2
            boolean r8 = r7.H
            if (r8 != 0) goto L77
            int r8 = r7.D
            if (r8 <= 0) goto L77
            androidx.lifecycle.a0 r9 = r7.f23089d
            long r5 = (long) r8
            java.lang.reflect.Field r8 = e3.e0.f20544a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7c
        L77:
            androidx.lifecycle.a0 r8 = r7.f23089d
            r8.run()
        L7c:
            r7.H = r2
        L7e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h3.d.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
