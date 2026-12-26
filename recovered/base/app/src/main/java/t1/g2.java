package t1;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g2 extends View implements s1.a1 {
    public static final q2.r L = new q2.r(2);
    public static Method M;
    public static Field N;
    public static boolean O;
    public static boolean P;
    public Rect C;
    public boolean D;
    public boolean E;
    public final xc.c F;
    public final ea.m G;
    public long H;
    public boolean I;
    public final long J;
    public int K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f32576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i1 f32577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.c f32578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kg.a f32579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q1 f32580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32581f;

    public g2(s sVar, i1 i1Var, b0.d dVar, s1.f0 f0Var) {
        super(sVar.getContext());
        this.f32576a = sVar;
        this.f32577b = i1Var;
        this.f32578c = dVar;
        this.f32579d = f0Var;
        this.f32580e = new q1(sVar.getDensity());
        this.F = new xc.c(6);
        this.G = new ea.m(z0.f32756d);
        this.H = d1.p0.f19338b;
        this.I = true;
        setWillNotDraw(false);
        i1Var.addView(this);
        this.J = View.generateViewId();
    }

    private final d1.g0 getManualClipPath() {
        if (!getClipToOutline()) {
            return null;
        }
        q1 q1Var = this.f32580e;
        if (!q1Var.f32652i) {
            return null;
        }
        q1Var.e();
        return q1Var.f32650g;
    }

    private final void setInvalidated(boolean z2) {
        if (z2 != this.D) {
            this.D = z2;
            this.f32576a.q(this, z2);
        }
    }

    @Override // s1.a1
    public final void a(b0.d dVar, s1.f0 f0Var) {
        this.f32577b.addView(this);
        this.f32581f = false;
        this.E = false;
        this.H = d1.p0.f19338b;
        this.f32578c = dVar;
        this.f32579d = f0Var;
    }

    @Override // s1.a1
    public final void b(float[] fArr) {
        d1.c0.e(fArr, this.G.b(this));
    }

    @Override // s1.a1
    public final void c(d1.s sVar) {
        boolean z2 = getElevation() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.E = z2;
        if (z2) {
            sVar.r();
        }
        this.f32577b.a(sVar, this, getDrawingTime());
        if (this.E) {
            sVar.h();
        }
    }

    @Override // s1.a1
    public final boolean d(long j) {
        float fD = c1.c.d(j);
        float fE = c1.c.e(j);
        if (this.f32581f) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= fD && fD < ((float) getWidth()) && UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= fE && fE < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.f32580e.c(j);
        }
        return true;
    }

    @Override // s1.a1
    public final void destroy() {
        n0.f fVar;
        Reference referencePoll;
        setInvalidated(false);
        s sVar = this.f32576a;
        sVar.R = true;
        this.f32578c = null;
        this.f32579d = null;
        j7 j7Var = sVar.I0;
        do {
            ReferenceQueue referenceQueue = (ReferenceQueue) j7Var.f16543c;
            fVar = (n0.f) j7Var.f16542b;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                fVar.l(referencePoll);
            }
        } while (referencePoll != null);
        fVar.b(new WeakReference(this, (ReferenceQueue) j7Var.f16543c));
        this.f32577b.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z2;
        xc.c cVar = this.F;
        d1.d dVar = (d1.d) cVar.f35910b;
        Canvas canvas2 = dVar.f19295a;
        dVar.f19295a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z2 = false;
        } else {
            dVar.g();
            this.f32580e.a(dVar);
            z2 = true;
        }
        kg.c cVar2 = this.f32578c;
        if (cVar2 != null) {
            cVar2.invoke(dVar);
        }
        if (z2) {
            dVar.q();
        }
        ((d1.d) cVar.f35910b).f19295a = canvas2;
        setInvalidated(false);
    }

    @Override // s1.a1
    public final void e(d1.j0 j0Var, m2.l lVar, m2.b bVar) {
        kg.a aVar;
        int i4 = j0Var.f19320a | this.K;
        if ((i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
            long j = j0Var.E;
            this.H = j;
            int i10 = d1.p0.f19339c;
            setPivotX(Float.intBitsToFloat((int) (j >> 32)) * getWidth());
            setPivotY(Float.intBitsToFloat((int) (this.H & 4294967295L)) * getHeight());
        }
        if ((i4 & 1) != 0) {
            setScaleX(j0Var.f19321b);
        }
        if ((i4 & 2) != 0) {
            setScaleY(j0Var.f19322c);
        }
        if ((i4 & 4) != 0) {
            setAlpha(j0Var.f19323d);
        }
        if ((i4 & 8) != 0) {
            setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if ((i4 & 16) != 0) {
            setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if ((i4 & 32) != 0) {
            setElevation(j0Var.f19324e);
        }
        if ((i4 & 1024) != 0) {
            setRotation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if ((i4 & 256) != 0) {
            setRotationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if ((i4 & 512) != 0) {
            setRotationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if ((i4 & 2048) != 0) {
            setCameraDistancePx(j0Var.D);
        }
        boolean z2 = getManualClipPath() != null;
        boolean z8 = j0Var.G;
        zb.d dVar = d1.h0.f19312a;
        boolean z10 = z8 && j0Var.F != dVar;
        if ((i4 & 24576) != 0) {
            this.f32581f = z8 && j0Var.F == dVar;
            l();
            setClipToOutline(z10);
        }
        boolean zD = this.f32580e.d(j0Var.F, j0Var.f19323d, z10, j0Var.f19324e, lVar, bVar);
        q1 q1Var = this.f32580e;
        if (q1Var.f32651h) {
            setOutlineProvider(q1Var.b() != null ? L : null);
        }
        boolean z11 = getManualClipPath() != null;
        if (z2 != z11 || (z11 && zD)) {
            invalidate();
        }
        if (!this.E && getElevation() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (aVar = this.f32579d) != null) {
            aVar.invoke();
        }
        if ((i4 & 7963) != 0) {
            this.G.d();
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            int i12 = i4 & 64;
            j2 j2Var = j2.f32594a;
            if (i12 != 0) {
                j2Var.a(this, d1.h0.u(j0Var.f19325f));
            }
            if ((i4 & 128) != 0) {
                j2Var.b(this, d1.h0.u(j0Var.C));
            }
        }
        if (i11 >= 31 && (131072 & i4) != 0) {
            k2.f32599a.a(this, null);
        }
        if ((i4 & 32768) != 0) {
            setLayerType(0, null);
            this.I = true;
        }
        this.K = j0Var.f19320a;
    }

    @Override // s1.a1
    public final void f(long j) {
        int i4 = (int) (j >> 32);
        int i10 = (int) (j & 4294967295L);
        if (i4 == getWidth() && i10 == getHeight()) {
            return;
        }
        long j10 = this.H;
        int i11 = d1.p0.f19339c;
        float f10 = i4;
        setPivotX(Float.intBitsToFloat((int) (j10 >> 32)) * f10);
        float f11 = i10;
        setPivotY(Float.intBitsToFloat((int) (4294967295L & this.H)) * f11);
        long jA = kb.a2.a(f10, f11);
        q1 q1Var = this.f32580e;
        if (!c1.f.a(q1Var.f32647d, jA)) {
            q1Var.f32647d = jA;
            q1Var.f32651h = true;
        }
        setOutlineProvider(q1Var.b() != null ? L : null);
        layout(getLeft(), getTop(), getLeft() + i4, getTop() + i10);
        l();
        this.G.d();
    }

    @Override // s1.a1
    public final void g(float[] fArr) {
        float[] fArrA = this.G.a(this);
        if (fArrA != null) {
            d1.c0.e(fArr, fArrA);
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final i1 getContainer() {
        return this.f32577b;
    }

    public long getLayerId() {
        return this.J;
    }

    public final s getOwnerView() {
        return this.f32576a;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return f2.a(this.f32576a);
        }
        return -1L;
    }

    @Override // s1.a1
    public final void h(long j) {
        int i4 = m2.i.f28111c;
        int i10 = (int) (j >> 32);
        int left = getLeft();
        ea.m mVar = this.G;
        if (i10 != left) {
            offsetLeftAndRight(i10 - getLeft());
            mVar.d();
        }
        int i11 = (int) (j & 4294967295L);
        if (i11 != getTop()) {
            offsetTopAndBottom(i11 - getTop());
            mVar.d();
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.I;
    }

    @Override // s1.a1
    public final void i() {
        if (!this.D || P) {
            return;
        }
        f0.B(this);
        setInvalidated(false);
    }

    @Override // android.view.View, s1.a1
    public final void invalidate() {
        if (this.D) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f32576a.invalidate();
    }

    @Override // s1.a1
    public final long j(boolean z2, long j) {
        ea.m mVar = this.G;
        if (!z2) {
            return d1.c0.b(mVar.b(this), j);
        }
        float[] fArrA = mVar.a(this);
        return fArrA != null ? d1.c0.b(fArrA, j) : c1.c.f2937c;
    }

    @Override // s1.a1
    public final void k(c1.b bVar, boolean z2) {
        ea.m mVar = this.G;
        if (!z2) {
            d1.c0.c(mVar.b(this), bVar);
            return;
        }
        float[] fArrA = mVar.a(this);
        if (fArrA != null) {
            d1.c0.c(fArrA, bVar);
            return;
        }
        bVar.f2932a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bVar.f2933b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bVar.f2934c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bVar.f2935d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final void l() {
        Rect rect;
        if (this.f32581f) {
            Rect rect2 = this.C;
            if (rect2 == null) {
                this.C = new Rect(0, 0, getWidth(), getHeight());
            } else {
                kotlin.jvm.internal.m.c(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.C;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    public final void setCameraDistancePx(float f10) {
        setCameraDistance(f10 * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
    }
}
