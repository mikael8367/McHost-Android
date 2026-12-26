package z7;

import android.content.Context;
import android.os.Message;
import com.google.android.gms.internal.ads.mn;
import com.google.android.gms.internal.ads.tx0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends tx0 {
    @Override // com.google.android.gms.internal.ads.tx0
    public final void a(Message message) {
        try {
            super.a(message);
        } catch (Throwable th2) {
            u7.k kVar = u7.k.C;
            d0 d0Var = kVar.f33309c;
            Context context = kVar.f33314h.f7768e;
            if (context != null) {
                try {
                    if (((Boolean) mn.f10651b.o()).booleanValue()) {
                        b9.b.a(context, th2);
                    }
                } catch (IllegalStateException unused) {
                }
            }
            throw th2;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e10) {
            u7.k.C.f33314h.d("AdMobHandler.handleMessage", e10);
        }
    }
}
