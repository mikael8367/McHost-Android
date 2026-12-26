package cf;

import android.os.Handler;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.by1;
import com.google.android.gms.internal.ads.et1;
import com.google.android.gms.internal.ads.ex1;
import com.google.android.gms.internal.ads.fl0;
import com.google.android.gms.internal.ads.ht1;
import com.google.android.gms.internal.ads.mz;
import com.google.android.gms.internal.ads.nz;
import com.google.android.gms.internal.ads.ux1;
import com.google.android.gms.internal.ads.ve0;
import com.google.android.gms.internal.ads.zx1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e4 implements ve0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3573a;

    public long a(ByteBuffer byteBuffer) {
        com.google.android.gms.internal.ads.ac acVar;
        com.google.android.gms.internal.ads.zb zbVar;
        long j = this.f3573a;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            com.google.android.gms.internal.ads.xb xbVar = new com.google.android.gms.internal.ads.xb(new mz(byteBufferDuplicate), nz.f11061c);
            ArrayList arrayList = xbVar.f7718f;
            List ht1Var = arrayList;
            if (xbVar.f7714b != null) {
                ht1Var = arrayList;
                if (xbVar.f7715c != et1.C) {
                    ht1Var = new ht1(arrayList, xbVar);
                }
            }
            Iterator it = ht1Var.iterator();
            while (true) {
                acVar = null;
                if (!it.hasNext()) {
                    zbVar = null;
                    break;
                }
                com.google.android.gms.internal.ads.yb ybVar = (com.google.android.gms.internal.ads.yb) it.next();
                if (ybVar instanceof com.google.android.gms.internal.ads.zb) {
                    zbVar = (com.google.android.gms.internal.ads.zb) ybVar;
                    break;
                }
            }
            ArrayList arrayList2 = zbVar.f7718f;
            List<com.google.android.gms.internal.ads.yb> ht1Var2 = arrayList2;
            if (zbVar.f7714b != null) {
                ht1Var2 = arrayList2;
                if (zbVar.f7715c != et1.C) {
                    ht1Var2 = new ht1(arrayList2, zbVar);
                }
            }
            for (com.google.android.gms.internal.ads.yb ybVar2 : ht1Var2) {
                if (ybVar2 instanceof com.google.android.gms.internal.ads.ac) {
                    acVar = (com.google.android.gms.internal.ads.ac) ybVar2;
                    break;
                }
            }
            long j10 = (acVar.I * 1000) / acVar.H;
            this.f3573a = j10;
            return j10;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }

    @Override // com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public void mo33zza(Object obj) {
        fl0 fl0Var;
        ux1 ux1Var = (ux1) obj;
        long j = this.f3573a;
        zx1 zx1Var = ux1Var.f13708b;
        if (ux1Var.equals(zx1Var.f15835h) && (fl0Var = zx1Var.f15838l) != null) {
            by1 by1Var = (by1) fl0Var.f8039b;
            by1Var.f6704i1 = true;
            bc0 bc0Var = by1Var.X0;
            Handler handler = (Handler) bc0Var.f6535b;
            if (handler != null) {
                handler.post(new ex1(bc0Var, j));
            }
        }
    }
}
