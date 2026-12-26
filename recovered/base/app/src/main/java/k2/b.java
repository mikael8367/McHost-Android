package k2;

import af.x2;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import c1.f;
import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import d1.k0;
import l0.a0;
import l0.a1;
import l0.o0;
import l0.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f25419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f25420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a1 f25421c = p.M(new f(f.f2955c), o0.f26392e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f25422d = p.D(new a2.a(this, 20));

    public b(k0 k0Var, float f10) {
        this.f25419a = k0Var;
        this.f25420b = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float f10 = this.f25420b;
        if (!Float.isNaN(f10)) {
            textPaint.setAlpha(x2.q(l3.m(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * 255));
        }
        textPaint.setShader((Shader) this.f25422d.getValue());
    }
}
