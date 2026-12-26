package ea;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20802a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f20803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20804c;

    public o(String str, a aVar) {
        this.f20804c = str;
        this.f20803b = aVar;
    }

    public final boolean a(int i4) {
        int i10 = this.f20802a;
        String str = this.f20804c;
        if (i10 == i4) {
            Log.w("HsdpOverlay", "targetPackage: " + str + " status was already set to " + i4);
            return false;
        }
        if (i10 == 4) {
            Log.w("HsdpOverlay", "targetPackage: " + str + " status was destroyed so cannot be updated");
            return false;
        }
        if (Log.isLoggable("HsdpOverlay", 4)) {
            Log.i("HsdpOverlay", "targetPackage: " + str + " status: " + this.f20802a + "->" + i4);
        }
        if (i4 == 2) {
            Bundle bundle = new Bundle();
            bundle.putString("targetPackage", str);
            this.f20803b.t(bundle);
        } else if (i4 == 3) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("targetPackage", str);
            this.f20803b.C(bundle2);
        } else if (i4 != 4) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("targetPackage", str);
            bundle3.putBoolean("dldpRedirect", true);
            this.f20803b.C(bundle3);
        } else if (this.f20802a == 2) {
            Bundle bundle4 = new Bundle();
            bundle4.putString("targetPackage", str);
            bundle4.putString("errorMessage", "HSDP overlay destroyed");
            this.f20803b.C(bundle4);
        }
        this.f20802a = i4;
        return true;
    }

    public final String toString() {
        int i4 = this.f20802a;
        String strValueOf = String.valueOf(this.f20803b);
        StringBuilder sb2 = new StringBuilder("HsdpOverlay{'");
        sb2.append(this.f20804c);
        sb2.append("': ");
        sb2.append(i4);
        sb2.append(", ");
        return l.c.n(sb2, strValueOf, "}");
    }
}
