package okhttp3.internal.http2;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Settings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f29380b = new int[10];

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public final int a() {
        if ((this.f29379a & 128) != 0) {
            return this.f29380b[7];
        }
        return 65535;
    }

    public final void b(Settings other) {
        m.f(other, "other");
        for (int i4 = 0; i4 < 10; i4++) {
            if (((1 << i4) & other.f29379a) != 0) {
                c(i4, other.f29380b[i4]);
            }
        }
    }

    public final void c(int i4, int i10) {
        if (i4 >= 0) {
            int[] iArr = this.f29380b;
            if (i4 >= iArr.length) {
                return;
            }
            this.f29379a = (1 << i4) | this.f29379a;
            iArr[i4] = i10;
        }
    }
}
