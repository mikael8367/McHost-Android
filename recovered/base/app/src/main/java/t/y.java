package t;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f32478b;

    public y(float f10, float f11, float f12) {
        this.f32477a = f12;
        j0 j0Var = new j0();
        j0Var.f32397a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        j0Var.f32398b = dSqrt;
        j0Var.f32403g = 1.0f;
        if (f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        j0Var.f32403g = f10;
        j0Var.f32399c = false;
        if (((float) (dSqrt * dSqrt)) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        j0Var.f32398b = Math.sqrt(f11);
        j0Var.f32399c = false;
        this.f32478b = j0Var;
    }

    @Override // t.x
    public final float b(long j, float f10, float f11, float f12) {
        j0 j0Var = this.f32478b;
        j0Var.f32397a = f11;
        return Float.intBitsToFloat((int) (j0Var.a(f10, f12, j / 1000000) & 4294967295L));
    }

    @Override // t.x
    public final long c(float f10, float f11, float f12) {
        double dLog;
        long j;
        j0 j0Var = this.f32478b;
        double d10 = j0Var.f32398b;
        float f13 = j0Var.f32403g;
        float f14 = this.f32477a;
        double d11 = (float) (d10 * d10);
        double d12 = f13;
        double d13 = f12 / f14;
        double d14 = (f10 - f11) / f14;
        double d15 = 1.0f;
        double dSqrt = d12 * 2.0d * Math.sqrt(d11);
        double d16 = (dSqrt * dSqrt) - (d11 * 4.0d);
        double d17 = -dSqrt;
        p pVar = d16 < 0.0d ? new p(0.0d, Math.sqrt(Math.abs(d16))) : new p(Math.sqrt(d16), 0.0d);
        pVar.f32435a = (pVar.f32435a + d17) * 0.5d;
        pVar.f32436b *= 0.5d;
        p pVar2 = d16 < 0.0d ? new p(0.0d, Math.sqrt(Math.abs(d16))) : new p(Math.sqrt(d16), 0.0d);
        double d18 = -1;
        double d19 = pVar2.f32435a * d18;
        double d20 = pVar2.f32436b * d18;
        pVar2.f32435a = (d19 + d17) * 0.5d;
        pVar2.f32436b = d20 * 0.5d;
        if (d14 == 0.0d && d13 == 0.0d) {
            j = 0;
        } else {
            if (d14 < 0.0d) {
                d13 = -d13;
            }
            double dAbs = Math.abs(d14);
            double dAbs2 = Double.MAX_VALUE;
            if (d12 > 1.0d) {
                double d21 = pVar.f32435a;
                double d22 = pVar2.f32435a;
                double d23 = (d21 * dAbs) - d13;
                double d24 = d21 - d22;
                double d25 = d23 / d24;
                double d26 = dAbs - d25;
                dLog = Math.log(Math.abs(d15 / d26)) / d21;
                double dLog2 = Math.log(Math.abs(d15 / d25)) / d22;
                if (Double.isInfinite(dLog) || Double.isNaN(dLog)) {
                    dLog = dLog2;
                } else if (!Double.isInfinite(dLog2) && !Double.isNaN(dLog2)) {
                    dLog = Math.max(dLog, dLog2);
                }
                double d27 = d26 * d21;
                double dLog3 = Math.log(d27 / ((-d25) * d22)) / (d22 - d21);
                if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                    d15 = -d15;
                } else {
                    if (dLog3 > 0.0d) {
                        if ((-((Math.exp(dLog3 * d22) * d25) + (Math.exp(d21 * dLog3) * d26))) < d15) {
                            if (d25 > 0.0d && d26 < 0.0d) {
                                dLog = 0.0d;
                            }
                            d15 = -d15;
                        }
                    }
                    dLog = Math.log((-((d25 * d22) * d22)) / (d27 * d21)) / d24;
                }
                double d28 = d25 * d22;
                if (Math.abs((Math.exp(d22 * dLog) * d28) + (Math.exp(d21 * dLog) * d27)) >= 1.0E-4d) {
                    int i4 = 0;
                    while (dAbs2 > 0.001d && i4 < 100) {
                        i4++;
                        double d29 = d21 * dLog;
                        double d30 = d22 * dLog;
                        double dExp = dLog - ((((Math.exp(d30) * d25) + (Math.exp(d29) * d26)) + d15) / ((Math.exp(d30) * d28) + (Math.exp(d29) * d27)));
                        dAbs2 = Math.abs(dLog - dExp);
                        dLog = dExp;
                    }
                }
            } else if (d12 < 1.0d) {
                double d31 = pVar.f32435a;
                double d32 = (d13 - (d31 * dAbs)) / pVar.f32436b;
                dLog = Math.log(d15 / Math.sqrt((d32 * d32) + (dAbs * dAbs))) / d31;
            } else {
                double d33 = pVar.f32435a;
                double d34 = d33 * dAbs;
                double d35 = d13 - d34;
                double dLog4 = Math.log(Math.abs(d15 / dAbs)) / d33;
                double dLog5 = Math.log(Math.abs(d15 / d35));
                double dLog6 = dLog5;
                for (int i10 = 0; i10 < 6; i10++) {
                    dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d33));
                }
                double d36 = dLog6 / d33;
                if (Double.isInfinite(dLog4) || Double.isNaN(dLog4)) {
                    dLog4 = d36;
                } else if (!Double.isInfinite(d36) && !Double.isNaN(d36)) {
                    dLog4 = Math.max(dLog4, d36);
                }
                double d37 = (-(d34 + d35)) / (d33 * d35);
                double d38 = d33 * d37;
                double dExp2 = (Math.exp(d38) * d35 * d37) + (Math.exp(d38) * dAbs);
                if (Double.isNaN(d37) || d37 <= 0.0d) {
                    d15 = -d15;
                } else if (d37 <= 0.0d || (-dExp2) >= d15) {
                    dLog4 = (-(2.0d / d33)) - (dAbs / d35);
                } else {
                    d15 = -d15;
                    dLog4 = (d35 >= 0.0d || dAbs <= 0.0d) ? dLog4 : 0.0d;
                }
                int i11 = 0;
                while (dAbs2 > 0.001d && i11 < 100) {
                    i11++;
                    double d39 = d33 * dLog4;
                    double dExp3 = dLog4 - (((Math.exp(d39) * ((d35 * dLog4) + dAbs)) + d15) / (Math.exp(d39) * (((((double) 1) + d39) * d35) + d34)));
                    dAbs2 = Math.abs(dLog4 - dExp3);
                    dLog4 = dExp3;
                }
                dLog = dLog4;
            }
            j = (long) (dLog * 1000.0d);
        }
        return j * 1000000;
    }

    @Override // t.x
    public final float d(float f10, float f11, float f12) {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // t.x
    public final float e(long j, float f10, float f11, float f12) {
        j0 j0Var = this.f32478b;
        j0Var.f32397a = f11;
        return Float.intBitsToFloat((int) (j0Var.a(f10, f12, j / 1000000) >> 32));
    }
}
