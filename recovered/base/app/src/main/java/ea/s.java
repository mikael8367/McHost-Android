package ea;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20810b;

    public /* synthetic */ s(Object obj, int i4) {
        this.f20809a = i4;
        this.f20810b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        switch (this.f20809a) {
            case 0:
                t tVar = (t) this.f20810b;
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "Binder has died: ".concat(tVar.f20813c));
                }
                ArrayList arrayList = tVar.f20814d;
                synchronized (arrayList) {
                    arrayList.clear();
                    break;
                }
                tVar.c(new q(tVar, 1));
                return;
            case 1:
                ga.h hVar = (ga.h) this.f20810b;
                int i4 = 0;
                hVar.f22182b.c("reportBinderDeath", new Object[0]);
                if (hVar.f22189i.get() != null) {
                    throw new ClassCastException();
                }
                hVar.f22182b.c("%s : Binder has died.", hVar.f22183c);
                ArrayList arrayList2 = hVar.f22184d;
                int size = arrayList2.size();
                while (i4 < size) {
                    Object obj = arrayList2.get(i4);
                    i4++;
                    RemoteException remoteException = new RemoteException(String.valueOf(hVar.f22183c).concat(" : Binder has died."));
                    TaskCompletionSource taskCompletionSource = ((ga.e) obj).f22174a;
                    if (taskCompletionSource != null) {
                        taskCompletionSource.trySetException(remoteException);
                    }
                }
                hVar.f22184d.clear();
                synchronized (hVar.f22186f) {
                    hVar.c();
                    break;
                }
                return;
            default:
                ia.c cVar = (ia.c) this.f20810b;
                int i10 = 0;
                cVar.f23694b.b("reportBinderDeath", new Object[0]);
                if (cVar.j.get() != null) {
                    throw new ClassCastException();
                }
                cVar.f23694b.b("%s : Binder has died.", cVar.f23695c);
                ArrayList arrayList3 = cVar.f23696d;
                int size2 = arrayList3.size();
                while (i10 < size2) {
                    Object obj2 = arrayList3.get(i10);
                    i10++;
                    ((ia.z) obj2).a(new RemoteException(String.valueOf(cVar.f23695c).concat(" : Binder has died.")));
                }
                cVar.f23696d.clear();
                synchronized (cVar.f23698f) {
                    cVar.e();
                    break;
                }
                return;
        }
    }
}
