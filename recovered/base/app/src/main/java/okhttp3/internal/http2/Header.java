package okhttp3.internal.http2;

import kj.d;
import kotlin.jvm.internal.m;
import ph.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Header {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f29244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f29245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f29246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f29247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f29248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f29249i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f29250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f29251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29252c;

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
        k kVar = k.f30008d;
        f29244d = d.i(":");
        f29245e = d.i(":status");
        f29246f = d.i(":method");
        f29247g = d.i(":path");
        f29248h = d.i(":scheme");
        f29249i = d.i(":authority");
    }

    public Header(k name, k value) {
        m.f(name, "name");
        m.f(value, "value");
        this.f29250a = name;
        this.f29251b = value;
        this.f29252c = value.d() + name.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return m.a(this.f29250a, header.f29250a) && m.a(this.f29251b, header.f29251b);
    }

    public final int hashCode() {
        return this.f29251b.hashCode() + (this.f29250a.hashCode() * 31);
    }

    public final String toString() {
        return this.f29250a.q() + ": " + this.f29251b.q();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(String name, String value) {
        this(d.i(name), d.i(value));
        m.f(name, "name");
        m.f(value, "value");
        k kVar = k.f30008d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(k name, String value) {
        this(name, d.i(value));
        m.f(name, "name");
        m.f(value, "value");
        k kVar = k.f30008d;
    }
}
