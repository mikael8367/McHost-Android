package okhttp3;

import java.util.ArrayList;
import ph.a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class FormBody extends RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MediaType f28941b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {
        public Builder() {
            new ArrayList();
            new ArrayList();
        }
    }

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
        MediaType.f28972c.getClass();
        f28941b = MediaType.Companion.a("application/x-www-form-urlencoded");
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        throw null;
    }

    @Override // okhttp3.RequestBody
    public final MediaType b() {
        return f28941b;
    }

    @Override // okhttp3.RequestBody
    public final void d(a0 a0Var) {
        throw null;
    }
}
