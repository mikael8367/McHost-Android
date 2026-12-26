package zb;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import bb.r;
import cf.g1;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.internal.ads.y0;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.components.ComponentRegistrar;
import d1.e0;
import d1.h0;
import d1.m0;
import ea.p;
import ea.z;
import f2.s;
import f2.t;
import f2.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.m;
import m2.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class d implements a6.f, l4.b, ag.g, m0, d8.c, p, w, f9.b, f9.c, SuccessContinuation, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f37142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d f37143c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37144a;

    public /* synthetic */ d(int i4) {
        this.f37144a = i4;
    }

    public static Typeface h(String str, s sVar, int i4) {
        if (i4 == 0 && m.a(sVar, s.f21564e) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), sVar.f21566a, i4 == 1);
    }

    @Override // f9.b
    public int a(Context context, String str, boolean z2) {
        return f9.d.d(context, str, z2);
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        k9.c cVar = (k9.c) ((k9.b) obj).m();
        k9.f fVar = new k9.f((TaskCompletionSource) obj2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        int i4 = k9.a.f25501a;
        parcelObtain.writeInt(1);
        g1.L(parcelObtain, g1.K(parcelObtain, 20293));
        parcelObtain.writeStrongBinder(fVar);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            cVar.f25502a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // f2.w
    public Typeface b(int i4, s sVar) {
        return h(null, sVar, i4);
    }

    @Override // f9.b
    public int c(Context context, String str) {
        return f9.d.a(context, str);
    }

    @Override // ea.p
    public Object d(IBinder iBinder) {
        int i4 = da.f.f19495b;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHsdpService");
        return iInterfaceQueryLocalInterface instanceof da.g ? (da.g) iInterfaceQueryLocalInterface : new da.e(iBinder, "com.google.android.play.core.hsdp.protocol.IHsdpService", 7);
    }

    @Override // d1.m0
    public h0 e(long j, l lVar, m2.b bVar) {
        return new e0(z.b(c1.c.f2936b, j));
    }

    @Override // f9.c
    public y0 f(Context context, String str, f9.b bVar) {
        int iA;
        switch (this.f37144a) {
            case 17:
                y0 y0Var = new y0();
                int iC = bVar.c(context, str);
                y0Var.f14685a = iC;
                if (iC != 0) {
                    y0Var.f14687c = -1;
                } else {
                    int iA2 = bVar.a(context, str, true);
                    y0Var.f14686b = iA2;
                    if (iA2 != 0) {
                        y0Var.f14687c = 1;
                    }
                }
                return y0Var;
            default:
                y0 y0Var2 = new y0();
                int iC2 = bVar.c(context, str);
                y0Var2.f14685a = iC2;
                int i4 = 1;
                int i10 = 0;
                if (iC2 != 0) {
                    iA = bVar.a(context, str, false);
                    y0Var2.f14686b = iA;
                } else {
                    iA = bVar.a(context, str, true);
                    y0Var2.f14686b = iA;
                }
                int i11 = y0Var2.f14685a;
                if (i11 == 0) {
                    if (iA == 0) {
                        i4 = 0;
                    }
                    y0Var2.f14687c = i4;
                    return y0Var2;
                }
                i10 = i11;
                if (i10 >= iA) {
                    i4 = -1;
                }
                y0Var2.f14687c = i4;
                return y0Var2;
        }
    }

    @Override // f2.w
    public Typeface g(t tVar, s sVar, int i4) {
        return h(tVar.f21567d, sVar, i4);
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public List j(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (bb.b bVar : componentRegistrar.getComponents()) {
            String str = bVar.f2233a;
            if (str != null) {
                bVar = new bb.b(str, bVar.f2234b, bVar.f2235c, bVar.f2236d, bVar.f2237e, new r(1, str, bVar), bVar.f2239g);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return Tasks.forResult(Boolean.TRUE);
    }

    public String toString() {
        switch (this.f37144a) {
            case 9:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    public d() {
        this.f37144a = 20;
        new HashMap();
        new HashMap();
        String property = System.getProperty("java.runtime.name");
        if (property != null && property.startsWith("Android Runtime")) {
            return;
        }
        try {
            Class.forName("java.beans.Introspector");
        } catch (ClassNotFoundException unused) {
        }
    }
}
