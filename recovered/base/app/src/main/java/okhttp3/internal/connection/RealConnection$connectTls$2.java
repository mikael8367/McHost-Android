package okhttp3.internal.connection;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kg.a;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import okhttp3.Handshake;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
final class RealConnection$connectTls$2 extends n implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RealConnection f29166a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealConnection$connectTls$2(RealConnection realConnection) {
        super(0);
        this.f29166a = realConnection;
    }

    @Override // kg.a
    public final Object invoke() {
        Handshake handshake = this.f29166a.f29150e;
        m.c(handshake);
        List<Certificate> listA = handshake.a();
        ArrayList arrayList = new ArrayList(wf.n.T(listA, 10));
        for (Certificate certificate : listA) {
            m.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
