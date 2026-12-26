package okhttp3.internal.connection;

import kg.a;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.internal.tls.CertificateChainCleaner;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
final class RealConnection$connectTls$1 extends n implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CertificatePinner f29163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Handshake f29164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Address f29165c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealConnection$connectTls$1(CertificatePinner certificatePinner, Handshake handshake, Address address) {
        super(0);
        this.f29163a = certificatePinner;
        this.f29164b = handshake;
        this.f29165c = address;
    }

    @Override // kg.a
    public final Object invoke() {
        CertificateChainCleaner certificateChainCleaner = this.f29163a.f28881b;
        m.c(certificateChainCleaner);
        return certificateChainCleaner.a(this.f29165c.f28854h.f28957d, this.f29164b.a());
    }
}
