package se;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final od.c f32163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f32166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32167e;

    public v(byte[] bArr, int i4, int i10, int i11, int i12) {
        this.f32163a = new od.c(bArr, i4, i10);
        this.f32165c = i12;
        this.f32164b = i11;
        if (i4 * i10 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i4 + "x" + i10 + " > " + bArr.length);
    }
}
