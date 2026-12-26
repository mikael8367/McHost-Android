package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k71 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9740i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f9741k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte f9742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte f9743m;

    /* JADX WARN: Code duplicated, block: B:68:0x011d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0125  */
    public k71(t61 t61Var) {
        byte bH;
        int i4 = t61Var.f13144a;
        ByteBuffer byteBuffer = t61Var.f13145b;
        boolean zG = false;
        iz.l(i4 == 1);
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        gl0 gl0Var = new gl0(bArr, iRemaining);
        this.f9738g = gl0Var.h(3);
        gl0Var.e();
        boolean zG2 = gl0Var.g();
        this.f9732a = zG2;
        if (zG2) {
            gl0Var.h(5);
            this.f9733b = false;
            this.f9739h = false;
        } else {
            if (gl0Var.g()) {
                gl0Var.f(64);
                if (gl0Var.g()) {
                    int i10 = 0;
                    while (!gl0Var.g()) {
                        i10++;
                    }
                    if (i10 < 32) {
                        gl0Var.f(i10);
                    }
                }
                boolean zG3 = gl0Var.g();
                this.f9733b = zG3;
                if (zG3) {
                    gl0Var.f(47);
                }
            } else {
                this.f9733b = false;
            }
            this.f9739h = gl0Var.g();
            int iH = gl0Var.h(5);
            for (int i11 = 0; i11 <= iH; i11++) {
                gl0Var.f(12);
                if (i11 == 0) {
                    if (gl0Var.h(5) > 7) {
                        gl0Var.g();
                    }
                } else if (gl0Var.h(5) > 7) {
                    gl0Var.e();
                }
                if (this.f9733b) {
                    gl0Var.e();
                }
                if (this.f9739h && gl0Var.g()) {
                    if (i11 == 0) {
                        gl0Var.h(4);
                    } else {
                        gl0Var.f(4);
                    }
                }
            }
        }
        int iH2 = gl0Var.h(4);
        int iH3 = gl0Var.h(4);
        gl0Var.f(iH2 + 1);
        gl0Var.f(iH3 + 1);
        if (this.f9732a) {
            this.f9734c = false;
        } else {
            boolean zG4 = gl0Var.g();
            this.f9734c = zG4;
            if (zG4) {
                gl0Var.f(4);
                gl0Var.f(3);
            }
        }
        gl0Var.f(3);
        if (this.f9732a) {
            this.f9736e = true;
            this.f9735d = true;
            this.f9737f = 0;
        } else {
            gl0Var.f(4);
            boolean zG5 = gl0Var.g();
            if (zG5) {
                gl0Var.f(2);
            }
            if (gl0Var.g()) {
                this.f9735d = true;
            } else {
                boolean zG6 = gl0Var.g();
                this.f9735d = zG6;
                if (!zG6) {
                    this.f9736e = true;
                }
                if (zG5) {
                    this.f9737f = gl0Var.h(3) + 1;
                } else {
                    this.f9737f = 0;
                }
            }
            if (gl0Var.g()) {
                this.f9736e = true;
            } else {
                this.f9736e = gl0Var.g();
            }
            if (zG5) {
                this.f9737f = gl0Var.h(3) + 1;
            } else {
                this.f9737f = 0;
            }
        }
        gl0Var.f(3);
        boolean zG7 = gl0Var.g();
        if (this.f9738g == 2 && zG7) {
            this.f9740i = gl0Var.g();
        } else {
            this.f9740i = false;
        }
        if (this.f9738g != 1) {
            this.j = gl0Var.g();
        } else {
            this.j = false;
        }
        if (gl0Var.g()) {
            this.f9742l = (byte) gl0Var.h(8);
            this.f9743m = (byte) gl0Var.h(8);
            bH = (byte) gl0Var.h(8);
        } else {
            this.f9742l = (byte) 0;
            this.f9743m = (byte) 0;
            bH = 0;
        }
        if (this.j) {
            gl0Var.e();
            this.f9741k = false;
        } else if (this.f9742l == 1 && this.f9743m == 13 && bH == 0) {
            this.f9741k = false;
        } else {
            gl0Var.e();
            int i12 = this.f9738g;
            if (i12 == 0) {
                this.f9741k = true;
                zG = true;
            } else if (i12 == 1) {
                this.f9741k = false;
            } else if (this.f9740i) {
                boolean zG8 = gl0Var.g();
                this.f9741k = zG8;
                if (zG8) {
                    zG = gl0Var.g();
                }
            } else {
                this.f9741k = true;
            }
            if (this.f9741k && zG) {
                gl0Var.h(2);
            }
        }
        gl0Var.e();
    }
}
