package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import cf.x5;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.ba0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ba0 f27955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.internal.j0 f27956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27957c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        p1.a(context);
        this.f27957c = false;
        o1.a(getContext(), this);
        ba0 ba0Var = new ba0(this);
        this.f27955a = ba0Var;
        ba0Var.o(null, R.attr.toolbarNavigationButtonStyle);
        com.google.android.gms.common.api.internal.j0 j0Var = new com.google.android.gms.common.api.internal.j0(this);
        this.f27956b = j0Var;
        j0Var.n(R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ba0 ba0Var = this.f27955a;
        if (ba0Var != null) {
            ba0Var.a();
        }
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        if (j0Var != null) {
            j0Var.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        q1 q1Var;
        ba0 ba0Var = this.f27955a;
        if (ba0Var == null || (q1Var = (q1) ba0Var.f6524e) == null) {
            return null;
        }
        return q1Var.f27964a;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        q1 q1Var;
        ba0 ba0Var = this.f27955a;
        if (ba0Var == null || (q1Var = (q1) ba0Var.f6524e) == null) {
            return null;
        }
        return q1Var.f27965b;
    }

    public ColorStateList getSupportImageTintList() {
        q1 q1Var;
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        if (j0Var == null || (q1Var = (q1) j0Var.f6015d) == null) {
            return null;
        }
        return q1Var.f27964a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        q1 q1Var;
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        if (j0Var == null || (q1Var = (q1) j0Var.f6015d) == null) {
            return null;
        }
        return q1Var.f27965b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f27956b.f6014c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ba0 ba0Var = this.f27955a;
        if (ba0Var != null) {
            ba0Var.f6520a = -1;
            ba0Var.q(null);
            ba0Var.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i4) {
        super.setBackgroundResource(i4);
        ba0 ba0Var = this.f27955a;
        if (ba0Var != null) {
            ba0Var.p(i4);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        if (j0Var != null) {
            j0Var.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        if (j0Var != null && drawable != null && !this.f27957c) {
            j0Var.f6013b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (j0Var != null) {
            j0Var.c();
            if (this.f27957c) {
                return;
            }
            ImageView imageView = (ImageView) j0Var.f6014c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(j0Var.f6013b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i4) {
        super.setImageLevel(i4);
        this.f27957c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i4) {
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        ImageView imageView = (ImageView) j0Var.f6014c;
        if (i4 != 0) {
            Drawable drawableG = x5.g(imageView.getContext(), i4);
            if (drawableG != null) {
                k0.a(drawableG);
            }
            imageView.setImageDrawable(drawableG);
        } else {
            imageView.setImageDrawable(null);
        }
        j0Var.c();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        if (j0Var != null) {
            j0Var.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ba0 ba0Var = this.f27955a;
        if (ba0Var != null) {
            ba0Var.r(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ba0 ba0Var = this.f27955a;
        if (ba0Var != null) {
            ba0Var.s(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        if (j0Var != null) {
            if (((q1) j0Var.f6015d) == null) {
                j0Var.f6015d = new q1();
            }
            q1 q1Var = (q1) j0Var.f6015d;
            q1Var.f27964a = colorStateList;
            q1Var.f27967d = true;
            j0Var.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        com.google.android.gms.common.api.internal.j0 j0Var = this.f27956b;
        if (j0Var != null) {
            if (((q1) j0Var.f6015d) == null) {
                j0Var.f6015d = new q1();
            }
            q1 q1Var = (q1) j0Var.f6015d;
            q1Var.f27965b = mode;
            q1Var.f27966c = true;
            j0Var.c();
        }
    }
}
