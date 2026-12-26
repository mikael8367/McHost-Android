package te;

import android.graphics.Rect;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import se.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32952a;

    @Override // te.k
    public final float a(u uVar, u uVar2) {
        switch (this.f32952a) {
            case 0:
                if (uVar.f32161a <= 0 || uVar.f32162b <= 0) {
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                u uVarA = uVar.a(uVar2);
                float f10 = uVarA.f32161a * 1.0f;
                float fPow = f10 / uVar.f32161a;
                if (fPow > 1.0f) {
                    fPow = (float) Math.pow(1.0f / fPow, 1.1d);
                }
                float f11 = ((uVarA.f32162b * 1.0f) / uVar2.f32162b) + (f10 / uVar2.f32161a);
                return ((1.0f / f11) / f11) * fPow;
            case 1:
                if (uVar.f32161a <= 0 || uVar.f32162b <= 0) {
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                u uVarB = uVar.b(uVar2);
                float f12 = uVarB.f32161a;
                float fPow2 = (f12 * 1.0f) / uVar.f32161a;
                if (fPow2 > 1.0f) {
                    fPow2 = (float) Math.pow(1.0f / fPow2, 1.1d);
                }
                float f13 = ((uVar2.f32162b * 1.0f) / uVarB.f32162b) * ((uVar2.f32161a * 1.0f) / f12);
                return (((1.0f / f13) / f13) / f13) * fPow2;
            default:
                int i4 = uVar.f32161a;
                int i10 = uVar.f32162b;
                if (i4 <= 0 || i10 <= 0) {
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                int i11 = uVar2.f32161a;
                int i12 = uVar2.f32162b;
                float f14 = (i4 * 1.0f) / i11;
                if (f14 < 1.0f) {
                    f14 = 1.0f / f14;
                }
                float f15 = i10;
                float f16 = i12;
                float f17 = (f15 * 1.0f) / f16;
                if (f17 < 1.0f) {
                    f17 = 1.0f / f17;
                }
                float f18 = (1.0f / f14) / f17;
                float f19 = ((i4 * 1.0f) / f15) / ((i11 * 1.0f) / f16);
                if (f19 < 1.0f) {
                    f19 = 1.0f / f19;
                }
                return (((1.0f / f19) / f19) / f19) * f18;
        }
    }

    @Override // te.k
    public final Rect b(u uVar, u uVar2) {
        switch (this.f32952a) {
            case 0:
                u uVarA = uVar.a(uVar2);
                Log.i("j", "Preview: " + uVar + "; Scaled: " + uVarA + "; Want: " + uVar2);
                int i4 = uVarA.f32161a;
                int i10 = (i4 - uVar2.f32161a) / 2;
                int i11 = uVarA.f32162b;
                int i12 = (i11 - uVar2.f32162b) / 2;
                return new Rect(-i10, -i12, i4 - i10, i11 - i12);
            case 1:
                u uVarB = uVar.b(uVar2);
                Log.i("j", "Preview: " + uVar + "; Scaled: " + uVarB + "; Want: " + uVar2);
                int i13 = uVarB.f32161a;
                int i14 = (i13 - uVar2.f32161a) / 2;
                int i15 = uVarB.f32162b;
                int i16 = (i15 - uVar2.f32162b) / 2;
                return new Rect(-i14, -i16, i13 - i14, i15 - i16);
            default:
                return new Rect(0, 0, uVar2.f32161a, uVar2.f32162b);
        }
    }
}
