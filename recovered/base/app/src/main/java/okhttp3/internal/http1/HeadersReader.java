package okhttp3.internal.http1;

import kotlin.jvm.internal.m;
import ph.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadersReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f29213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29214b;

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

    public HeadersReader(j source) {
        m.f(source, "source");
        this.f29213a = source;
        this.f29214b = 262144L;
    }
}
