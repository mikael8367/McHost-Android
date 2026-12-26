package v8;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f34226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f34228c;

    public /* synthetic */ p(boolean z2, String str, o oVar) {
        this.f34226a = z2;
        this.f34227b = str;
        this.f34228c = oVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        boolean z2 = this.f34226a;
        String str = this.f34227b;
        o oVar = this.f34228c;
        String str2 = (z2 || !r.b(str, oVar, true, false).f34244a) ? "not allowed" : "debug cert rejected";
        for (int i4 = 0; i4 < 2; i4++) {
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
                if (messageDigest != null) {
                    z.h(messageDigest);
                    return str2 + ": pkg=" + str + ", sha256=" + b9.b.b(messageDigest.digest(oVar.f34225c)) + ", atk=" + z2 + ", ver=12451000.false";
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        messageDigest = null;
        z.h(messageDigest);
        return str2 + ": pkg=" + str + ", sha256=" + b9.b.b(messageDigest.digest(oVar.f34225c)) + ", atk=" + z2 + ", ver=12451000.false";
    }
}
