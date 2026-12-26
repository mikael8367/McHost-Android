package okhttp3;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kg.a;
import kotlin.jvm.internal.n;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
final class Handshake$peerCertificates$2 extends n implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f28948a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$peerCertificates$2(a aVar) {
        super(0);
        this.f28948a = (n) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // kg.a
    public final Object invoke() {
        try {
            return (List) this.f28948a.invoke();
        } catch (SSLPeerUnverifiedException unused) {
            return t.f35060a;
        }
    }
}
