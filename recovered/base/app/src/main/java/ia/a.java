package ia;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends z {
    public final /* synthetic */ IBinder C;
    public final /* synthetic */ androidx.room.o D;

    public a(androidx.room.o oVar, IBinder iBinder) {
        this.D = oVar;
        this.C = iBinder;
    }

    @Override // ia.z
    public final void b() {
        c cVar = (c) this.D.f1707b;
        cVar.f23705n = (IInterface) cVar.f23701i.a(this.C);
        y yVar = cVar.f23694b;
        int i4 = 0;
        yVar.b("linkToDeath", new Object[0]);
        try {
            cVar.f23705n.asBinder().linkToDeath(cVar.f23702k, 0);
        } catch (RemoteException e10) {
            yVar.a(e10, "linkToDeath failed", new Object[0]);
        }
        cVar.f23699g = false;
        ArrayList arrayList = cVar.f23696d;
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((Runnable) obj).run();
        }
        cVar.f23696d.clear();
    }
}
