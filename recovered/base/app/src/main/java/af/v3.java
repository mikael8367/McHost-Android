package af;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f894b;

    public v3(int[] iArr, int[] iArr2) {
        this.f893a = iArr;
        this.f894b = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3)) {
            return false;
        }
        v3 v3Var = (v3) obj;
        return kotlin.jvm.internal.m.a(this.f893a, v3Var.f893a) && kotlin.jvm.internal.m.a(this.f894b, v3Var.f894b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f894b) + (Arrays.hashCode(this.f893a) * 31);
    }

    public final String toString() {
        return "TilePixels(terrain=" + Arrays.toString(this.f893a) + ", biomes=" + Arrays.toString(this.f894b) + ')';
    }
}
