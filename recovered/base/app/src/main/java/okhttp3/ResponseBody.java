package okhttp3;

import com.google.android.recaptcha.internal.a;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import ph.j;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ResponseBody implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f29050b = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BomAwareReader f29051a;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class BomAwareReader extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f29052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Charset f29053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public InputStreamReader f29055d;

        public BomAwareReader(j source, Charset charset) {
            m.f(source, "source");
            m.f(charset, "charset");
            this.f29052a = source;
            this.f29053b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            r rVar;
            this.f29054c = true;
            InputStreamReader inputStreamReader = this.f29055d;
            if (inputStreamReader != null) {
                inputStreamReader.close();
                rVar = r.f34459a;
            } else {
                rVar = null;
            }
            if (rVar == null) {
                this.f29052a.close();
            }
        }

        @Override // java.io.Reader
        public final int read(char[] cbuf, int i4, int i10) throws IOException {
            m.f(cbuf, "cbuf");
            if (this.f29054c) {
                throw new IOException("Stream closed");
            }
            InputStreamReader inputStreamReader = this.f29055d;
            if (inputStreamReader == null) {
                j jVar = this.f29052a;
                inputStreamReader = new InputStreamReader(jVar.k0(), Util.r(jVar, this.f29053b));
                this.f29055d = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, i4, i10);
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

    public final byte[] I() throws IOException {
        long jQ = Q();
        if (jQ > 2147483647L) {
            throw new IOException(a.j(jQ, "Cannot buffer entire body for content length: "));
        }
        j jVarL0 = l0();
        try {
            byte[] bArrT = jVarL0.t();
            jVarL0.close();
            int length = bArrT.length;
            if (jQ == -1 || jQ == length) {
                return bArrT;
            }
            throw new IOException("Content-Length (" + jQ + ") and stream length (" + length + ") disagree");
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(jVarL0, th2);
                throw th3;
            }
        }
    }

    public abstract long Q();

    public abstract MediaType X();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Util.c(l0());
    }

    public final InputStream k() {
        return l0().k0();
    }

    public abstract j l0();

    public final String m0() throws IOException {
        Charset charsetA;
        j jVarL0 = l0();
        try {
            MediaType mediaTypeX = X();
            if (mediaTypeX == null || (charsetA = mediaTypeX.a(sg.a.f32172a)) == null) {
                charsetA = sg.a.f32172a;
            }
            String strO = jVarL0.O(Util.r(jVarL0, charsetA));
            jVarL0.close();
            return strO;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(jVarL0, th2);
                throw th3;
            }
        }
    }
}
