package se;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import cf.g1;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.journeyapps.barcodescanner.BarcodeView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ViewGroup {
    public static final /* synthetic */ int V = 0;
    public boolean C;
    public final u8.m D;
    public int E;
    public final ArrayList F;
    public j0 G;
    public te.i H;
    public u I;
    public u J;
    public Rect K;
    public u L;
    public Rect M;
    public Rect N;
    public u O;
    public double P;
    public te.k Q;
    public boolean R;
    public final d S;
    public final n6.a T;
    public final e U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public te.f f32119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WindowManager f32120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f32121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SurfaceView f32123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextureView f32124f;

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32122d = false;
        this.C = false;
        this.E = -1;
        this.F = new ArrayList();
        this.H = new te.i();
        this.M = null;
        this.N = null;
        this.O = null;
        this.P = 0.1d;
        this.Q = null;
        this.R = false;
        BarcodeView barcodeView = (BarcodeView) this;
        this.S = new d(barcodeView);
        b bVar = new b(barcodeView, 1);
        this.T = new n6.a(barcodeView, 9);
        this.U = new e(barcodeView, 0);
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        b(attributeSet);
        this.f32120b = (WindowManager) context.getSystemService("window");
        this.f32121c = new Handler(bVar);
        this.D = new u8.m(7, false);
    }

    public static void a(BarcodeView barcodeView) {
        if (barcodeView.f32119a == null || barcodeView.getDisplayRotation() == barcodeView.E) {
            return;
        }
        barcodeView.g();
        barcodeView.c();
    }

    private int getDisplayRotation() {
        return this.f32120b.getDefaultDisplay().getRotation();
    }

    public final void b(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, md.g.f28178a);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.O = new u(dimension, dimension2);
        }
        this.f32122d = typedArrayObtainStyledAttributes.getBoolean(3, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(2, -1);
        if (integer == 1) {
            this.Q = new te.j(0);
        } else if (integer == 2) {
            this.Q = new te.j(1);
        } else if (integer == 3) {
            this.Q = new te.j(2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void c() {
        g1.t();
        Log.d("f", "resume()");
        if (this.f32119a != null) {
            Log.w("f", "initCamera called twice");
        } else {
            Context context = getContext();
            te.f fVar = new te.f();
            fVar.f32930f = false;
            fVar.f32931g = true;
            fVar.f32933i = new te.i();
            te.e eVar = new te.e(fVar, 0);
            fVar.j = new te.e(fVar, 1);
            fVar.f32934k = new te.e(fVar, 2);
            fVar.f32935l = new te.e(fVar, 3);
            g1.t();
            if (u8.m.E == null) {
                u8.m.E = new u8.m(10);
            }
            u8.m mVar = u8.m.E;
            fVar.f32925a = mVar;
            te.h hVar = new te.h(context);
            fVar.f32927c = hVar;
            hVar.f32946g = fVar.f32933i;
            fVar.f32932h = new Handler();
            te.i iVar = this.H;
            if (!fVar.f32930f) {
                fVar.f32933i = iVar;
                hVar.f32946g = iVar;
            }
            this.f32119a = fVar;
            fVar.f32928d = this.f32121c;
            g1.t();
            fVar.f32930f = true;
            fVar.f32931g = false;
            synchronized (mVar.f33377e) {
                mVar.f33374b++;
                mVar.j(eVar);
            }
            this.E = getDisplayRotation();
        }
        if (this.L != null) {
            e();
        } else {
            SurfaceView surfaceView = this.f32123e;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.S);
            } else {
                TextureView textureView = this.f32124f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        this.f32124f.getSurfaceTexture();
                        this.L = new u(this.f32124f.getWidth(), this.f32124f.getHeight());
                        e();
                    } else {
                        this.f32124f.setSurfaceTextureListener(new c(this));
                    }
                }
            }
        }
        requestLayout();
        u8.m mVar2 = this.D;
        Context context2 = getContext();
        n6.a aVar = this.T;
        r rVar = (r) mVar2.f33376d;
        if (rVar != null) {
            rVar.disable();
        }
        mVar2.f33376d = null;
        mVar2.f33375c = null;
        mVar2.f33377e = null;
        Context applicationContext = context2.getApplicationContext();
        mVar2.f33377e = aVar;
        mVar2.f33375c = (WindowManager) applicationContext.getSystemService("window");
        r rVar2 = new r(mVar2, applicationContext);
        mVar2.f33376d = rVar2;
        rVar2.enable();
        mVar2.f33374b = ((WindowManager) mVar2.f33375c).getDefaultDisplay().getRotation();
    }

    public final void d(j7 j7Var) {
        if (this.C || this.f32119a == null) {
            return;
        }
        Log.i("f", "Starting preview");
        te.f fVar = this.f32119a;
        fVar.f32926b = j7Var;
        g1.t();
        if (!fVar.f32930f) {
            throw new IllegalStateException("CameraInstance is not open");
        }
        fVar.f32925a.j(fVar.f32934k);
        this.C = true;
        ((BarcodeView) this).h();
        this.U.g();
    }

    public final void e() {
        Rect rect;
        float f10;
        u uVar = this.L;
        if (uVar == null || this.J == null || (rect = this.K) == null) {
            return;
        }
        if (this.f32123e != null && uVar.equals(new u(rect.width(), this.K.height()))) {
            SurfaceHolder holder = this.f32123e.getHolder();
            j7 j7Var = new j7(29, false);
            if (holder == null) {
                throw new IllegalArgumentException("surfaceHolder may not be null");
            }
            j7Var.f16542b = holder;
            d(j7Var);
            return;
        }
        TextureView textureView = this.f32124f;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.J != null) {
            int width = this.f32124f.getWidth();
            int height = this.f32124f.getHeight();
            u uVar2 = this.J;
            float f11 = height;
            float f12 = width / f11;
            float f13 = uVar2.f32161a / uVar2.f32162b;
            float f14 = 1.0f;
            if (f12 < f13) {
                float f15 = f13 / f12;
                f10 = 1.0f;
                f14 = f15;
            } else {
                f10 = f12 / f13;
            }
            Matrix matrix = new Matrix();
            matrix.setScale(f14, f10);
            float f16 = width;
            matrix.postTranslate((f16 - (f14 * f16)) / 2.0f, (f11 - (f10 * f11)) / 2.0f);
            this.f32124f.setTransform(matrix);
        }
        SurfaceTexture surfaceTexture = this.f32124f.getSurfaceTexture();
        j7 j7Var2 = new j7(29, false);
        if (surfaceTexture == null) {
            throw new IllegalArgumentException("surfaceTexture may not be null");
        }
        j7Var2.f16543c = surfaceTexture;
        d(j7Var2);
    }

    public te.f getCameraInstance() {
        return this.f32119a;
    }

    public te.i getCameraSettings() {
        return this.H;
    }

    public Rect getFramingRect() {
        return this.M;
    }

    public u getFramingRectSize() {
        return this.O;
    }

    public double getMarginFraction() {
        return this.P;
    }

    public Rect getPreviewFramingRect() {
        return this.N;
    }

    public te.k getPreviewScalingStrategy() {
        te.k kVar = this.Q;
        if (kVar != null) {
            return kVar;
        }
        return this.f32124f != null ? new te.j(0) : new te.j(1);
    }

    public u getPreviewSize() {
        return this.J;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f32122d) {
            TextureView textureView = new TextureView(getContext());
            this.f32124f = textureView;
            textureView.setSurfaceTextureListener(new c(this));
            addView(this.f32124f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f32123e = surfaceView;
        surfaceView.getHolder().addCallback(this.S);
        addView(this.f32123e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        u uVar = new u(i11 - i4, i12 - i10);
        this.I = uVar;
        te.f fVar = this.f32119a;
        if (fVar != null && fVar.f32929e == null) {
            int displayRotation = getDisplayRotation();
            j0 j0Var = new j0((char) 0, 10);
            j0Var.f6015d = new te.j(1);
            j0Var.f6013b = displayRotation;
            j0Var.f6014c = uVar;
            this.G = j0Var;
            j0Var.f6015d = getPreviewScalingStrategy();
            te.f fVar2 = this.f32119a;
            j0 j0Var2 = this.G;
            fVar2.f32929e = j0Var2;
            fVar2.f32927c.f32947h = j0Var2;
            g1.t();
            if (!fVar2.f32930f) {
                throw new IllegalStateException("CameraInstance is not open");
            }
            fVar2.f32925a.j(fVar2.j);
            boolean z8 = this.R;
            if (z8) {
                te.f fVar3 = this.f32119a;
                fVar3.getClass();
                g1.t();
                if (fVar3.f32930f) {
                    fVar3.f32925a.j(new md.a(2, fVar3, z8));
                }
            }
        }
        SurfaceView surfaceView = this.f32123e;
        if (surfaceView == null) {
            TextureView textureView = this.f32124f;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.K;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.R);
        return bundle;
    }

    public void setCameraSettings(te.i iVar) {
        this.H = iVar;
    }

    public void setFramingRectSize(u uVar) {
        this.O = uVar;
    }

    public void setMarginFraction(double d10) {
        if (d10 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.P = d10;
    }

    public void setPreviewScalingStrategy(te.k kVar) {
        this.Q = kVar;
    }

    public void setTorch(boolean z2) {
        this.R = z2;
        te.f fVar = this.f32119a;
        if (fVar != null) {
            g1.t();
            if (fVar.f32930f) {
                fVar.f32925a.j(new md.a(2, fVar, z2));
            }
        }
    }

    public void setUseTextureView(boolean z2) {
        this.f32122d = z2;
    }
}
