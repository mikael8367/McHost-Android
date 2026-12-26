package okhttp3;

import java.nio.charset.Charset;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import ph.a0;
import sg.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RequestBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f29026a = new Companion(0);

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [okhttp3.RequestBody$Companion$toRequestBody$2] */
        public static RequestBody$Companion$toRequestBody$2 a(final int i4, final MediaType mediaType, final byte[] bArr) {
            m.f(bArr, "<this>");
            long length = bArr.length;
            long j = 0;
            long j10 = i4;
            byte[] bArr2 = Util.f29067a;
            if ((j | j10) < 0 || j > length || length - j < j10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$2
                @Override // okhttp3.RequestBody
                public final long a() {
                    return i4;
                }

                @Override // okhttp3.RequestBody
                public final MediaType b() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public final void d(a0 a0Var) {
                    a0Var.J(i4, bArr);
                }
            };
        }

        public static RequestBody$Companion$toRequestBody$2 b(String str, MediaType mediaType) {
            m.f(str, "<this>");
            Charset charset = a.f32172a;
            if (mediaType != null) {
                MediaType.Companion companion = MediaType.f28972c;
                Charset charsetA = mediaType.a(null);
                if (charsetA == null) {
                    MediaType.f28972c.getClass();
                    mediaType = MediaType.Companion.b(mediaType + "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
            }
            byte[] bytes = str.getBytes(charset);
            m.e(bytes, "this as java.lang.String).getBytes(charset)");
            return a(bytes.length, mediaType, bytes);
        }

        private Companion() {
        }
    }

    public static final RequestBody$Companion$toRequestBody$2 c(String content, MediaType mediaType) {
        f29026a.getClass();
        m.f(content, "content");
        return Companion.b(content, mediaType);
    }

    public long a() {
        return -1L;
    }

    public abstract MediaType b();

    public abstract void d(a0 a0Var);
}
