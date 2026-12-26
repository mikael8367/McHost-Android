package fa;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.o;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ga.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21699b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21701d;

    public e(o oVar, IBinder iBinder) {
        this.f21700c = iBinder;
        this.f21701d = oVar;
    }

    @Override // ga.e
    public final void a() {
        HashMap map;
        ga.d bVar = null;
        int i4 = 0;
        switch (this.f21699b) {
            case 0:
                try {
                    g gVar = (g) this.f21701d;
                    ga.d dVar = gVar.f21706a.f22192m;
                    String str = gVar.f21707b;
                    Bundle bundle = new Bundle();
                    HashMap map2 = h.f21708a;
                    synchronized (h.class) {
                        map = h.f21708a;
                        map.put("java", 20002);
                    }
                    bundle.putInt("playcore_version_code", ((Integer) map.get("java")).intValue());
                    if (map.containsKey("native")) {
                        bundle.putInt("playcore_native_version", ((Integer) map.get("native")).intValue());
                    }
                    if (map.containsKey("unity")) {
                        bundle.putInt("playcore_unity_version", ((Integer) map.get("unity")).intValue());
                    }
                    g gVar2 = (g) this.f21701d;
                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f21700c;
                    String str2 = gVar2.f21707b;
                    f fVar = new f(gVar2, taskCompletionSource);
                    ga.b bVar2 = (ga.b) dVar;
                    bVar2.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    parcelObtain.writeString(str);
                    int i10 = ga.a.f22171a;
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(fVar);
                    try {
                        bVar2.f22172a.transact(2, parcelObtain, null, 1);
                        return;
                    } finally {
                        parcelObtain.recycle();
                    }
                } catch (RemoteException e10) {
                    g gVar3 = (g) this.f21701d;
                    a8.h hVar = g.f21705c;
                    Object[] objArr = {gVar3.f21707b};
                    hVar.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", a8.h.f(hVar.f297a, "error requesting in-app review for %s", objArr), e10);
                    }
                    ((TaskCompletionSource) this.f21700c).trySetException(new RuntimeException(e10));
                    return;
                }
            default:
                ga.h hVar2 = (ga.h) ((o) this.f21701d).f1707b;
                IBinder iBinder = (IBinder) this.f21700c;
                int i11 = ga.c.f22173b;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    bVar = iInterfaceQueryLocalInterface instanceof ga.d ? (ga.d) iInterfaceQueryLocalInterface : new ga.b(iBinder);
                }
                hVar2.f22192m = bVar;
                a8.h hVar3 = hVar2.f22182b;
                hVar3.c("linkToDeath", new Object[0]);
                try {
                    ((ga.b) hVar2.f22192m).f22172a.linkToDeath(hVar2.j, 0);
                    break;
                } catch (RemoteException e11) {
                    Object[] objArr2 = new Object[0];
                    hVar3.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", a8.h.f(hVar3.f297a, "linkToDeath failed", objArr2), e11);
                    }
                }
                hVar2.f22187g = false;
                ArrayList arrayList = hVar2.f22184d;
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((Runnable) obj).run();
                }
                hVar2.f22184d.clear();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f21700c = taskCompletionSource2;
        this.f21701d = gVar;
    }
}
