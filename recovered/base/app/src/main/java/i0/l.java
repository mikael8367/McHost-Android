package i0;

import af.x2;
import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.lifecycle.h0;
import d1.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f23576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f23577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f23578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f23579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kg.a f23580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f23575f = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] C = new int[0];

    private final void setRippleState(boolean z2) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f23579d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l10 = this.f23578c;
        long jLongValue = jCurrentAnimationTimeMillis - (l10 != null ? l10.longValue() : 0L);
        if (z2 || jLongValue >= 5) {
            int[] iArr = z2 ? f23575f : C;
            s sVar = this.f23576a;
            if (sVar != null) {
                sVar.setState(iArr);
            }
        } else {
            h0 h0Var = new h0(this, 8);
            this.f23579d = h0Var;
            postDelayed(h0Var, 50L);
        }
        this.f23578c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(l lVar) {
        s sVar = lVar.f23576a;
        if (sVar != null) {
            sVar.setState(C);
        }
        lVar.f23579d = null;
    }

    public final void b(w.m mVar, boolean z2, long j, int i4, long j10, float f10, a2.a aVar) {
        if (this.f23576a == null || !Boolean.valueOf(z2).equals(this.f23577b)) {
            s sVar = new s(z2);
            setBackground(sVar);
            this.f23576a = sVar;
            this.f23577b = Boolean.valueOf(z2);
        }
        s sVar2 = this.f23576a;
        kotlin.jvm.internal.m.c(sVar2);
        this.f23580e = aVar;
        e(f10, i4, j, j10);
        if (z2) {
            sVar2.setHotspot(c1.c.d(mVar.f34484a), c1.c.e(mVar.f34484a));
        } else {
            sVar2.setHotspot(sVar2.getBounds().centerX(), sVar2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f23580e = null;
        h0 h0Var = this.f23579d;
        if (h0Var != null) {
            removeCallbacks(h0Var);
            h0 h0Var2 = this.f23579d;
            kotlin.jvm.internal.m.c(h0Var2);
            h0Var2.run();
        } else {
            s sVar = this.f23576a;
            if (sVar != null) {
                sVar.setState(C);
            }
        }
        s sVar2 = this.f23576a;
        if (sVar2 == null) {
            return;
        }
        sVar2.setVisible(false, false);
        unscheduleDrawable(sVar2);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(float f10, int i4, long j, long j10) {
        s sVar = this.f23576a;
        if (sVar == null) {
            return;
        }
        Integer num = sVar.f23593c;
        if (num == null || num.intValue() != i4) {
            sVar.f23593c = Integer.valueOf(i4);
            r.f23590a.a(sVar, i4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f10 *= 2;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        long jC = u.c(f10, j10);
        u uVar = sVar.f23592b;
        if (!(uVar == null ? false : u.d(uVar.f19351a, jC))) {
            sVar.f23592b = new u(jC);
            sVar.setColor(ColorStateList.valueOf(d1.h0.u(jC)));
        }
        Rect rect = new Rect(0, 0, x2.q(c1.f.d(j)), x2.q(c1.f.b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        sVar.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        kg.a aVar = this.f23580e;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
    }
}
