package n2;

import java.util.Arrays;
import kj.e;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f28364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f28365b;

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f28364a = fArr;
        this.f28365b = fArr2;
    }

    @Override // n2.a
    public final float a(float f10) {
        return e.i(f10, this.f28365b, this.f28364a);
    }

    @Override // n2.a
    public final float b(float f10) {
        return e.i(f10, this.f28364a, this.f28365b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f28364a, cVar.f28364a) && Arrays.equals(this.f28365b, cVar.f28365b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f28365b) + (Arrays.hashCode(this.f28364a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f28364a);
        m.e(string, "toString(this)");
        sb2.append(string);
        sb2.append(", toDpValues=");
        String string2 = Arrays.toString(this.f28365b);
        m.e(string2, "toString(this)");
        sb2.append(string2);
        sb2.append('}');
        return sb2.toString();
    }
}
