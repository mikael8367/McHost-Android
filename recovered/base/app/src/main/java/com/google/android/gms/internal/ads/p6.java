package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p6 implements g3, f90 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p6 f11531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p6 f11532d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11534b;

    static {
        int i4 = 0;
        f11531c = new p6(i4, true);
        f11532d = new p6(i4, false);
    }

    public /* synthetic */ p6(int i4) {
        this.f11533a = i4;
    }

    public String toString() {
        switch (this.f11533a) {
            case 0:
                boolean z2 = !this.f11534b;
                StringBuilder sb2 = new StringBuilder(String.valueOf(z2).length() + 33);
                sb2.append("IncorrectFragmentation{expected=");
                sb2.append(z2);
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        c90 c90Var = (c90) obj;
        switch (this.f11533a) {
            case 1:
                c90Var.e(this.f11534b);
                break;
            default:
                c90Var.n(this.f11534b);
                break;
        }
    }

    public /* synthetic */ p6(int i4, boolean z2) {
        this.f11533a = i4;
        this.f11534b = z2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    public p6(k71 k71Var, t61 t61Var) throws f61 {
        this.f11533a = 5;
        int i4 = t61Var.f13144a;
        ByteBuffer byteBuffer = t61Var.f13145b;
        boolean z2 = false;
        iz.l(i4 == 6 || i4 == 3);
        int iMin = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        gl0 gl0Var = new gl0(bArr, iMin);
        if (!k71Var.f9732a) {
            if (!gl0Var.g()) {
                int iH = gl0Var.h(2);
                boolean zG = gl0Var.g();
                if (k71Var.f9733b) {
                    throw new f61();
                }
                if (zG) {
                    boolean zG2 = (iH == 3 || iH == 0) ? true : gl0Var.g();
                    gl0Var.e();
                    if (k71Var.f9735d) {
                        if (gl0Var.g()) {
                            if (k71Var.f9736e) {
                                gl0Var.e();
                            } else {
                                throw new f61();
                            }
                        }
                        if (!k71Var.f9734c) {
                            if (iH != 3) {
                                gl0Var.e();
                            }
                            gl0Var.f(k71Var.f9737f);
                            if (iH != 2 && iH != 0 && !zG2) {
                                gl0Var.f(3);
                            }
                            if (iH == 3 || iH == 0 || gl0Var.h(8) != 0) {
                                z2 = true;
                            }
                        } else {
                            throw new f61();
                        }
                    } else {
                        throw new f61();
                    }
                } else {
                    z2 = true;
                }
            }
            this.f11534b = z2;
            return;
        }
        throw new f61();
    }
}
