package t2;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f32762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f32763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f32767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PendingIntent f32768g;

    public h(int i4, CharSequence charSequence, PendingIntent pendingIntent) {
        IconCompat iconCompatA = i4 == 0 ? null : IconCompat.a(i4);
        Bundle bundle = new Bundle();
        this.f32765d = true;
        this.f32763b = iconCompatA;
        if (iconCompatA != null && iconCompatA.c() == 2) {
            this.f32766e = iconCompatA.b();
        }
        this.f32767f = n.b(charSequence);
        this.f32768g = pendingIntent;
        this.f32762a = bundle;
        this.f32764c = true;
        this.f32765d = true;
    }
}
