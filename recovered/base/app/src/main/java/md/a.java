package md;

import android.os.Handler;
import com.google.android.gms.internal.ads.lg;
import com.google.android.gms.internal.ads.zn0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f28171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28172c;

    public /* synthetic */ a(int i4, Object obj, boolean z2) {
        this.f28170a = i4;
        this.f28172c = obj;
        this.f28171b = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28170a) {
            case 0:
                b bVar = (b) this.f28172c;
                bVar.f28173a.e(this.f28171b);
                break;
            case 1:
                zn0 zn0Var = (zn0) ((lg) this.f28172c).f10216b;
                zn0Var.f15720b = this.f28171b;
                if (zn0Var.f15719a) {
                    Handler handler = (Handler) zn0Var.f15723e;
                    handler.removeCallbacksAndMessages(null);
                    if (zn0Var.f15720b) {
                        handler.postDelayed((se.g) zn0Var.f15724f, 300000L);
                    }
                }
                break;
            default:
                te.f fVar = (te.f) this.f28172c;
                fVar.f32927c.e(this.f28171b);
                break;
        }
    }
}
