package ra;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements com.google.android.gms.common.api.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f31521a = new AtomicReference();

    @Override // com.google.android.gms.common.api.internal.b
    public final void a(boolean z2) {
        synchronized (e.f31524k) {
            try {
                ArrayList arrayList = new ArrayList(e.f31525l.values());
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    e eVar = (e) obj;
                    if (eVar.f31530e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        Iterator it = eVar.f31534i.iterator();
                        while (it.hasNext()) {
                            e eVar2 = ((b) it.next()).f31520a;
                            if (!z2) {
                                ((zb.c) eVar2.f31533h.get()).a();
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
