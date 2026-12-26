package za;

import bf.f1;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Iterator;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37066a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f37067b;

    public b0(FirebaseAuth firebaseAuth) {
        this.f37067b = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37066a) {
            case 0:
                FirebaseAuth firebaseAuth = this.f37067b;
                Iterator it = firebaseAuth.f18326c.iterator();
                while (it.hasNext()) {
                    ((f1) it.next()).a(firebaseAuth);
                }
                return;
            default:
                FirebaseAuth firebaseAuth2 = this.f37067b;
                Iterator it2 = firebaseAuth2.f18327d.iterator();
                if (it2.hasNext()) {
                    throw f0.l(it2);
                }
                Iterator it3 = firebaseAuth2.f18325b.iterator();
                if (it3.hasNext()) {
                    throw f0.l(it3);
                }
                return;
        }
    }

    public b0(FirebaseAuth firebaseAuth, gc.b bVar) {
        this.f37067b = firebaseAuth;
    }
}
