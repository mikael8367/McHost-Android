package w2;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f34512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f34513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34514c;

    public h(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f34512a = colorStateList;
        this.f34513b = configuration;
        this.f34514c = theme == null ? 0 : theme.hashCode();
    }
}
