package okhttp3;

import java.util.ArrayList;
import java.util.UUID;
import kj.d;
import kotlin.jvm.internal.m;
import ph.a0;
import ph.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MultipartBody extends RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f28977b = 0;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {
        public Builder() {
            String string = UUID.randomUUID().toString();
            m.e(string, "randomUUID().toString()");
            k kVar = k.f30008d;
            d.i(string);
            int i4 = MultipartBody.f28977b;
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

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Part {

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
    }

    static {
        new Companion(0);
        MediaType.f28972c.getClass();
        MediaType.Companion.a("multipart/mixed");
        MediaType.Companion.a("multipart/alternative");
        MediaType.Companion.a("multipart/digest");
        MediaType.Companion.a("multipart/parallel");
        MediaType.Companion.a("multipart/form-data");
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        throw null;
    }

    @Override // okhttp3.RequestBody
    public final MediaType b() {
        return null;
    }

    @Override // okhttp3.RequestBody
    public final void d(a0 a0Var) {
        throw null;
    }
}
