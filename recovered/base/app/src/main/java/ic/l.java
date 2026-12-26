package ic;

import cf.a5;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements OnSuccessListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f23791b;

    public /* synthetic */ l(FirebaseMessaging firebaseMessaging, int i4) {
        this.f23790a = i4;
        this.f23791b = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z2;
        switch (this.f23790a) {
            case 0:
                a0 a0Var = (a0) obj;
                if (!this.f23791b.f18364f.h() || a0Var.f23747g.a() == null) {
                    return;
                }
                synchronized (a0Var) {
                    z2 = a0Var.f23746f;
                }
                if (z2) {
                    return;
                }
                a0Var.c(0L);
                return;
            default:
                FirebaseMessaging firebaseMessaging = this.f23791b;
                u8.a aVar = (u8.a) obj;
                r8.i iVar = FirebaseMessaging.f18356m;
                firebaseMessaging.getClass();
                if (aVar != null) {
                    a5.q(aVar.f33332a);
                    firebaseMessaging.f();
                    return;
                }
                return;
        }
    }
}
