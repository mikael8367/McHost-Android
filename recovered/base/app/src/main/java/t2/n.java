package t2;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.fatfrog.mchost.R;
import ic.v;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32773a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f32777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f32778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f32779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IconCompat f32780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32781i;
    public int j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ea.l f32783l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Bundle f32785n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f32788q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f32789r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Notification f32790s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f32791t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f32774b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f32775c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f32776d = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f32782k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32784m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f32786o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f32787p = 0;

    public n(Context context, String str) {
        Notification notification = new Notification();
        this.f32790s = notification;
        this.f32773a = context;
        this.f32788q = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.j = 0;
        this.f32791t = new ArrayList();
        this.f32789r = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification a() {
        Bundle bundle;
        v vVar = new v(this);
        n nVar = (n) vVar.f23815d;
        ea.l lVar = nVar.f32783l;
        if (lVar != null) {
            lVar.m(vVar);
        }
        Notification notificationBuild = ((Notification.Builder) vVar.f23814c).build();
        if (lVar != null) {
            nVar.f32783l.getClass();
        }
        if (lVar != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", lVar.o());
        }
        return notificationBuild;
    }

    public final void c(int i4, boolean z2) {
        Notification notification = this.f32790s;
        if (z2) {
            notification.flags = i4 | notification.flags;
        } else {
            notification.flags = (~i4) & notification.flags;
        }
    }

    public final void d(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f32773a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f1232k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f1234b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f32780h = iconCompat;
    }

    public final void e(ea.l lVar) {
        if (this.f32783l != lVar) {
            this.f32783l = lVar;
            if (((n) lVar.f20791a) != this) {
                lVar.f20791a = this;
                e(lVar);
            }
        }
    }
}
