package i0;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import d1.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends RippleDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f23592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f23593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23594d;

    public s(boolean z2) {
        super(ColorStateList.valueOf(-16777216), null, z2 ? new ColorDrawable(-1) : null);
        this.f23591a = z2;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f23591a) {
            this.f23594d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f23594d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f23594d;
    }
}
