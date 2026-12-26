package b3;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.internal.ads.aq0;
import com.google.android.gms.internal.ads.ba0;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.dv1;
import com.google.android.gms.internal.ads.hg;
import com.google.android.gms.internal.ads.hm;
import com.google.android.gms.internal.ads.hw1;
import com.google.android.gms.internal.ads.i21;
import com.google.android.gms.internal.ads.iz;
import com.google.android.gms.internal.ads.jw1;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.internal.ads.kz;
import com.google.android.gms.internal.ads.ne;
import com.google.android.gms.internal.ads.ou1;
import com.google.android.gms.internal.ads.pu1;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.se0;
import com.google.android.gms.internal.ads.ty;
import com.google.android.gms.internal.ads.yy;
import com.google.android.gms.internal.ads.zr0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import s5.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1913c;

    public /* synthetic */ a(dv1 dv1Var, int i4, boolean z2) {
        this.f1911a = 8;
        this.f1913c = dv1Var;
        this.f1912b = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ne neVarC;
        switch (this.f1911a) {
            case 0:
                n6.a aVar = (n6.a) this.f1913c;
                int i4 = this.f1912b;
                bi.b bVar = (bi.b) aVar.f28395b;
                if (bVar != null) {
                    bVar.h(i4);
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) this.f1913c;
                int size = arrayList.size();
                if (this.f1912b != 1) {
                    for (int i10 = 0; i10 < size; i10++) {
                        ((b4.h) arrayList.get(i10)).a();
                    }
                } else {
                    for (int i11 = 0; i11 < size; i11++) {
                        ((b4.h) arrayList.get(i11)).b();
                    }
                }
                break;
            case 2:
                ((p) this.f1913c).b(this.f1912b);
                break;
            case 3:
                int i12 = this.f1912b;
                hg hgVar = (hg) this.f1913c;
                if (i12 > 0) {
                    try {
                        Thread.sleep(i12 * 1000);
                        break;
                    } catch (InterruptedException unused) {
                    }
                }
                try {
                    Context context = hgVar.f8636a;
                    neVarC = r41.c(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
                } catch (Throwable unused2) {
                    neVarC = null;
                }
                hg hgVar2 = (hg) this.f1913c;
                hgVar2.f8643h = neVarC;
                int i13 = this.f1912b;
                if (i13 < 4) {
                    if (neVarC == null || !neVarC.z0() || neVarC.A0().equals("0000000000000000000000000000000000000000000000000000000000000000") || !neVarC.E0() || !neVarC.F0().z() || neVarC.F0().A() == -2) {
                        int i14 = i13 + 1;
                        if (hgVar2.f8646l) {
                            Future<?> futureSubmit = hgVar2.f8637b.submit(new a(hgVar2, i14, 3));
                            if (i14 == 0) {
                                hgVar2.f8644i = futureSubmit;
                            }
                            break;
                        }
                    }
                }
                break;
            case 4:
                hm hmVar = (hm) this.f1913c;
                int i15 = this.f1912b;
                se0 se0Var = hmVar.f8687d;
                if (se0Var != null) {
                    bc0 bc0VarA = se0Var.a();
                    bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "cct_nav");
                    bc0VarA.v("cct_navs", String.valueOf(i15));
                    bc0VarA.w();
                }
                break;
            case 5:
                ty tyVar = (ty) this.f1913c;
                int i16 = this.f1912b;
                yy yyVar = tyVar.M;
                if (yyVar != null) {
                    yyVar.onWindowVisibilityChanged(i16);
                }
                break;
            case 6:
                kz kzVar = (kz) this.f1913c;
                int i17 = this.f1912b;
                yy yyVar2 = kzVar.C;
                if (yyVar2 != null) {
                    yyVar2.onWindowVisibilityChanged(i17);
                }
                break;
            case 7:
                ((i21) this.f1913c).b(this.f1912b + 1);
                break;
            case 8:
                dv1 dv1Var = (dv1) this.f1913c;
                int i18 = dv1Var.f7412a[this.f1912b].f6354a.f15441b;
                jw1 jw1Var = dv1Var.R;
                jw1Var.h(jw1Var.l(), 1033, new hw1(2));
                break;
            default:
                bc0 bc0Var = (bc0) this.f1913c;
                int i19 = this.f1912b;
                bc0Var.getClass();
                String str = zr0.f15760a;
                pu1 pu1Var = (pu1) bc0Var.f6536c;
                ou1 ou1Var = new ou1(i19);
                ba0 ba0Var = pu1Var.f11749a.V;
                iz.N(Looper.myLooper() == ((aq0) ba0Var.f6522c).f6314a.getLooper());
                ba0Var.f6520a++;
                ka1 ka1Var = new ka1(20, ba0Var, ou1Var);
                aq0 aq0Var = (aq0) ba0Var.f6521b;
                if (aq0Var.f6314a.getLooper().getThread().isAlive()) {
                    aq0Var.g(ka1Var);
                }
                ba0Var.w(Integer.valueOf(i19));
                break;
        }
    }

    public /* synthetic */ a(Object obj, int i4, int i10) {
        this.f1911a = i10;
        this.f1913c = obj;
        this.f1912b = i4;
    }

    public a(List list, int i4, Throwable th2) {
        this.f1911a = 1;
        r.e(list, "initCallbacks cannot be null");
        this.f1913c = new ArrayList(list);
        this.f1912b = i4;
    }
}
