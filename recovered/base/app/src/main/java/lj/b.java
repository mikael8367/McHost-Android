package lj;

import hj.i;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f27859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pattern f27860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27861c;

    public b(i iVar, Pattern pattern, int i4) {
        this.f27859a = iVar;
        this.f27860b = pattern;
        this.f27861c = i4;
    }

    public final String toString() {
        return "Tuple tag=" + this.f27859a + " regexp=" + this.f27860b + " limit=" + this.f27861c;
    }
}
